import org.w3c.dom.*;
import javax.xml.parsers.*;
import javax.xml.transform.*;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import java.io.File;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        File soubor = new File("kontakty.xml");
        Scanner scanner = new Scanner(System.in);

        try {
            // 1. Načtení dokumentu
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document doc = builder.parse(soubor);
            doc.getDocumentElement().normalize();

            // 2. Výpis existujících kontaktů
            System.out.println("=== Seznam kontaktů ===");
            NodeList uzly = doc.getElementsByTagName("kontakt");
            for (int i = 0; i < uzly.getLength(); i++) {
                Element el = (Element) uzly.item(i);
                String jmeno = el.getElementsByTagName("jmeno").item(0).getTextContent();
                String telefon = el.getElementsByTagName("telefon").item(0).getTextContent();
                String email = el.getElementsByTagName("email").item(0).getTextContent();
                System.out.println(new Kontakt(jmeno, telefon, email));
            }

            // 3. Přidání nového kontaktu z klávesnice
            System.out.println("\n=== Přidání nového kontaktu ===");
            System.out.print("Jméno: ");
            String noveJmeno = scanner.nextLine();

            String novyTelefon = "";
            while (true) {
                try {
                    System.out.print("Telefon (pouze číslice a +): ");
                    novyTelefon = scanner.nextLine();
                    // Validace: musí obsahovat pouze číslice a znak +
                    if (!novyTelefon.matches("[0-9+]+")) {
                        throw new InvalidPhoneException("Chyba: Telefon obsahuje nepovolené znaky!");
                    }
                    break; // Pokud validace projde, vyskočíme z cyklu
                } catch (InvalidPhoneException e) {
                    System.out.println(e.getMessage() + " Zkuste to znovu.");
                }
            }

            System.out.print("Email: ");
            String novyEmail = scanner.nextLine();

            // 4. Update DOM v paměti (podle nápovědy v obrázku)
            Element novyKontakt = doc.createElement("kontakt");

            Element jmenoEl = doc.createElement("jmeno");
            jmenoEl.setTextContent(noveJmeno);
            novyKontakt.appendChild(jmenoEl);

            Element telefonEl = doc.createElement("telefon");
            telefonEl.setTextContent(novyTelefon);
            novyKontakt.appendChild(telefonEl);

            Element emailEl = doc.createElement("email");
            emailEl.setTextContent(novyEmail);
            novyKontakt.appendChild(emailEl);

            doc.getDocumentElement().appendChild(novyKontakt);

            // 5. Uložení zpět do souboru (podle nápovědy v obrázku)
            TransformerFactory tf = TransformerFactory.newInstance();
            Transformer transformer = tf.newTransformer();
            transformer.setOutputProperty(OutputKeys.INDENT, "yes");
            transformer.setOutputProperty(OutputKeys.ENCODING, "UTF-8");

            DOMSource source = new DOMSource(doc);
            StreamResult result = new StreamResult(new File("kontakty.xml"));
            transformer.transform(source, result);

            System.out.println("\nKontakt byl úspěšně uložen!");

        } catch (Exception e) {
            System.out.println("Došlo k chybě: " + e.getMessage());
        }
    }
}

//Příklad 3
//Správce kontaktů – čtení a zápis XML
//Zadání
//Dostanete výchozí soubor kontakty.xml s dvěma kontakty. Program bude umět zobrazit existující
//kontakty a přidat nový kontakt zadaný z klávesnice. Výsledek uložte zpět do souboru.
//
//Úkoly
//1. Třída Kontakt: Vytvořte třídu Kontakt s atributy: String jmeno, String telefon, String email.
//Implementujte konstruktor, gettery a metodu toString().
//2. Načtení a výpis: Načtěte soubor kontakty.xml a vypište všechny kontakty ve formátu:
//Jan Novak | +420601234567 | jan.novak@email.cz
//3. Přidání kontaktu: Z klávesnice načtěte nový kontakt (jméno, telefon, email) a přidejte ho
//do XML dokumentu v paměti.
//4. Validace telefonu: Telefonní číslo musí obsahovat pouze číslice a znak +. Pokud validace
//selže, vyhoďte vlastní výjimku InvalidPhoneException a požádejte uživatele o opakované
//zadání.
//5. Uložení: Uložte aktualizovaný XML dokument zpět do souboru kontakty.xml (přepište
//původní soubor). Použijte Transformer z javax.xml.transform.
//
//Nápověda – zápis XML pomocí Transformeru
//TransformerFactory tf = TransformerFactory.newInstance();
//Transformer transformer = tf.newTransformer();
//transformer.setOutputProperty(OutputKeys.INDENT, &quot;yes&quot;);
//transformer.setOutputProperty(OutputKeys.ENCODING, &quot;UTF-8&quot;);
//DOMSource source = new DOMSource(doc);
//StreamResult result = new StreamResult(new File(&quot;kontakty.xml&quot;));
//transformer.transform(source, result);
//
//Nápověda – přidání nového elementu do DOM
//Element kontakt = doc.createElement(&quot;kontakt&quot;);
//Element jmeno = doc.createElement(&quot;jmeno&quot;);
//jmeno.setTextContent(&quot;Nové Jméno&quot;);
//kontakt.appendChild(jmeno);
//doc.getDocumentElement().appendChild(kontakt);