package si.result.project.eearly;

import org.junit.jupiter.api.Test;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

import javax.xml.parsers.DocumentBuilderFactory;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Keeps the parentless BOM in step with the reactor: same version as the root pom, and exactly the
 * library modules (every module except the BOM itself and those that are not deployed).
 */
class BomTest {

    private static final String BOM = "eearly-admin-bom";

    private final Path repository = Path.of(System.getProperty("basedir", ".")).toAbsolutePath().getParent();

    @Test
    void bomHasNoParentAndTheRootVersion() throws Exception {
        Element root = pom(repository);
        Element bom = pom(repository.resolve(BOM));

        assertTrue(children(bom, "parent").isEmpty(), "the BOM must not have a parent");
        assertEquals(text(root, "groupId"), text(bom, "groupId"));
        assertEquals(text(root, "version"), text(bom, "version"));
    }

    @Test
    void bomListsExactlyTheLibraryModules() throws Exception {
        Element root = pom(repository);
        List<String> libraries = new ArrayList<>();
        for (Element module : children(child(root, "modules"), "module")) {
            String name = module.getTextContent().trim();
            if (!name.equals(BOM) && !isDeploySkipped(pom(repository.resolve(name)))) {
                libraries.add(text(root, "groupId") + ":" + name + ":${project.version}");
            }
        }

        Element dependencies = child(child(pom(repository.resolve(BOM)), "dependencyManagement"), "dependencies");
        List<String> managed = new ArrayList<>();
        for (Element dependency : children(dependencies, "dependency")) {
            managed.add(text(dependency, "groupId") + ":" + text(dependency, "artifactId") + ":"
                    + text(dependency, "version"));
        }

        assertEquals(libraries.stream().sorted().toList(), managed.stream().sorted().toList());
    }

    private static boolean isDeploySkipped(Element pom) {
        return children(pom, "properties").stream()
                .flatMap(properties -> children(properties, "maven.deploy.skip").stream())
                .anyMatch(skip -> Boolean.parseBoolean(skip.getTextContent().trim()));
    }

    private static Element pom(Path directory) throws Exception {
        return DocumentBuilderFactory.newInstance().newDocumentBuilder()
                .parse(directory.resolve("pom.xml").toFile())
                .getDocumentElement();
    }

    private static List<Element> children(Element parent, String name) {
        List<Element> result = new ArrayList<>();
        for (Node node = parent.getFirstChild(); node != null; node = node.getNextSibling()) {
            if (node instanceof Element element && element.getTagName().equals(name)) {
                result.add(element);
            }
        }
        return result;
    }

    private static Element child(Element parent, String name) {
        return children(parent, name).getFirst();
    }

    private static String text(Element parent, String name) {
        return child(parent, name).getTextContent().trim();
    }
}
