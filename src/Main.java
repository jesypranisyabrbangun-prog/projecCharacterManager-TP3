import javax.swing.SwingUtilities;

import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterType;
import com.unpri.charactermanager.model.CharacterManager;
import com.unpri.charactermanager.view.MainWindow;

public class Main {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            CharacterManager manager = new CharacterManager();

            // Menambahkan 8 karakter awal
            manager.addCharacter(
                    new Character("Arjuna", CharacterType.WARRIOR, 5));

            manager.addCharacter(
                    new Character("Merlin", CharacterType.MAGE, 3));

            manager.addCharacter(
                    new Character("Athena", CharacterType.ARCHER, 4));

            manager.addCharacter(
                    new Character("Bima", CharacterType.WARRIOR, 7));

            manager.addCharacter(
                    new Character("Luna", CharacterType.MAGE, 6));

            manager.addCharacter(
                    new Character("Sinta", CharacterType.HEALER, 2));

            manager.addCharacter(
                    new Character("Raphael", CharacterType.HEALER, 8));

            manager.addCharacter(
                    new Character("Diana", CharacterType.ARCHER, 9));

            // Membuat jendela aplikasi
            MainWindow window = new MainWindow(manager, event -> {
                // Aksi tombol akan dikembangkan pada tahap berikutnya.
            });

            window.setVisible(true);
        });
    }
}
