package model;

public class TextSecurityFacade {
    
    private final FileManager fileManager;
    private final Encryptor encryptor;
    private final Decryptor decryptor;

    public TextSecurityFacade() {
        this.fileManager = new FileManager();
        this.encryptor = new Encryptor();
        this.decryptor = new Decryptor();
    }
    
    public void encryptedToFile(String text, int key, String filePath){
        String encryptedText = encryptor.encrypt(text, key);
        fileManager.writeToFile(filePath, encryptedText);
    }
    
    public String decryptFromFile(int key, String filePath){
        String readFromFile = fileManager.readFromFile(filePath);
        return decryptor.decrypt(readFromFile, key);
    }
}
