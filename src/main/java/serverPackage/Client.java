package clientPackage;

import java.io.IOException;
import java.net.Socket;
import java.net.UnknownHostException;

public class Client {
    public static void main(String[] args) {
        Socket socket = null;
        
        try {
            // La première étape : Connexion au serveur
            // à compléter (TODO)
            System.out.println("Je suis un client pas encore connecté…");
            
            // Connexion au serveur localhost sur le port 1234
            socket = new Socket("localhost", 1234);
            System.out.println("Je suis un client connecté");
            
            // Ici vous pouvez ajouter la communication avec le serveur
            // (lecture/écriture de données)
            
        } catch (UnknownHostException e) {
            System.err.println("Hôte inconnu : " + e.getMessage());
            e.printStackTrace();
        } catch (IOException e) {
            System.err.println("Erreur de connexion : " + e.getMessage());
            System.err.println("Vérifiez que le serveur est démarré sur le port 1234");
            e.printStackTrace();
        } finally {
            // La dernière étape : Fermer socket
            // à compléter (TODO)
            try {
                if (socket != null && !socket.isClosed()) {
                    socket.close();
                    System.out.println("Connexion fermée");
                }
            } catch (IOException e) {
                System.err.println("Erreur lors de la fermeture du socket : " + e.getMessage());
                e.printStackTrace();
            }
        }
    }
}
