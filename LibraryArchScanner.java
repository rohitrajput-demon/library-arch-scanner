import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * A utility to detect ELF-based native libraries and classify them
 * by architecture (e.g., ARM, x86, MIPS).
 *
 * This tool is designed for use in Linux/Android environments.
 */
public class LibraryArchScanner {

    private static final String[] SUPPORTED_ARCHS = {
        "armeabi-v7a", "arm64-v8a", "x86", "x86-64", "mips"
    };

    private static class LibraryInfo {
        String fileName;
        String archType;

        LibraryInfo(String fileName, String archType) {
            this.fileName = fileName;
            this.archType = archType;
        }
    }

    public static void main(String[] args) {
        if (args.length != 1) {
            System.err.println("Usage: java LibraryArchScanner <directory_path>");
            System.exit(1);
        }

        File directory = new File(args[0]);
        if (!directory.exists() || !directory.isDirectory()) {
            System.err.println("Error: Invalid folder path.");
            System.exit(1);
        }

        List<LibraryInfo> libraries = scanForLibraries(directory);

        System.out.println("Total number of libraries: " + libraries.size());
        System.out.println();
        System.out.printf("%-24s %s%n", "File", "ArchType");
        System.out.printf("%-24s %s%n", "====", "========");

        for (LibraryInfo lib : libraries) {
            System.out.printf("%-24s %s%n", lib.fileName, lib.archType);
        }
    }

    /**
     * Scans a directory for valid ELF shared libraries and classifies them.
     */
    private static List<LibraryInfo> scanForLibraries(File folder) {
        List<LibraryInfo> foundLibraries = new ArrayList<>();

        File[] files = folder.listFiles();
        if (files == null) return foundLibraries;

        for (File file : files) {
            if (!file.getName().endsWith(".so")) continue;

            String architecture = determineArchitecture(file);
            if (architecture != null) {
                foundLibraries.add(new LibraryInfo(file.getName(), architecture));
            }
        }

        return foundLibraries;
    }

    /**
     * Parses the ELF header to determine the target architecture.
     */
    private static String determineArchitecture(File file) {
        try (FileInputStream fis = new FileInputStream(file)) {
            byte[] header = new byte[20];
            if (fis.read(header) < header.length) return null;

            if (header[0] != 0x7F || header[1] != 'E' || header[2] != 'L' || header[3] != 'F') {
                return null;
            }

            int e_machine = (header[19] << 8 & 0xff00) | (header[18] & 0xff);

            switch (e_machine) {
                case 0x03:  return "x86";
                case 0x3E:  return "x86-64";
                case 0x28:  return "armeabi-v7a";
                case 0xB7:  return "arm64-v8a";
                case 0x08:  return "mips";
                default:    return null;
            }

        } catch (IOException e) {
            return null;
        }
    }
}

