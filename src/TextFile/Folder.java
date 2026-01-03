package TextFile;
import java.io.File;

public class Folder {

    //create a folder
    public static void createFolder(String folderPath){
        File folder = new File(folderPath);

        if(!folder.exists()){
            folder.mkdir();
            System.out.println("Folder created: " + folderPath);
        }
    }

    //rename a folder
    public static void renameFolder(String oldPath, String newPath){
        File oldFolder = new File(oldPath);
        File newFolder = new File(newPath);

        if(oldFolder.exists()){
            oldFolder.renameTo(newFolder);
            System.out.println("Folder renamed: " + newPath);
        }
    }

    //delete folder (can delete only if the folder is empty)
    public static void deleteFolder(String folderPath){
        File folder = new File(folderPath);

        if(folder.exists()){
            for(File file:folder.listFiles()){
                file.delete();
            }
            folder.delete();
            System.out.println("Folder deleted: " + folderPath);
        }
    }

    public static void main(String[] args) {
        String folderPath = "/Users/tharakamohotti/Desktop/java text file/folder1";
        createFolder(folderPath);

        String newFolderPath = "/Users/tharakamohotti/Desktop/java text file/folder2";
        renameFolder(folderPath, newFolderPath);

        deleteFolder(folderPath);
    }
}
