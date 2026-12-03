package Kllk1;

/*public class Main {
    /*Kalkulatori: Shkruaj static double llogarit(double a, double b, char operatori) që kthen rezultatin e +, -, *, / (përdor switch). Për pjesëtim me 0, printo mesazh gabimi.
    Faktoriali: Shkruaj static long faktoriali(int n) pa rekursion, pastaj një version me rekursion.
    Palindromi: Shkruaj static boolean eshtePalindrom(String s). P.sh. “ana” dhe “kajak” janë palindrome, “shtëpi” jo.
    Fibonacci: Printo 15 numrat e parë të serisë Fibonacci (0, 1, 1, 2, 3, 5, ...).
    Kthimi i vargut:Shkruaj static int[] kthejVargun(int[] v) që kthen një varg të ri me elementet në rend të kundërt (pa përdorur metoda gati).


    public static void main(String[] args) {

    }


    public static double llogarit(double a, double b, char operatori) {
        double result = 0;

        switch (operatori) {
            case '+':
                result = a + b;
                break;
            case '-':
                result = a - b;
                break;
            case '*':
                result = a * b;
                break;
            case '/':
                if (b == 0) {
                    System.out.println("Gabim, sbon mu kane numri i dyte 0");
                    result = 0;
                    break;
                } else {
                    result = 0;
                    break;
                }
        }
        return result;
    }

    public static long faktorialiNR(int n) {
        long result = 1;

        for (int i = 1; i <= n; i++) {
            result *= n;
        }
        return result;
    }

    public static long faktorialiR(int n) {
        long result = 1;
        if (n == 1) {
            return result;
        } else {
            return n * faktorialiR(n - 1);
        }
    }

    public static boolean eshtePalindrom(String s) {
        String palindromi;

        int numri = s.length();

        if ((s.length() % 2 != 0) && (s.charAt(0) == s.charAt(numri))) {
            return true;
        } else {
            return false;
        }
    }

    public static int Fibonacci() {
        int a = 0;
        int b = 1;
        int next = 0;

        for (int i = 0; i < 15; i++) {
            System.out.print(a + " ");
            next = a + b;
            a = b;
            b = next;
        }
        return next;
    }

    public static int[] kthejVargun(int[] v) {
        int numri = v.length - 1;
        int[] varguIRi = new int[numri];

        for (int i = 0; i < numri; i++) {
            varguIRi[i] = v[numri - i];
        }
        return varguIRi;
    }

}*/

/*
1. Të shkruhet një program në gjuhën programuese Java, i cili i lexon 5 notat e një studenti nga përdoruesi dhe shfaq disa statistika për to. (40-pikë)

Kërkesat:

Notat duhet të lexohen me Scanner dhe të ruhen në një varg int[] me madhësi 5.
Çdo notë duhet të jetë ndërmjet 5 dhe 10. Nëse përdoruesi shkruan notë tjetër, programi shfaq mesazh gabimi dhe e
pyet përsëri për të njëjtën notë (me while ose do-while). Supozohet se përdoruesi shkruan gjithmonë numra. (10-pikë)
Logjika e llogaritjes duhet të shkruhet në metoda static të veçanta: static double mesatarja(int[] notat),
 static int maksimumi(int[] notat) dhe static int minimumi(int[] notat). (10-pikë)
Logjika e numërimit duhet të shkruhet në metodën static int numroTeKaluarat(int[] notat), që kthen sa nota janë 6 ose më të mëdha
(nota 5 nuk kalon). (10-pikë)
Logjika e shfaqjes duhet të bëhet në metodën static void shtypDetajet(int[] notat), që printon të gjitha notat, mesataren
(me dy shifra pas presjes), notën më të lartë, notën më të ulët dhe numrin e notave të kaluara. main vetëm lexon notat dhe thërret metodat.
 (10-pikë)
*/
/*
import java.util.Scanner;

public class Main {
    public static void main() {
        Scanner scanner = new Scanner(System.in);

        int[] notat = new int[5];

        int inputi;
        int i = 0;
        do {
            System.out.println("Vendose nje note: ");
            inputi = scanner.nextInt();
        } while (inputi >= 5 && inputi <= 10 && i != 5); {
            notat[i] = inputi;
            i++;
        }
    }

    static double mesatarja(int[] notat) {
        double sum = 0;

        for (int i = 0; i < 5; i++) {
            sum += notat[i];
        }

        double mesatarja = sum / 5;

        return mesatarja;
    }

    static int maksimumi(int[] notat) {
        int max = notat[0];

        for (int i = 0; i < 5; i++) {
            if (max < notat[i]) {
                max = notat[i];
            }
        }
        return max;
    }

    static int minimumi(int[] notat) {
        int min = notat[0];

        for (int i = 0; i < 5; i++) {
            if (min > notat[i]) {
                min = notat[i];
            }
        }
        return min;
    }

    static int numroTeKaluarat(int[] notat) {
        int notaMaTeMedhaSe5 = 0;

        for (int i = 0; i < notat.length - 1; i++) {
            if (notat[i] > 5) {
                notaMaTeMedhaSe5++;
            }
        }

        return notaMaTeMedhaSe5;
    }

    static void shtypDetajet(int[] notat) {
        System.out.println(mesatarja(notat));
        System.out.println(minimumi(notat));
        System.out.println(maksimumi(notat));
        System.out.println(numroTeKaluarat(notat));

        for (int i = 0; i < 5; i++) {
            System.out.println(notat[i]);
        }
    }
}*/

/*
1. Të shkruhet një program në gjuhën programuese Java, i cili i lexon temperaturat e 7 ditëve të javës nga përdoruesi dhe shfaq disa statistika për to. (40-pikë)

Kërkesat:

Temperaturat duhet të lexohen me Scanner dhe të ruhen në një varg int[] me madhësi 7 (dita 1 është e hëna, dita 7 e diela).
Çdo temperaturë duhet të jetë ndërmjet -30 dhe 50. Nëse përdoruesi shkruan vlerë tjetër, programi shfaq mesazh gabimi dhe e pyet përsëri për të njëjtën ditë
 (me do-while). Supozohet se përdoruesi shkruan gjithmonë numra të plotë. (10-pikë)
Logjika e emrave të ditëve duhet të shkruhet në metodën static String emriIDites(int dita), e cila me switch kthen “E hene”, “E marte”, ..., “E diele”, ose
“Dite e pavlefshme” për çdo vlerë tjetër nga 1-7. (10-pikë)
Logjika e llogaritjes duhet të shkruhet në metoda static të veçanta: static double mesatarja(int[] temp), static int indeksiIMaksimumit(int[] temp)
(kthen indeksin e ditës më të ngrohtë) dhe static int numroMbiMesataren(int[] temp) (kthen sa ditë kanë temperaturë më të madhe se mesatarja). (10-pikë)
Logjika e shfaqjes duhet të bëhet në metodën static void shtypDetajet(int[] temp), që printon temperaturën e
 çdo dite me emrin e ditës, mesataren (me një shifër pas presjes), ditën më të ngrohtë me temperaturën e saj dhe numrin e ditëve mbi mesataren.
 main vetëm lexon temperaturat dhe thërret shtypDetajet.

 */
/*
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int[] temperatura = new int[7];

        int i = 1;
        int j = 0;
        int vlera = 0;
        for (j = 0; j < 7; j++) {
            do {
                System.out.println("Vendose vleren e temperatures per diten: " + i);
                vlera = scanner.nextInt();

                if (vlera <= -30 || vlera >= 50) {
                    System.out.println("Gabim i ke vendosur vlerat, vendose vleren e duhur: ");
                    vlera = scanner.nextInt();
                }
            } while (vlera < -30 || vlera > 50);
            {
                temperatura[j] = vlera;
            }
        }

        for (j = 0; j < temperatura.length - 1; j++) {
            System.out.println(emriDites(j+1) + temperatura[j]);
        }

        System.out.println(mesatarja(temperatura));
        int koha = indeksiMaksimum(temperatura);

        for (int h = 0; h < temperatura.length - 1; h++) {
            if (koha == temperatura[i]) {
                System.out.println(emriDites(i) + "Temperatura: " + koha);
            }
        }

        System.out.println(indeksiMinimum(temperatura));
        System.out.println(numroMbiMesataren(temperatura));

    }

    public static String emriDites(int dita) {
        String emri = "none";
        switch(dita) {
            case 1:
                emri = "E hene!";
                break;
            case 2:
                emri = "E marte!";
                break;
            case 3:
                emri = "E merkure!";
                break;
            case 4:
                emri = "E enjte!";
                break;
            case 5:
                emri = "E premte!";
                break;
            case 6:
                emri = "E shtune!";
                break;
            case 7:
                emri = "E diel!";
                break;
        }

        if (dita > 7 || dita < 1) {
            System.out.println("Keni shkruar gabim diten!");
        }

        return emri;
    }

    static double mesatarja(int[] temp) {
        double sum = 0;

        for (int i = 0; i < temp.length - 1; i++) {
            sum += temp[i];
        }

        double mesatare = (sum) / (temp.length);
        return mesatare;
    }

    static int indeksiMaksimum(int[] temp) {
        int max = temp[0];

        for (int i = 0; i < temp.length - 1; i++) {
            if (max < temp[i]) {
                max = temp[i];
            }
        }

        return max;
    }

    static int indeksiMinimum(int[] temp) {
        int min = temp[0];

        for (int i = 0; i < temp.length - 1; i++) {
            if (min > temp[i]) {
                min = temp[0];
            }
        }

        return min;
    }

    static int numroMbiMesataren(int[] temp) {
        int count = 0;
        double mesatarja = Main.mesatarja(temp);

        for (int i = 0; i < temp.length - 1; i++) {
            if (temp[i] > mesatarja) {
                count++;
            }
        }

        return count;
    }
}
*/

/*
Constructor-i i klasës Libri merr id, titulli, autori dhe faqet. Atributi eshteIHuazuar fillon gjithmonë me false, nuk merret nga jashtë. (10-pikë)
Metoda huazo() ndryshon eshteIHuazuar në true. Nëse libri është tashmë i huazuar, shfaq mesazh gabimi dhe nuk ndryshon asgjë. Metoda kthe() bën të kundërtën:
 nëse libri nuk është i huazuar, shfaq mesazh gabimi. (10-pikë)
Metoda shtypStatusin() shfaq titullin dhe tekstin “I huazuar” ose “Ne dispozicion” sipas gjendjes. Metoda shtypDetajet() shfaq id-në, titullin,
emrin e autorit (nga objekti Autori), numrin e faqeve dhe statusin. (10-pikë)
Në main krijo 1 autor dhe 3 libra (disa të të njëjtit autor), pastaj teston raste të ndryshme: huazo një libër dy herë me radhë (e dyta duhet të dështojë),
kthe një libër që nuk është i huazuar (duhet të dështojë), dhe shtyp detajet e të tre librave.
 */


/*
public class Main {

    public static void main(String[] args) {
        Libri l = new Libri(50,"Skibidi", "Januz Hoxha", 120);
        Libri l1 = new Libri(70, "Amogus", "Anis Hoxha", 230);
        Libri l2 = new Libri(100, "Rizz", "Bro", 300);

        l.kthe();
        l.huazo();
        l.huazo();

        l.shtypDetajet();
        l1.shtypDetajet();
        l2.shtypDetajet();
    }
}

class Libri {
    private final int id;
    private final String titulli;
    private final String autori;
    private final int faqet;

    boolean eshteIHuazuar = false;

    Libri(int id, String titulli, String autori, int faqet) {
        this.id = id;
        this.titulli = titulli;
        this.autori = autori;
        this.faqet = faqet;
    }

    public void huazo() {
        if (eshteIHuazuar == true) {
            System.out.println("Libri vecsa eshte huazuar!");
        }else {
            eshteIHuazuar = true;
        }
    }

    public void kthe() {
        if (eshteIHuazuar == false) {
            System.out.println("Libri ende nuk eshte huazuar!");
        } else {
            eshteIHuazuar = false;
        }
    }

    public void shtypStatusin() {
        if (eshteIHuazuar == false) {
            System.out.println("Ne dispozicion” sipas gjendjes");
        } if (eshteIHuazuar == true) {
            System.out.println("E huazuar!");
        }
    }

    public void shtypDetajet() {
        System.out.println(id);
        System.out.println(autori);
        System.out.println(titulli);
        System.out.println(faqet);
    }
}*/


/*
Klasa Kompania ka id dhe emri, me constructor që i merr të dyja. Constructor-i i klasës Punonjesi merr id, emri, kompania dhe paga.
Atributi vitetPune fillon gjithmonë me 0 dhe nuk merret nga jashtë. Paga duhet të jetë më e madhe se 0 (nëse nuk është, shfaq mesazh gabimi dhe vendos pagën 0). (10-pikë)
Metoda rritPagen(double perqindja) e rrit pagën me përqindjen e dhënë (p.sh. për paga 1000 dhe përqindje 10, paga bëhet 1100). Përqindja duhet të jetë ndërmjet 0
(pa e përfshirë) dhe 50. Nëse nuk është, shfaq mesazh gabimi dhe paga nuk ndryshon. Metoda shtoVitePune() rrit vitetPune me 1. (10-pikë)
Metoda ePagaMeELarte(Punonjesi tjetri) kthen true nëse paga e këtij punonjësi është më e madhe se paga e punonjësit tjetri, përndryshe false.
 Metoda shtypDetajet() shfaq id-në, emrin, emrin e kompanisë (nga objekti Kompania), pagën me dy shifra pas presjes dhe vitet e punës. (10-pikë)
Në main krijo 1 kompani dhe 3 punonjës (të gjithë të së njëjtës kompani). Rrite pagën e njërit me 10%, provo një përqindje të pavlefshme
(p.sh. 80, duhet të dështojë), shto vite pune te dy punonjës, krahaso pagat e dy punonjësve dhe printo rezultatin (“Arben ka pagë më të lartë se Blerta: true”),
dhe shtyp detajet e të tre punonjësve. (10-pikë)
 */
/*
class Kompania {
    private final int id;
    private final String emri;

    Kompania(int id, String emri) {
        this.id = id;
        this.emri = emri;
    }

    public String getEmri() {
        return emri;
    }
}

class Punonjesi {
    private final int id;
    private final String emri;
    private final Kompania kompania;
    private double paga;
    private int vitetPune = 0;

    Punonjesi(int id, String emri, Kompania kompania, double paga) {
        this.id = id;
        this.emri = emri;
        this.kompania = kompania;
        if (paga > 0) {
            this.paga = paga;
        } else {
            System.out.println("Gabim: paga duhet te jete me e madhe se 0.");
            this.paga = 0;
        }
    }

    public String getEmri() {
        return emri;
    }

    public void rritPagen(double perqindja) {
        if (perqindja <= 0 || perqindja > 50) {
            System.out.println("Gabim: perqindja duhet te jete ndermjet 0 (pa e perfshire) dhe 50.");
            return;
        }
        paga = paga + paga * perqindja / 100;
        System.out.printf("Paga e re e %s eshte: %.2f%n", emri, paga);
    }

    public void shtoVitePune() {
        vitetPune++;
    }

    public boolean ePagaMeELarte(Punonjesi tjetri) {
        return paga > tjetri.paga;
    }

    public void shtypDetajet() {
        System.out.println("ID e punetorit: " + id);
        System.out.println("Emri i punetorit: " + emri);
        System.out.println("Emri i kompanise: " + kompania.getEmri());
        System.out.printf("Paga e punetorit: %.2f%n", paga);
        System.out.println("Vitet e punes: " + vitetPune);
        System.out.println();
    }
}

public class Main {
    public static void main(String[] args) {
        Kompania k = new Kompania(1, "Aztech");
        Punonjesi p1 = new Punonjesi(1, "Januz", k, 200.54);
        Punonjesi p2 = new Punonjesi(2, "Ismet", k, 1000.34);
        Punonjesi p3 = new Punonjesi(3, "Hatixhe", k, 3000000.41);

        p1.rritPagen(10);   // e vlefshme
        p2.rritPagen(80);   // e pavlefshme, duhet te deshtoje

        p1.shtoVitePune();
        p2.shtoVitePune();

        boolean rezultati = p1.ePagaMeELarte(p2);
        System.out.println(p1.getEmri() + " ka paga me te larte se " + p2.getEmri() + ": " + rezultati);
        System.out.println();

        p1.shtypDetajet();
        p2.shtypDetajet();
        p3.shtypDetajet();
    }
}
 */
/*
Klasa Kategoria ka id dhe emri, me constructor që i merr të dyja dhe getter për emri.
Constructor-i i klasës Produkti merr id, emri, kategoria dhe cmimi. Atributi sasia fillon gjithmonë me 0 dhe nuk merret nga jashtë.
 Çmimi duhet të jetë më i madh se 0 (nëse nuk është, shfaq mesazh gabimi dhe vendos çmimin 0). Të gjitha fushat duhet të jenë private. (10-pikë)
Metoda furnizo(int sasia) e rrit sasinë në stok me vlerën e dhënë. Sasia duhet të jetë më e madhe se 0, përndryshe shfaq mesazh gabimi dhe stoku nuk ndryshon.
 Metoda shit(int sasia) e zvogëlon stokun, dhe duhet të dështojë (me mesazh gabimi, pa ndryshuar stokun) nëse sasia është ≤ 0 ose më e madhe se stoku aktual.
 Shitja e gjithë stokut (sasia = stoku) lejohet. (10-pikë)
Metoda vleraTotale() kthen çmimin shumëzuar me sasinë në stok. Metoda eEftineSe(Produkti tjetri) kthen true nëse çmimi i këtij produkti është më i vogël se çmimi
 i produktit tjetri, përndryshe false. Metoda shtypDetajet() shfaq id-në, emrin, emrin e kategorisë (nga objekti Kategoria), çmimin me dy shifra pas presjes,
  sasinë në stok dhe vlerën totale me dy shifra pas presjes. (10-pikë)
Në main krijo 1 kategori dhe 3 produkte (të gjitha të së njëjtës kategori). Furnizo dy produkte, shit një sasi të vlefshme nga njëri, provo një shitje më të madhe se
 stoku (duhet të dështojë), provo një furnizim me sasi negative (duhet të dështojë), krahaso çmimet e dy produkteve dhe printo rezultatin (“Qumeshti eshte me i eftin
  se Buka: true”), dhe shtyp detajet e të tre produkteve. (10-pikë)
 */
/*
class Kategoria {
    private final int id;
    private final String emri;

    Kategoria(int id, String emri) {
        this.id = id;
        this.emri = emri;
    }

    public String getEmri() {
        return emri;
    }
}

class Produkt {
    private final int id;
    private final String emri;
    private final Kategoria kategoria;
    private final double cmimi;

    private int sasia = 0;

    Produkt(int id, String emri, Kategoria kategoria, double cmimi) {
        this.id = id;
        this.emri = emri;
        this.kategoria = kategoria;
        if (cmimi > 0) {
            this.cmimi = cmimi;
        } else {
            System.out.println("There is an error with the price tag!");
            this.cmimi = 0;
        }
    }

    public void furnizo(int sasia) {
        if (sasia <= 0) {
            System.out.println("There is an error with the amount placed in!");
        } else {
            this.sasia += sasia;
            System.out.println("The current stock is: " + this.sasia);
        }
    }

    public void shit(int sasia) {
        if (sasia <= 0 || sasia > this.sasia) {
            System.out.println("You made a mistake whilst typing out sasia!");
            System.out.println("The amount you have is: " + this.sasia);
        } else {
            this.sasia -= sasia;
        }
    }

    public double vleraTotale() {
        return cmimi * this.sasia;
    }

    public boolean eEftineSe(Produkt tjeter) {
        if (cmimi < tjeter.cmimi) {
            return true;
        } else {
            return false;
        }
    }

    public String getEmri() {
        return emri;
    }

    public void shtypDetajet() {
        System.out.println("ID e produktit: " + id);
        System.out.println("Emri i produktit: " + emri);
        System.out.println("Emrin e kategorise: " + kategoria.getEmri());
        System.out.printf("Cmimi:  %.2f%n", cmimi);
        System.out.println("Sasia ne stok: " + sasia);
        System.out.printf("Vlera totale: %.2f%n", vleraTotale());
    }
}

public class Main {
    public static void main(String[] args) {
        Kategoria kategoria = new Kategoria(1,"Ushqim");
        Produkt p1 = new Produkt(1,"produkt", kategoria, 20);
        Produkt p2 = new Produkt(2, "buke", kategoria, 100);
        Produkt p3 = new Produkt(3, "Pije", kategoria, 5);

        p1.furnizo(5);
        p2.furnizo(10);

        p1.shit(3);

        p3.shit(5);
        p3.furnizo(-5);

        boolean really = p1.eEftineSe(p2);
        System.out.println(p1.getEmri() + " eshte me i eftin se " + p2.getEmri() + ": " + really);

        p1.shtypDetajet();
        p2.shtypDetajet();
        p3.shtypDetajet();
    }
}*/

/*
Constructor-i i klasës Produkti merr emri dhe cmimi. Çdo herë që krijohet një produkt, numriIProdukteve rritet me 1 dhe id merr vlerën e re të tij
 (produkti i parë ka id 1, i dyti 2, e kështu me radhë). (10-pikë)
Metoda shtypDetajet() shfaq id-në, emrin dhe çmimin e produktit, pastaj thërret shtypDyqanin(), e cila shfaq emrin e dyqanit dhe sa produkte janë krijuar gjithsej.
 Metoda shtypDyqanin() është static. (10-pikë)
Metoda getRandomKodi() kthen një numër të rastësishëm të plotë ndërmjet 1000 dhe 9999 (të dy kufijtë të përfshirë), duke përdorur Math.random().
 Në koment shpjego si e shndërron intervalin [0, 1) në [1000, 9999]. (10-pikë)
Në main krijo 3 produkte, ndrysho dyqanin me Produkti.dyqani = "Dyqani i Ri" para se të shtypësh detajet e tyre, dhe printo 5 kode të rastësishme me Produkti.
getRandomKodi(). Në koment brenda shtypDyqanin() shpjego pse aty nuk mund të përdorësh this.emri. (10-pikë)
 */

/*
class Produkti {
    private final int id;
    private final String emri;
    private final double cmimi;
    static int numriIProdukteve = 0;
    static String dyqani = "Dyqani Qendror";

    Produkti(int id, String emri, double cmimi) {
        numriIProdukteve++;
        this.id = id;
        this.emri = emri;
        this.cmimi = cmimi;
    }

    public void shtypDetajet() {
        System.out.println("ID e produktit eshte: " + id);
        System.out.println("Emri i produktit eshte: " + emri);
        System.out.println("Cmimi i produktit eshte: " + cmimi);
        shtypDyqanin();
    }

    static void shtypDyqanin() {
        System.out.println("Emri i dyqanit eshte: " + dyqani); //Nuk mundesh se eshte statike
        System.out.println("Numri i produkteve te krijuara eshte: " + numriIProdukteve);
    }

    static int getRandomKodi() {
        return (int) (Math.random() * 9000 + 1000);
    }
}

public class Main {
    public static void main(String[] args) {
        Produkti p1 = new Produkti(1, "Buke", 20);
        Produkti p2 = new Produkti(2, "Pije", 5);
        Produkti p3 = new Produkti(3, "Mish", 100);

        Produkti.dyqani = "Dyqani i Ri";

        System.out.println(p1.getRandomKodi());
        System.out.println(p1.getRandomKodi());
        System.out.println(p2.getRandomKodi());
        System.out.println(p2.getRandomKodi());
        System.out.println(p3.getRandomKodi());

        p1.shtypDetajet();
    }
}*/

/*
Constructor-i i klasës Bileta merr vetëm filmi. Çdo herë që krijohet një biletë,
numriIBiletave rritet me 1 dhe id merr vlerën e re të tij (bileta e parë ka id 1, e dyta 2,
e kështu me radhë). Sedilja caktohet automatikisht me getRandomSedilja(), pra nuk merret nga jashtë.
Fushat id, filmi dhe sedilja duhet të jenë private dhe final. (10-pikë)
Metoda getRandomSedilja() kthen një numër të rastësishëm të plotë ndërmjet 1 dhe 50
(të dy kufijtë të përfshirë), duke përdorur Math.random(). Në koment shpjego si e shndërron intervalin
[0, 1) në [1, 50]. Metoda shtypDetajet() shfaq id-në, filmin dhe sedjen e biletës, pastaj thërret
shtypKinemane(), e cila shfaq emrin e kinemasë dhe sa bileta janë krijuar gjithsej. (10-pikë)
Metoda cmimiTotal(int numriIBiletave) kthen çmimin total duke shumëzuar cmimiBaze me numrin e biletave.
 Nëse numri është ≥ 5, aplikohet zbritje 10% (p.sh. për 5 bileta me çmim bazë 4.50, totali është 20.25).
 Nëse numri është ≤ 0, shfaq mesazh gabimi dhe kthen 0. Në koment brenda kësaj metode shpjego pse mund të
  përdorë cmimiBaze pa objekt, por jo filmi. (10-pikë)
Metoda getBiletaFromTerminal() lexon me Scanner titullin e filmit (një fjalë), e krijon objektin Bileta
 dhe e kthen. Në main krijo 2 bileta me new dhe 1 me Bileta.getBiletaFromTerminal(), ndrysho kinemanë
 me Bileta.kinemaja = "Kino Mulliri" para se të shtypësh detajet e të tre biletave, dhe printo Bileta.
 cmimiTotal(3) dhe Bileta.cmimiTotal(5). (10-pikë)
 */
/*
import java.util.Scanner;

class Bileta {
    private final int id;
    private final String filmi;
    private final int sedilja;

    static int numriIBiletave = 0;
    static String kinemaja = "Kino Armata";
    static double cmimiBaze = 4.50;

    Bileta(String filmi) {
        numriIBiletave++;
        this.id = numriIBiletave;
        this.filmi = filmi;
        this.sedilja = getRandomSedilja();
    }

    static int getRandomSedilja() {
        return (int) (Math.random() * 50) + 1;
    }

    static void shtypKinemane() {
        System.out.println("Kinemaja: " + kinemaja);
        System.out.println("Bileta gjithsej: " + numriIBiletave);
    }

    void shtypDetajet() {
        System.out.println("Id: " + id);
        System.out.println("Filmi: " + filmi);
        System.out.println("Sedilja: " + sedilja);
        shtypKinemane();
        System.out.println();
    }

    static double cmimiTotal(int numri) {
        if (numri <= 0) {
            System.out.println("Gabim: numri i biletave duhet te jete me i madh se 0.");
            return 0;
        }
        double total = cmimiBaze * numri;
        if (numri >= 5) {
            total = total * 0.9;   // zbritje 10%
        }
        return total;
    }

    static Bileta getBiletaFromTerminal() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Vendose filmin: ");
        String filmi = scanner.next();
        return new Bileta(filmi);
    }
}

public class Main {
    public static void main(String[] args) {
        Bileta b1 = new Bileta("Avatar");
        Bileta b2 = new Bileta("Titanic");
        Bileta b3 = Bileta.getBiletaFromTerminal();

        Bileta.kinemaja = "Kino Mulliri";

        b1.shtypDetajet();
        b2.shtypDetajet();
        b3.shtypDetajet();

        System.out.printf("Cmimi per 3 bileta: %.2f%n", Bileta.cmimiTotal(3));
        System.out.printf("Cmimi per 5 bileta: %.2f%n", Bileta.cmimiTotal(5));
    }
}*/

/*
Detyra: Menaxhimi i notave të lëndëve (ArrayList)
Krijo një klasë (p.sh. MenaxhimiNotave) me metodën main ku do të punosh me një ArrayList<Integer>
që ruan notat e një studenti (p.sh. nga 5 deri në 10).
Kërkesat e kodit:
Krijo një ArrayList<Integer> me emrin notat dhe shto disa nota fillestare duke përdorur add(...),
addFirst(...) dhe addLast(...) (p.sh. 8, 9, 6, 10, 7, 5).
Shto notën 9 në indeksin 2 duke përdorur add(index, element).
Zëvendëso elementin në indeksin 1 me vlerën 8 duke përdorur set(index, element).
Fshij një element duke përdorur objektin Integer (p.sh. Integer notaPerHeqje = 5; notat.remove(notaPerHeqje);)
dhe fshij një element tjetër duke përdorur indeksin (notat.remove(0);).
Kontrollo dhe shfaq:
madhësinë e listës (size()),
indeksin e një note ekzistuese dhe të një note që nuk gjendet (indexOf(...)),
a përmban lista notën 10 (contains(...)).
Përdor një unazë for standarde (int i = 0; i < notat.size(); i++) për t'i rritur me +1 të gjitha notat që janë më
të vogla se 7 (duke u kujdesur që asnjë notë të mos kalojë mbi 10).
Shfaq të gjitha notat e përditësuara duke përdorur forEach(...) me lambda, dhe në fund printo edhe listën e plotë
 (System.out.println(notat);).


import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        // 1. Krijimi i ArrayList-ës dhe shtimi fillestar i elementeve
        ArrayList<Integer> notat = new ArrayList<>();
        notat.add(8);
        notat.add(9);
        notat.add(6);
        notat.add(10);
        notat.add(7);
        notat.add(5);
        notat.addFirst(7); // Shton në fillim (indeksi 0)
        notat.addLast(6);  // Shton në fund

        // 2. Shtimi i vlerës 9 në indeksin 2
        // (Kujdes: indeksi duhet të jetë <= notat.size(), përndryshe vjen IndexOutOfBoundsException)
        notat.add(2, 9);

        // 3. Zëvendësimi i elementit në indeksin 1 me vlerën 8
        notat.set(1, 8);

        // 4. Fshirja me objekt Integer dhe me indeks
        Integer notaPerHeqje = 5;
        notat.remove(notaPerHeqje); // Heq elementin e parë me vlerë 5 (nëse ekziston)
        notat.remove(0);            // Heq elementin në indeksin 0

        // 5. Madhësia, indeksi dhe kontrolli i ekzistencës
        System.out.println("Madhesia: " + notat.size());
        System.out.println("Indeksi i 9: " + notat.indexOf(9));
        System.out.println("Indeksi i 7: " + notat.indexOf(7));
        System.out.println("Permban 10?: " + notat.contains(10));

        // 6. Rritja me +1 për notat < 7 (pa kaluar 10) dhe ruajtja në listë me set()
        for (int i = 0; i < notat.size(); i++) {
            int notaAktuale = notat.get(i);
            if (notaAktuale < 7) {
                int notaERe = Math.min(10, notaAktuale + 1);
                notat.set(i, notaERe);
            }
        }

        // 7. Printimi me forEach + lambda dhe printimi i listës së plotë
        System.out.println("Notat pas perditesimit:");
        notat.forEach(n -> System.out.print(n + " "));
        System.out.println();

        System.out.println("Lista e plote: " + notat);
    }
}

*/

/*
Detyra e vështirë: Filtrim, modifikim dhe analizë pikësh me ArrayList
Krijo një klasë AnalizaPikeve me metodën main që punon me një ArrayList<Integer> të quajtur piket
(që përfaqëson pikët e studentëve në një test, p.sh. nga 0 deri në 100).

Kërkesat e kodit:
Krijo listën ArrayList<Integer> piket = new ArrayList<>(); dhe mbushe me të paktën 8 vlera
(përfshirë vlera nën 50, mbi 90, si dhe dublikata — p.sh. 42, 95, 48, 70, 95, 35, 88, 60), duke përdorur add(...),
addFirst(...) dhe addLast(...).

Fut vlerën 75 në indeksin 3 me add(3, 75), dhe më pas ndrysho vlerën në indeksin 0 në 52 me set(0, 52).

Fshij vetëm herën e parë që shfaqet vlera 95 duke përdorur një variabël/objekt Integer (remove(Object)),
 dhe fshij gjithashtu elementin në indeksin e fundit të listës pa e shkruar numrin e indeksit me dorë (përdor piket.size() - 1).

Llogarit dhe printo:

mesataren e pikëve (si double, jo ndarje e plotë integer division!),

pikën më të lartë dhe më të ulët (pa e modifikuar renditjen e listës origjinale),

sa elemente janë >= 50 (kalues).

Duke përdorur një unazë for standarde (int i = 0; i < piket.size(); i++), për çdo element që është < 50:

shtoja +10 pikë bonus, por nëse pas shtimit të bonusit del > 50, vendose fiks 50 (kufi kalimi). Përditëso listën me set(...).

Fshij të gjitha elementet që janë < 45 nga lista pa shkaktuar IndexOutOfBoundsException dhe pa
 ConcurrentModificationException (kujdes te fshirja brenda unazës kur indekset zhvendosen majtas!).

Printo të gjitha pikët finale me forEach(...) + lambda në një rresht, dhe në rreshtin pasardhës printo
 listën e plotë me System.out.println(piket);.

Pyetje teorike (përgjigju bashkë me kodin)
T1: Pse nëse shkruan double mesatare = shuma / piket.size(); kur shuma dhe piket.size() janë int,
 mund të humbasësh pjesën dhjetore? Si e zgjidh saktë këtë në Java?

T2: Nëse heq një element te indeksi i brenda një unaze for (int i = 0; i < lista.size(); i++) dhe bën lista.remove(i),
 çfarë ndodh me elementin që ishte te indeksi i + 1 dhe pse ndodh kjo?

T3: Çfarë ndodh nëse provon të heqësh një Integer që nuk ekziston në listë me lista.remove(Integer.valueOf(999))?
A hedh përjashtim apo kthen diçka tjetër?
 */
/*
import java.util.ArrayList;

class AnalizoPiket {
    public static void main(String[] args) {
        ArrayList<Integer> piket = new ArrayList<>();

        piket.addFirst(42);
        piket.add(95);
        piket.add(48);
        piket.add(70);
        piket.add(95);
        piket.add(35);
        piket.add(88);
        piket.addLast(60);

        piket.add(3, 75);
        piket.set(0, 52);

        Integer meHjek75 = 75;
        piket.remove(meHjek75);

        Integer meHjekNumrinEFundit = piket.size() - 1;
        piket.remove(meHjekNumrinEFundit);

        int shuma = 0;
        int min = piket.get(0);
        int max = piket.get(0);
        int count = 0;
        int pikeERe;

        for (int i = 0; i < piket.size(); i++) {
            shuma += piket.get(i);
        }
        double mesatarja = (double) shuma / piket.size();

        System.out.println("Mesatarja eshte: " + mesatarja);

        for (int i = 0; i< piket.size(); i++) {
            if (min > piket.get(i)) {
                min = piket.get(i);
            } if (max < piket.get(i)) {
                max = piket.get(i);
            } if (piket.get(i) >= 50) {
                count++;
            }
        }

        System.out.println("Numri me i vogel ne liste eshte: " + min);
        System.out.println("Numri me i madh ne liste eshte: " + max);
        System.out.println("Numrat me vlere me te vogel se 50 jane: " + count);

        for (int i = 0; i < piket.size(); i++) {
            if (piket.get(i) < 50) {
                piket.set(i, piket.get(i) + 10);
                if (piket.get(i) > 50) {
                    piket.set(i, 50);
                }
                if (piket.get(i) < 45) {
                    piket.remove(piket.get(i));
                }
            }
        }

        System.out.println("Notat pas perditesimit: ");
        piket.forEach(n -> System.out.println("Notat: " + n));
        System.out.println(piket);

        //T1:Humbet per shkak se te dy versionet jane int dhe natyrisht rezultati pritet te jete int, por
        // Java mundeson permes type casting qe ky problem te evitohet
        //T2:Qaj indeksi i + 1 behet i, arsyeja pse eshte sepse listat jane ne renditje dhe secili qe bjen zevendesohet nga ai me larte
        //T3: Nuk hedh Error, asgje nuk ndodh realisht, kodi kompajlohet;
    }
}


/*
1. String i pandryshueshëm (immutable) dhe String Pool
Në Java, String është immutable (i pandryshueshëm): një objekt String pasi krijohet në memorie, përmbajtja
 e tij nuk mund të ndryshohet kurrë. Çdo metodë që duket sikur e ndryshon (si toUpperCase(), replace(), trim())
 në fakt krijon dhe kthen një String të ri.

String Pool është një zonë e veçantë brenda heap-it ku Java ruan literale teksti ("...") që të mos krijojë kopje të
 panevojshme të të njëjtit tekst

 Per krahasimin e permbajtjeve te Stringut perdoret .equals() jo ==

 toUpperCase() / toLowerCase() — kthen një String të ri me shkronja të mëdha / të vogla.
 replace("Fi", "Li") — zëvendëson nënvargjet e përputhshme (kthen String të ri).
 trim() — heq hapësirat bosh (whitespace) vetëm në fillim dhe në fund të tekstit.
 substring(5, 7) — nxjerr një pjesë të tekstit duke filluar nga indeksi 5 (përfshirës) deri te indeksi 7 (jo-përfshirës).
 split(delimiter) — e ndan tekstin në një varg (String[]) sipas ndarësit:
 split(" ") $\rightarrow$ ndan sipas hapësirës.
 split("") $\rightarrow$ ndan çdo karakter veç e veç.
 split("e") $\rightarrow$ ndan te shkronja "e".
 toCharArray() — kthen String-un në varg karakteresh char[].
 new String(chars) — ndërton një String të ri nga një varg char[].
 charAt(2) — kthen karakterin (char) në indeksin 2.
 isEmpty() — kthen true nëse gjatësia e tekstit është 0.
 indexOf("F") / indexOf("lan") — kthen indeksin ku fillon karakteri ose nënvargu i parë (ose -1 nëse nuk gjendet).
 contains("Filan") — kthen true ose false nëse teksti përmban atë nënvarg.
 equals(...) — krahason përmbajtjen karakter për karakter.

 String numbers = "";
for (int i = 0; i < 100000000; i++) {
    numbers += i;
}

Për shkak se String është i pandryshueshëm, çdo numbers += i në unazë krijon një objekt të ri String dhe
 kopjon tekstin e deriatëhershëm — për miliona iterime kjo harxhon shumë memorie dhe kohë.
 StringBuilder dhe StringBuffer janë të ndryshueshëm (mutable): e modifikojnë buffer-in e brendshëm pa krijuar objekt të
  ri String në çdo hap.

  Metodat kryesore te StringBuilder / StringBuffer që pa në kod:

append(...) — shton në fund.

insert(0, ...) — fut në pozicionin e caktuar.

reverse() — kthen mbrapsht përmbajtjen.

delete(0, 10) — fshin karaktere nga indeksi 0 deri te 10 (pa 10).

replace(2, 5, "...") — zëvendëson intervalin [2, 5) me tekstin e dhënë.

toString() — e kthen rezultatin në String të zakonshëm.
 */

/*
Detyra: Përpunimi i fjalëve dhe filtrimi i teksteve (String + StringBuilder + ArrayList)
Krijo një klasë ProcesoriTekstit me metodën main që përpunon një tekst hyrës dhe menaxhon listën e fjalëve.

Kërkesat e kodit:
Deklaro një variabël String tekstiBaze = "  Java, Python, java, C++, JavaScript, java  "; dhe një String tjetër të
krijuar me new String("java").

Pastro hapësirat në skaje te tekstiBaze, ndaje tekstin sipas presjes (",") në një varg String[] dhe hiq hapësirat e
tejskajshme për çdo element të vargut.

Ndërto një ArrayList<String> të quajtur fjaleTePastruara dhe shto aty të gjitha fjalët e pastruara.

Duke përdorur një unazë for standarde (int i = 0; i < fjaleTePastruara.size(); i++):

numëro sa herë shfaqet fjala "java" duke dalluar shkronjat e mëdha/të vogla (.equals("java")),
dhe veçmas sa herë shfaqet pa dallim rasti (.equalsIgnoreCase("java")),

nëse një element ka gjatësi më të madhe se 6 karaktere (length() > 6), zëvendësoje në listë (set(...)) me versionin e tij
me shkronja të mëdha (toUpperCase()).

Fshij nga lista fjaleTePastruara të gjitha elementet që janë të barabarta me "C++" ose që kanë gjatësi më të vogël se 5
 karaktere — pa IndexOutOfBoundsException dhe pa ConcurrentModificationException (kujdes te zhvendosja e indekseve pas
 fshirjes!).

Përdor një StringBuilder për t'i bashkuar elementet e mbetura të fjaleTePastruara të ndara me " | " (pa lënë " | " ekstra
 në fund), pastaj shto në fillim "REZULTATI: " me insert(0, ...), fshi 5 karakteret e para me delete(0, 5) dhe printo
 rezultatin final me toString().

Printo në fund edhe krahasimin (== vs. .equals(...)) midis literalit "java" dhe objektit new String("java").
 */
/*
import java.util.ArrayList;

public class ProcesoriITekstit {
    public static void main(String[] args) {
        // 1. Deklarimi i tekstit bazë dhe një objekti String të krijuar me new
        String tekstiBaze = "  Java, Python, java, C++, JavaScript, java  ";
        String language = new String("java");

        // 2. Pastrimi i hapësirave në skaje, ndarja me "," dhe pastrimi i çdo elementi
        String tekstiPaHapesira = tekstiBaze.trim();
        String[] ndarja = tekstiPaHapesira.split(",");
        for (int i = 0; i < ndarja.length; i++) {
            ndarja[i] = ndarja[i].trim();
        }

        // 3. Krijimi dhe mbushja e ArrayList-ës me .add(...)
        ArrayList<String> fjaleTePastruara = new ArrayList<>();
        for (int i = 0; i < ndarja.length; i++) {
            fjaleTePastruara.add(ndarja[i]);
        }

        // 4. Numërimi me .equals() dhe .equalsIgnoreCase(), si dhe kalimi në uppercase për length() > 6
        int countExactJava = 0;
        int countIgnoreCaseJava = 0;

        for (int i = 0; i < fjaleTePastruara.size(); i++) {
            String fjala = fjaleTePastruara.get(i);

            if (fjala.equals("java")) {
                countExactJava++;
            }
            if (fjala.equalsIgnoreCase("java")) {
                countIgnoreCaseJava++;
            }
            if (fjala.length() > 6) {
                fjaleTePastruara.set(i, fjala.toUpperCase());
            }
        }

        System.out.println("Numri i 'java' (exact): " + countExactJava);
        System.out.println("Numri i 'java' (ignoreCase): " + countIgnoreCaseJava);

        // 5. Fshirja e elementeve të barabarta me "C++" ose me gjatësi më të vogël se 5 karaktere
        int i = 0;
        while (i < fjaleTePastruara.size()) {
            String fjala = fjaleTePastruara.get(i);
            if (fjala.equals("C++") || fjala.length() < 5) {
                fjaleTePastruara.remove(i); // nuk rritet i, sepse elementi pasardhës vjen në indeksin i
            } else {
                i++;
            }
        }

        // 6. Ndërtimi me StringBuilder (ndarës " | " pa mbetur në fund), insert, delete dhe toString()
        StringBuilder sb = new StringBuilder();
        for (int j = 0; j < fjaleTePastruara.size(); j++) {
            sb.append(fjaleTePastruara.get(j));
            if (j < fjaleTePastruara.size() - 1) {
                sb.append(" | ");
            }
        }

        sb.insert(0, "REZULTATI: ");
        sb.delete(0, 5); // fshin 5 karakteret e para ("REZUL")

        String rezultatiFinal = sb.toString();
        System.out.println("Rezultati final: " + rezultatiFinal);

        // 7. Krahasimi == vs. .equals() midis literalit "java" dhe objektit new String("java")
        String literalJava = "java";
        System.out.println("\"java\" == new String(\"java\"): " + (literalJava == language));
        System.out.println("\"java\".equals(new String(\"java\")): " + literalJava.equals(language));
    }
}
*/
/*
Detyra e vështirë: Analizuesi i komandave dhe kodeve (AnalizuesiKodeve)
Krijo klasën AnalizuesiKodeve me metodën public static void main(String[] args) që përpunon një varg komandash/kodeve dhe e menaxhon atë nëpërmjet ArrayList<String> dhe StringBuilder.

Kërkesat e kodit:
Deklaro String hyrja = "  err_404 ; WARN_101 ; err_500 ; info_200 ; ERR_404 ; warn_99 ; ok_201  "; dhe deklaro dy referenca teksti:

String kodiRef = "err_404";

String kodiObjekt = new String("err_404");

Pastro hapësirat në skaje te hyrja, ndaje sipas pikëpresjes (";") në një varg String[], dhe për çdo element hiq hapësirat e tejskajshme.

Krijo një ArrayList<String> me emrin kodet dhe shto të gjitha elementet e pastruara.

Duke përdorur një unazë for standarde (int i = 0; i < kodet.size(); i++):

numëro sa kode fillojnë me "err_" duke dalluar shkronjat (startsWith("err_")), dhe veçmas sa kode fillojnë pa dallim rasti (p.sh. duke përdorur .toLowerCase().startsWith("err_")),

nëse një element përmban "warn" pa dallim rasti (.toLowerCase().contains("warn")), zëvendësoje në listë (set(...)) me versionin e tij të kthyer në shkronja të mëdha (toUpperCase()),

nëse një element ka gjatësi më të madhe se 7 karaktere (length() > 7), fut në fillim të tij nën-tekstin "[LONG]" duke përdorur StringBuilder (insert(0, "[LONG]")) dhe ruaje si String me set(...).

Fshij nga kodet të gjitha elementet që mbarojnë me "200" ose "201" (endsWith(...)) ose që kanë gjatësi më të vogël ose të barabartë me 6 karaktere (length() <= 6) — pa IndexOutOfBoundsException dhe pa ConcurrentModificationException (kujdes te indekset pas çdo fshirjeje!).

Përdor një StringBuilder për të bashkuar të gjitha elementet e mbetura të kodet të ndara me " || " (pa " || " të tepërt në fund). Pastaj:

shto në fillim "RAPORTI: " me insert(0, ...),

fshi karakteret nga indeksi 0 deri te 8 (delete(0, 8)),

zëvendëso karakteret nga indeksi 0 deri te 4 (replace(0, 4, "LOG")) ose bëj një replace(...) të saktë brenda kufijve të stringut aktual (kontrollo gjatësinë që të mos dalësh jashtë kufijve!),

ktheje në String me toString() dhe printoje.

Printo në fund:

kodiRef == kodiObjekt dhe kodiRef.equals(kodiObjekt),

listën finale kodet (System.out.println(kodet);).
 */
/*
import java.util.ArrayList;
import java.util.Locale;

class AnalizuesiKodeve {
    public static void main(String[] args) {
        String hyrja = "  err_404 ; WARN_101 ; err_500 ; info_200 ; ERR_404 ; warn_99 ; ok_201  ";
        String kodiRef = "err_404";

        String kodiObjekt = new String("err_404");

        String tekstiPaHapesira = hyrja.trim();
        String[] ndarja = hyrja.split(",");

        for (int i = 0; i < ndarja.length; i++) {
            ndarja[i] = ndarja[i].trim();
        }

        ArrayList<String> kodet = new ArrayList<>();

        for (int i = 0; i < ndarja.length; i++) {
            kodet.set(i, ndarja[i]);
        }

        int kodeQeFillojneMeErr = 0;
        int kodetQeFillojneMeerr_ = 0;
        int kodetQeFillojneMeErr_ = 0;

        for (int i = 0; i < kodet.size(); i++) {
            String fjala = kodet.get(i);
            if (fjala.startsWith("_err")) {
                kodeQeFillojneMeErr++;
            }
            if (fjala.toLowerCase().startsWith("err_")) {
                kodetQeFillojneMeerr_++;
            }
            if (fjala.toUpperCase().startsWith("err_")) {
                kodetQeFillojneMeErr_++;
            }
        }

        System.out.println("Kodet qe fillojne me _err: " + kodeQeFillojneMeErr);
        System.out.println("Kodet qe fillojne me err_:  " + kodetQeFillojneMeerr_);
        System.out.println("Kodet qe fillojne me Err_: " + kodetQeFillojneMeErr_);

        for (int i = 0; i < kodet.size(); i++) {
            String fjala2 = kodet.get(i);
            if (fjala2.toLowerCase().contains("warn")) {
                kodet.set(i, fjala2.toUpperCase());
            }
        }

        StringBuilder sb = new StringBuilder();

       /* for (int i = 0; i < kodet.size(); i++) {
            String fjala3 = kodet.get(i);
            if (fjala3.length() > 7) {
                String fjala4 = sb.insert(0, "[LONG]");
                kodet.set(kodet.get(i), sb.insert(0, "[LONG]"));
            }
        }
    }
        }
}
 */

/*
Të krijohet programi në gjuhën programuese Java, duke u bazuar ne paradigmen e programimit të
orientuar ne objekte. Programi bazohet ne logjiken e funksionimit te fakultetit. Klasa Fakulteti ka anëtarët
e saj: id, emri, adresa dhe stafi. Stafi i nje fakulteti eshte nje liste e punetoreve qe mund te jenë: staf
akademik (Profesor, Profesor Asistent ose Asistent) dhe staf administrativ - por të gjithë janë punëtorë të
fakultetit. Stafi i fakultetit duhet të permbajë të dhënat si: id, emri dhe adresa, kurse per Stafin akademik
duhet te permbaje te dhenat si titulli akademik dhe lenda (lenda te cilen e ligjeron), ndersa stafi
administrativ duhet te permbaje edhe vitin e fillimit te punes. Ne rastin kur krijohet nje instance e re e
klases Fakulteti, lista e stafit duhet te jete e zbrazët dhe te ndryshoje permes funksioneve: shtoStaf dhe
largoStaf. Gjithashtu, instanca e klases së Fakultetit duhet të përmbajë sjelljet si:
shtypTeDhenatPerStafinAkademik, shtypTeDhenatPerProfesoret dhe
shtypTeDhenatPerStafinAdministrativ. Te gjitha variablat e klases (duke perfshire edhe konstruktorin)
Fakultetit duhet të jenë private. Të krijohet struktura e detyrës se përshkruar dhe pastaj ne programin

main te përdoren metodat perkatëse.
 */
/*
import java.util.ArrayList;

class Punetori {
    private final int id;
    private final String emri;
    private final String adresa;

    Punetori(int id, String emri, String adresa) {
        this.id = id;
        this.emri = emri;
        this.adresa = adresa;
    }

    public int getId() {
        return id;
    }

    public String getEmri() {
        return emri;
    }

    public String getAdresa() {
        return adresa;
    }

    public void shtypTeDhenat() {
        System.out.print("Id: " + id + " | Emri: " + emri + " | Adresa: " + adresa);
    }
}

// Stafi akademik: ka titull akademik dhe lende
class StafiAkademik extends Punetori {
    public static final String PROFESOR = "Profesor";
    public static final String PROFESOR_ASISTENT = "Profesor Asistent";
    public static final String ASISTENT = "Asistent";

    private final String titulli;
    private final String lenda;

    StafiAkademik(int id, String emri, String adresa, String titulli, String lenda) {
        super(id, emri, adresa);
        if (titulli.equals(PROFESOR) || titulli.equals(PROFESOR_ASISTENT) || titulli.equals(ASISTENT)) {
            this.titulli = titulli;
        } else {
            System.out.println("Gabim: titulli \"" + titulli + "\" nuk eshte i vlefshem, vendoset Asistent.");
            this.titulli = ASISTENT;
        }
        this.lenda = lenda;
    }

    public String getTitulli() {
        return titulli;
    }

    public String getLenda() {
        return lenda;
    }

    @Override
    public void shtypTeDhenat() {
        super.shtypTeDhenat();
        System.out.println(" | Titulli: " + titulli + " | Lenda: " + lenda);
    }
}

class StafiAdministrativ extends Punetori {
    private final int vitiIFillimit;

    StafiAdministrativ(int id, String emri, String adresa, int vitiIFillimit) {
        super(id, emri, adresa);
        this.vitiIFillimit = vitiIFillimit;
    }

    public int getVitiIFillimit() {
        return vitiIFillimit;
    }

    @Override
    public void shtypTeDhenat() {
        super.shtypTeDhenat();
        System.out.println(" | Viti i fillimit: " + vitiIFillimit);
    }
}

class Fakulteti {
    private final int id;
    private final String emri;
    private final String adresa;
    private final ArrayList<Punetori> stafi;

    // Konstruktori eshte private (sipas detyres), ndaj objekti krijohet me metoden krijo(...)
    private Fakulteti(int id, String emri, String adresa) {
        this.id = id;
        this.emri = emri;
        this.adresa = adresa;
        this.stafi = new ArrayList<>();   // lista fillon e zbrazet
    }

    public static Fakulteti krijo(int id, String emri, String adresa) {
        return new Fakulteti(id, emri, adresa);
    }

    public boolean shtoStaf(Punetori punetori) {
        if (punetori == null) {
            System.out.println("Gabim: punetori nuk mund te jete null.");
            return false;
        }
        for (Punetori p : stafi) {
            if (p.getId() == punetori.getId()) {
                System.out.println("Gabim: ekziston tashme punetor me id " + punetori.getId() + ".");
                return false;
            }
        }
        stafi.add(punetori);
        return true;
    }

    public boolean largoStaf(int idPunetori) {
        for (int i = 0; i < stafi.size(); i++) {
            if (stafi.get(i).getId() == idPunetori) {
                stafi.remove(i);
                return true;
            }
        }
        System.out.println("Gabim: nuk ekziston punetor me id " + idPunetori + ".");
        return false;
    }

    public void shtypTeDhenatPerStafinAkademik() {
        System.out.println("--- Stafi akademik i " + emri + " ---");
        for (Punetori p : stafi) {
            if (p instanceof StafiAkademik) {
                p.shtypTeDhenat();
            }
        }
        System.out.println();
    }

    public void shtypTeDhenatPerProfesoret() {
        System.out.println("--- Profesoret e " + emri + " ---");
        for (Punetori p : stafi) {
            if (p instanceof StafiAkademik) {
                StafiAkademik akademik = (StafiAkademik) p;
                if (akademik.getTitulli().equals(StafiAkademik.PROFESOR)) {
                    akademik.shtypTeDhenat();
                }
            }
        }
        System.out.println();
    }

    public void shtypTeDhenatPerStafinAdministrativ() {
        System.out.println("--- Stafi administrativ i " + emri + " ---");
        for (Punetori p : stafi) {
            if (p instanceof StafiAdministrativ) {
                p.shtypTeDhenat();
            }
        }
        System.out.println();
    }
}

public class Main {
    public static void main(String[] args) {
        Fakulteti fakulteti = Fakulteti.krijo(1, "FIEK", "Prishtine");

        fakulteti.shtoStaf(new StafiAkademik(1, "Arben Krasniqi", "Prishtine",
                StafiAkademik.PROFESOR, "Programimi i orientuar ne objekte"));
        fakulteti.shtoStaf(new StafiAkademik(2, "Blerta Gashi", "Prizren",
                StafiAkademik.PROFESOR_ASISTENT, "Web teknologjite"));
        fakulteti.shtoStaf(new StafiAkademik(3, "Cana Berisha", "Gjakove",
                StafiAkademik.ASISTENT, "Databazat"));
        fakulteti.shtoStaf(new StafiAkademik(4, "Dardan Hoxha", "Peje",
                StafiAkademik.PROFESOR, "Rrjetat kompjuterike"));
        fakulteti.shtoStaf(new StafiAdministrativ(5, "Elira Morina", "Prishtine", 2015));
        fakulteti.shtoStaf(new StafiAdministrativ(6, "Fatos Leka", "Ferizaj", 2020));

        fakulteti.shtypTeDhenatPerStafinAkademik();
        fakulteti.shtypTeDhenatPerProfesoret();
        fakulteti.shtypTeDhenatPerStafinAdministrativ();

        // Largimi i stafit
        fakulteti.largoStaf(4);    // largohet nje profesor
        fakulteti.largoStaf(99);   // nuk ekziston
        fakulteti.shtypTeDhenatPerProfesoret();
    }
}*/

/*
Detyra: Spitali
Të krijohet programi në gjuhën programuese Java, duke u bazuar në paradigmën e programimit të orientuar në objekte. Programi bazohet
 në logjikën e funksionimit të një spitali. Klasa Spitali ka anëtarët e saj: id, emri, qyteti dhe personeli. Personeli i
 një spitali
është një listë e punonjësve që mund të jenë: personel mjekësor (Mjek ose Infermier) dhe personel administrativ, por të gjithë
janë punonjës të spitalit.
Personeli duhet të përmbajë të dhënat: id, emri dhe qyteti. Personeli mjekësor duhet të përmbajë edhe profesionin
 (Mjek ose Infermier) dhe repartin ku punon (p.sh. Kirurgji, Pediatri). Personeli administrativ duhet të
  përmbajë edhe vitin e fillimit të punës.
Kur krijohet një instancë e re e klasës Spitali, lista e personelit duhet të jetë e zbrazët dhe të ndryshojë përmes
 funksioneve shtoPunonjes dhe largoPunonjes. Gjithashtu, instanca e klasës Spitali duhet të përmbajë sjelljet:
shtypTeDhenatPerPersonelinMjekesor
shtypTeDhenatPerMjeket
shtypTeDhenatPerPersonelinAdministrativ
shtypTeDhenatPerReparti(String reparti) (shtyp vetëm personelin mjekësor që punon në atë repart)
numroPunonjesit() (kthen sa punonjës ka spitali gjithsej)

Të gjitha variablat e klasave duhet të jenë private. Të mos përdoren klasa abstrakte.

Të krijohet struktura e detyrës së përshkruar dhe pastaj në programin main të përdoren metodat përkatëse.

Kërkesa shtesë:

shtoPunonjes nuk duhet të pranojë null dhe as punonjës me id që ekziston tashmë (shfaq mesazh gabimi).
largoPunonjes(int id) heq punonjësin me atë id, dhe nëse nuk ekziston, shfaq mesazh gabimi dhe lista nuk ndryshon.
Profesioni i personelit mjekësor pranohet vetëm "Mjek" ose "Infermier"; për vlerë tjetër shfaq gabim dhe vendos "Infermier".
 */
/*
import java.util.ArrayList;

// Klasa baze: cdo punonjes i spitalit ka id, emer dhe qytet
class Punonjesi {
    private final int id;
    private final String emri;
    private final String qyteti;

    Punonjesi(int id, String emri, String qyteti) {
        this.id = id;
        this.emri = emri;
        this.qyteti = qyteti;
    }

    public int getId() {
        return id;
    }

    public String getEmri() {
        return emri;
    }

    public String getQyteti() {
        return qyteti;
    }

    // Printon pjesen e perbashket, pa rresht te ri (nenklasat e vazhdojne)
    public void shtypTeDhenat() {
        System.out.print("Id: " + id + " | Emri: " + emri + " | Qyteti: " + qyteti);
    }
}

// Personeli mjekesor: ka profesion (Mjek ose Infermier) dhe repart
class PersoneliMjekesor extends Punonjesi {
    public static final String MJEK = "Mjek";
    public static final String INFERMIER = "Infermier";

    private final String profesioni;
    private final String reparti;

    PersoneliMjekesor(int id, String emri, String qyteti, String profesioni, String reparti) {
        super(id, emri, qyteti);   // gjithmone rreshti i pare
        if (profesioni.equals(MJEK) || profesioni.equals(INFERMIER)) {
            this.profesioni = profesioni;
        } else {
            System.out.println("Gabim: profesioni \"" + profesioni + "\" nuk eshte i vlefshem, vendoset Infermier.");
            this.profesioni = INFERMIER;
        }
        this.reparti = reparti;   // reparti eshte cfaredo teksti, nuk validohet
    }

    public String getProfesioni() {
        return profesioni;
    }

    public String getReparti() {
        return reparti;
    }

    @Override
    public void shtypTeDhenat() {
        super.shtypTeDhenat();
        System.out.println(" | Profesioni: " + profesioni + " | Reparti: " + reparti);
    }
}

// Personeli administrativ: ka vitin e fillimit te punes
class PersoneliAdministrativ extends Punonjesi {
    private final int vitiFillimitTePunes;

    PersoneliAdministrativ(int id, String emri, String qyteti, int vitiFillimitTePunes) {
        super(id, emri, qyteti);
        this.vitiFillimitTePunes = vitiFillimitTePunes;
    }

    public int getVitiFillimitTePunes() {
        return vitiFillimitTePunes;
    }

    @Override
    public void shtypTeDhenat() {
        super.shtypTeDhenat();
        System.out.println(" | Viti i fillimit: " + vitiFillimitTePunes);
    }
}

class Spitali {
    private final int id;
    private final String emri;
    private final String qyteti;
    private final ArrayList<Punonjesi> personeli;

    public Spitali(int id, String emri, String qyteti) {
        this.id = id;
        this.emri = emri;
        this.qyteti = qyteti;
        this.personeli = new ArrayList<>();   // lista fillon e zbrazet
    }

    public boolean shtoPunonjes(Punonjesi punonjesi) {
        if (punonjesi == null) {
            System.out.println("Gabim: punonjesi nuk mund te jete null.");
            return false;
        }
        for (Punonjesi p : personeli) {
            if (p.getId() == punonjesi.getId()) {
                System.out.println("Gabim: ekziston tashme punonjes me id " + punonjesi.getId() + ".");
                return false;
            }
        }
        personeli.add(punonjesi);
        return true;
    }

    public boolean largoPunonjes(int idPunonjesi) {
        for (int i = 0; i < personeli.size(); i++) {
            if (personeli.get(i).getId() == idPunonjesi) {
                personeli.remove(i);
                return true;
            }
        }
        System.out.println("Gabim: nuk ekziston punonjes me id " + idPunonjesi + ".");
        return false;
    }

    public int numroPunonjesit() {
        return personeli.size();
    }

    public void shtypTeDhenatPerPersonelinMjekesor() {
        System.out.println("--- Personeli mjekesor i " + emri + " ---");
        for (Punonjesi p : personeli) {
            if (p instanceof PersoneliMjekesor) {
                p.shtypTeDhenat();
            }
        }
        System.out.println();
    }

    public void shtypTeDhenatPerMjeket() {
        System.out.println("--- Mjeket e " + emri + " ---");
        for (Punonjesi p : personeli) {
            if (p instanceof PersoneliMjekesor) {
                PersoneliMjekesor m = (PersoneliMjekesor) p;
                if (m.getProfesioni().equals(PersoneliMjekesor.MJEK)) {
                    m.shtypTeDhenat();
                }
            }
        }
        System.out.println();
    }

    public void shtypTeDhenatPerPersonelinAdministrativ() {
        System.out.println("--- Personeli administrativ i " + emri + " ---");
        for (Punonjesi p : personeli) {
            if (p instanceof PersoneliAdministrativ) {
                p.shtypTeDhenat();
            }
        }
        System.out.println();
    }

    public void shtypTeDhenatPerReparti(String reparti) {
        System.out.println("--- Reparti " + reparti + " ---");
        for (Punonjesi p : personeli) {
            if (p instanceof PersoneliMjekesor) {
                PersoneliMjekesor m = (PersoneliMjekesor) p;
                if (m.getReparti().equals(reparti)) {
                    m.shtypTeDhenat();
                }
            }
        }
        System.out.println();
    }
}

public class Main {
    public static void main(String[] args) {
        Spitali spitali = new Spitali(1, "QKUK", "Prishtine");

        // 2 mjeke, 2 infermiere, 2 administrative
        spitali.shtoPunonjes(new PersoneliMjekesor(1, "Arben Krasniqi", "Prishtine", PersoneliMjekesor.MJEK, "Kirurgji"));
        spitali.shtoPunonjes(new PersoneliMjekesor(2, "Blerta Gashi", "Prizren", PersoneliMjekesor.MJEK, "Pediatri"));
        spitali.shtoPunonjes(new PersoneliMjekesor(3, "Cana Berisha", "Gjakove", PersoneliMjekesor.INFERMIER, "Kirurgji"));
        spitali.shtoPunonjes(new PersoneliMjekesor(4, "Dardan Hoxha", "Peje", PersoneliMjekesor.INFERMIER, "Urgjence"));
        spitali.shtoPunonjes(new PersoneliAdministrativ(5, "Elira Morina", "Prishtine", 2015));
        spitali.shtoPunonjes(new PersoneliAdministrativ(6, "Fatos Leka", "Ferizaj", 2020));
        System.out.println("Punonjes gjithsej: " + spitali.numroPunonjesit());
        System.out.println();

        spitali.shtypTeDhenatPerPersonelinMjekesor();
        spitali.shtypTeDhenatPerMjeket();
        spitali.shtypTeDhenatPerPersonelinAdministrativ();
        spitali.shtypTeDhenatPerReparti("Kirurgji");   // 1 mjek dhe 1 infermier

        spitali.largoPunonjes(4);    // largohet nje infermier
        System.out.println("Punonjes gjithsej: " + spitali.numroPunonjesit());

        spitali.largoPunonjes(99);   // nuk ekziston
        System.out.println("Punonjes gjithsej: " + spitali.numroPunonjesit());

        // id qe ekziston tashme
        spitali.shtoPunonjes(new PersoneliAdministrativ(5, "Gent Rexha", "Mitrovice", 2022));
        System.out.println("Punonjes gjithsej: " + spitali.numroPunonjesit());

        // profesion i pavlefshem
        spitali.shtoPunonjes(new PersoneliMjekesor(7, "Hana Ismaili", "Gjilan", "Kirurg", "Pediatri"));
        System.out.println("Punonjes gjithsej: " + spitali.numroPunonjesit());
    }
}
*/

/*
Detyra: Biblioteka

Të krijohet programi në gjuhën programuese Java, duke u bazuar në paradigmën e programimit të orientuar në objekte.
 Programi bazohet në logjikën e funksionimit të një biblioteke. Klasa Biblioteka ka anëtarët e saj: id, emri, adresa
  dhe anetaret. Anëtarët e bibliotekës janë një listë personash që mund të jenë: student ose profesor, por të gjithë
  janë anëtarë të bibliotekës.
Çdo anëtar duhet të përmbajë id, emrin, telefonin dhe numrin e librave që ka të huazuar (librat, që fillon gjithmonë me 0
dhe nuk merret nga jashtë). Studenti duhet të përmbajë edhe fakultetin dhe vitin e studimit (1 deri 5), ndërsa profesori
edhe departamentin.
Çdo anëtar ka një limit të librave që mund t'i ketë të huazuar njëkohësisht, i cili jepet nga metoda getLimiti(): anëtari
 i përgjithshëm ka limit 2, studenti 3 dhe profesori 6. Metoda getLimiti() shkruhet në klasën bazë dhe mbishkruhet në
 nënklasa.
Kur krijohet një instancë e re e klasës Biblioteka, lista e anëtarëve duhet të jetë e zbrazët dhe të ndryshojë përmes
funksioneve shtoAnetar dhe largoAnetar. Gjithashtu, instanca e klasës Biblioteka duhet të përmbajë sjelljet:
shtypTeDhenatPerStudentet
shtypTeDhenatPerProfesoret
huazoLiber(int idAnetari)
kthejLiber(int idAnetari)
anetariMeSheMeLibra() (kthen anëtarin me më shumë libra të huazuar, ose null nëse lista është e zbrazët)

Të gjitha variablat e klasave duhet të jenë private. Të mos përdoren klasa abstrakte.

Të krijohet struktura e detyrës së përshkruar dhe pastaj në programin main të përdoren metodat përkatëse.

Kërkesa shtesë:
shtoAnetar nuk pranon null dhe as anëtar me id që ekziston tashmë (shfaq mesazh gabimi).
largoAnetar(int id) heq anëtarin me atë id. Nëse nuk ekziston, shfaq gabim. Nëse anëtari ka libra të huazuar
 (librat > 0), nuk lejohet largimi dhe shfaqet mesazh gabimi.
huazoLiber(int idAnetari) rrit librat e anëtarit me 1, por dështon (me mesazh gabimi) nëse anëtari nuk ekziston
ose ka arritur limitin e vet. kthejLiber(int idAnetari) e zvogëlon me 1, dhe dështon nëse anëtari nuk ekziston ose
nuk ka asnjë libër të huazuar. Të dyja kthejnë boolean.
Viti i studimit pranohet vetëm 1-5. Për vlerë tjetër shfaq gabim dhe vendos 1.
Limiti nuk lejohet të kontrollohet me instanceof në Biblioteka. Duhet të përdoret getLimiti(),
 dhe Java e zgjedh vetë versionin e klasës së saktë.
 */
/*
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Biblioteka b = new Biblioteka(1, "Biblioteka Kombetare", "Prishtine");

        b.shtoAnetar(new Student(1, "Arben", "044111222", "FIEK", 2));
        b.shtoAnetar(new Student(2, "Blerta", "044333444", "FIEK", 7));   // viti i pavlefshem -> 1
        b.shtoAnetar(new Profesori(3, "Cana", "044555666", "Kompjuterike"));
        b.shtoAnetar(new Profesori(4, "Dardan", "044777888", "Matematike"));
        b.shtoAnetar(new Student(1, "Gent", "044999000", "FIEK", 1));     // id e perseritur

        // Studenti 1: limiti eshte 3
        b.huazoLiber(1);
        b.huazoLiber(1);
        b.huazoLiber(1);
        System.out.println("Libri i 4-t per studentin: " + b.huazoLiber(1));   // false

        // Profesori 3: 4 libra, lejohet (limiti 6)
        for (int i = 0; i < 4; i++) {
            b.huazoLiber(3);
        }

        // Largim me libra te huazuara -> dështon, pastaj lejohet kur i kthen
        System.out.println("Largim me libra: " + b.largoAnetar(1));            // false
        b.kthejLiber(1);
        b.kthejLiber(1);
        b.kthejLiber(1);
        System.out.println("Largim pa libra: " + b.largoAnetar(1));            // true

        System.out.println("Kthim pa libra: " + b.kthejLiber(4));              // false
        System.out.println("Huazim per id 99: " + b.huazoLiber(99));           // false

        b.shtypTeDhenatPerStudentet();
        b.shtypTeDhenatPerProfesoret();

        Anetar max = b.anetariMeSheMeLibra();
        if (max != null) {
            System.out.println("Me shume libra ka: " + max.getEmri() + " (" + max.getNrILibrave() + ")");
        } else {
            System.out.println("Nuk ka anetare.");
        }
    }
}

class Anetar {
    private final int id;
    private final String emri;
    private final String telefoni;
    private int nrILibrave = 0;

    Anetar(int id, String emri, String telefoni) {
        this.id = id;
        this.emri = emri;
        this.telefoni = telefoni;
    }

    public int getId() { return id; }
    public String getEmri() { return emri; }
    public int getNrILibrave() { return nrILibrave; }

    // Biblioteka i thirret keto per te ndryshuar librat e anetarit (fusha mbetet private)
    public void shtoLiber() { nrILibrave++; }
    public void heqLiber() { nrILibrave--; }

    // Limiti i librave: vetem e kthen vleren, nuk ndryshon asgje. Nenklasat e mbishkruajne.
    public int getLimiti() { return 2; }

    public void shtypTeDhenat() {
        System.out.print("Id: " + id + " | Emri: " + emri + " | Telefoni: " + telefoni + " | Libra: " + nrILibrave);
    }
}

class Student extends Anetar {
    private final String fakulteti;
    private final int vitiStudimeve;

    Student(int id, String emri, String telefoni, String fakulteti, int vitiStudimeve) {
        super(id, emri, telefoni);
        this.fakulteti = fakulteti;
        if (vitiStudimeve >= 1 && vitiStudimeve <= 5) {
            this.vitiStudimeve = vitiStudimeve;
        } else {
            System.out.println("Gabim: viti i studimit duhet 1-5, vendoset 1.");
            this.vitiStudimeve = 1;
        }
    }

    @Override
    public int getLimiti() { return 3; }   // studenti: 3 libra

    @Override
    public void shtypTeDhenat() {
        super.shtypTeDhenat();
        System.out.println(" | Fakulteti: " + fakulteti + " | Viti: " + vitiStudimeve);
    }
}

class Profesori extends Anetar {
    private final String departamenti;

    Profesori(int id, String emri, String telefoni, String departamenti) {
        super(id, emri, telefoni);
        this.departamenti = departamenti;
    }

    @Override
    public int getLimiti() { return 6; }   // profesori: 6 libra

    @Override
    public void shtypTeDhenat() {
        super.shtypTeDhenat();
        System.out.println(" | Departamenti: " + departamenti);
    }
}

class Biblioteka {
    private final int id;
    private final String emri;
    private final String adresa;
    private final ArrayList<Anetar> anetaret;

    public Biblioteka(int id, String emri, String adresa) {
        this.id = id;
        this.emri = emri;
        this.adresa = adresa;
        this.anetaret = new ArrayList<>();
    }

    // Ndihmese: gjen anetarin sipas id-se, ose kthen null nese nuk ekziston
    private Anetar gjej(int idAnetari) {
        for (Anetar a : anetaret) {
            if (a.getId() == idAnetari) {
                return a;
            }
        }
        return null;
    }

    public boolean shtoAnetar(Anetar anetari) {
        if (anetari == null) {
            System.out.println("Gabim: anetari nuk mund te jete null.");
            return false;
        }
        if (gjej(anetari.getId()) != null) {
            System.out.println("Gabim: ekziston tashme anetar me id " + anetari.getId() + ".");
            return false;
        }
        anetaret.add(anetari);
        return true;
    }

    public boolean largoAnetar(int idAnetari) {
        Anetar a = gjej(idAnetari);
        if (a == null) {
            System.out.println("Gabim: nuk ekziston anetar me id " + idAnetari + ".");
            return false;
        }
        if (a.getNrILibrave() > 0) {
            System.out.println("Gabim: anetari ka libra te huazuara, nuk mund te largohet.");
            return false;
        }
        anetaret.remove(a);
        return true;
    }

    public boolean huazoLiber(int idAnetari) {
        Anetar a = gjej(idAnetari);
        if (a == null) {
            System.out.println("Gabim: nuk ekziston anetar me id " + idAnetari + ".");
            return false;
        }
        if (a.getNrILibrave() >= a.getLimiti()) {
            System.out.println("Gabim: anetari ka arritur limitin prej " + a.getLimiti() + " librash.");
            return false;
        }
        a.shtoLiber();
        return true;
    }

    public boolean kthejLiber(int idAnetari) {
        Anetar a = gjej(idAnetari);
        if (a == null) {
            System.out.println("Gabim: nuk ekziston anetar me id " + idAnetari + ".");
            return false;
        }
        if (a.getNrILibrave() == 0) {
            System.out.println("Gabim: anetari nuk ka asnje liber te huazuar.");
            return false;
        }
        a.heqLiber();
        return true;
    }

    public void shtypTeDhenatPerStudentet() {
        System.out.println("--- Studentet ---");
        for (Anetar a : anetaret) {
            if (a instanceof Student) {
                a.shtypTeDhenat();
            }
        }
        System.out.println();
    }

    public void shtypTeDhenatPerProfesoret() {
        System.out.println("--- Profesoret ---");
        for (Anetar a : anetaret) {
            if (a instanceof Profesori) {
                a.shtypTeDhenat();
            }
        }
        System.out.println();
    }

    public Anetar anetariMeSheMeLibra() {
        if (anetaret.isEmpty()) {
            return null;
        }
        Anetar max = anetaret.get(0);
        for (Anetar a : anetaret) {
            if (a.getNrILibrave() > max.getNrILibrave()) {
                max = a;
            }
        }
        return max;
    }
}*/

/*
Detyra: Kompania e Rent-a-Car

Të krijohet programi në gjuhën programuese Java, duke u bazuar në paradigmën e programimit të orientuar në objekte.
Programi bazohet në logjikën e funksionimit të një kompanie të rent-a-car. Klasa Kompania ka automjetet e saj: id, emri, qyteti
 dhe automjetet. Automjetet e kompanisë janë një listë mjetesh që mund të jenë: veturë ose kamion, por të gjithë
 janë automjete të kompanisë.
Çdo automjet duhet të përmbajë id, markën, targën dhe ditët e dhëna me qira (diteTeDhenaMeQira, që fillon gjithmonë me 0
dhe nuk merret nga jashtë). Vetura duhet të përmbajë edhe numrin e dyerve (2, 4 ose 5) dhe kaKlima (boolean), ndërsa kamioni
edhe kapacitetin në tonë.
Çdo automjet ka një limit maksimal ditësh për një dhënie me qira, i cili jepet nga metoda getMaxDiteQira(): automjeti
 i përgjithshëm ka limit 7, vetura 14 dhe kamioni 30. Metoda getMaxDiteQira() shkruhet në klasën bazë dhe mbishkruhet në
 nënklasa.
Kur krijohet një instancë e re e klasës Kompania, lista e automjeteve duhet të jetë e zbrazët dhe të ndryshojë përmes
funksioneve regjistroAutomjet dhe çregjistroAutomjet. Gjithashtu, instanca e klasës Kompania duhet të përmbajë sjelljet:
shtypVeturat
shtypKamionet
jepMeQira(int idAutomjeti, int dite)
ktheAutomjetin(int idAutomjeti)
automjetiMeMeShumeDiteTeDhena() (kthen automjetin me më shumë ditë të dhëna me qira, ose null nëse lista është e zbrazët)
Të gjitha variablat e klasave duhet të jenë private. Të mos përdoren klasa abstrakte.
Të krijohet struktura e detyrës së përshkruar dhe pastaj në programin main të përdoren metodat përkatëse.
Kërkesa shtesë:
regjistroAutomjet nuk pranon null dhe as automjet me id që ekziston tashmë (shfaq mesazh gabimi).
çregjistroAutomjet(int id) heq automjetin me atë id. Nëse nuk ekziston, shfaq gabim. Nëse automjeti është aktualisht
 me qira (neQira == true), nuk lejohet largimi dhe shfaqet mesazh gabimi.
jepMeQira(int idAutomjeti, int dite) e vendos automjetin me qira për dite ditë dhe rrit diteTeDhenaMeQira me dite, por dështon
 (me mesazh gabimi) nëse automjeti nuk ekziston, është tashmë me qira, dite <= 0 ose dite > getMaxDiteQira().
ktheAutomjetin(int idAutomjeti) e liron automjetin (neQira = false), dhe dështon nëse automjeti nuk ekziston ose nuk ka qenë
 me qira. Të dyja kthejnë boolean.
Numri i dyerve pranohet vetëm 2, 4 ose 5 (për vlerë tjetër shfaq gabim dhe vendos 4). Kapaciteti në tonë duhet të jetë
 më i madh se 0 (përndryshe shfaq gabim dhe vendos 5.0).
Limiti nuk lejohet të kontrollohet me instanceof në Kompania. Duhet të përdoret getMaxDiteQira(),
 dhe Java e zgjedh vetë versionin e klasës së saktë.
 */

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Kompania k = new Kompania(1, "AutoPrishtina", "Prishtine");

        k.regjistroAutomjet(new Vetura(1, "VW Golf", "01-123-AB", 4, true));
        k.regjistroAutomjet(new Vetura(2, "Opel Corsa", "01-456-CD", 9, false)); // nr dyerve i pavlefshem -> 4
        k.regjistroAutomjet(new Kamioni(3, "MAN TGX", "01-789-EF", 18.5));
        k.regjistroAutomjet(new Kamioni(4, "Mercedes Actros", "01-000-GH", -3.0)); // kapacitet i pavlefshem -> 5.0
        k.regjistroAutomjet(new Vetura(1, "Audi A3", "01-999-IJ", 4, true)); // id e perseritur -> false

        System.out.println("Huazim vetura 1 (14 dite): " + k.jepMeQira(1, 14)); // true
        System.out.println("Huazim vetura 1 prap (kur eshte me qira): " + k.jepMeQira(1, 3)); // false
        System.out.println("Huazim vetura 1 (15 dite - mbi limit): " + k.jepMeQira(2, 15)); // false
        System.out.println("Huazim kamioni 3 (20 dite): " + k.jepMeQira(3, 20)); // true

        System.out.println("Cregjistrim vetura 1 (ne qira): " + k.cregjistroAutomjet(1)); // false
        System.out.println("Kthim vetura 1: " + k.ktheAutomjetin(1)); // true
        System.out.println("Kthim vetura 1 prap (s'eshte me qira): " + k.ktheAutomjetin(1)); // false
        System.out.println("Cregjistrim vetura 1 (i lire): " + k.cregjistroAutomjet(1)); // true

        k.shtypVeturat();
        k.shtypKamionat();

        Automjeti meShume = k.automjetiMeMeShumeDiteTeDhenaMeQira();
        if (meShume != null) {
            System.out.println("Me se shumti dite te dhena me qira ka: "
                    + meShume.getMarka() + " (" + meShume.getDitetEDhenaMeQira() + " dite)");
        } else {
            System.out.println("Nuk ka automjete.");
        }
    }
}

class Automjeti {
    private final int id;
    private final String marka;
    private final String targa;
    private int ditetEDhenaMeQira = 0;
    private boolean neQira = false;

    Automjeti(int id, String marka, String targa) {
        this.id = id;
        this.marka = marka;
        this.targa = targa;
    }

    public int getId() {
        return id;
    }

    public String getMarka() {
        return marka;
    }

    public String getTarga() {
        return targa;
    }

    public int getDitetEDhenaMeQira() {
        return ditetEDhenaMeQira;
    }

    public boolean isNeQira() {
        return neQira;
    }

    public void setNeQira(boolean neQira) {
        this.neQira = neQira;
    }

    public void shtoDiteQira(int dite) {
        this.ditetEDhenaMeQira += dite;
    }

    public void shtypTeDhenat() {
        System.out.print("ID: " + id + " | Marka: " + marka + " | Targa: " + targa
                + " | Dite me qira total: " + ditetEDhenaMeQira
                + " | Ne qira tani: " + (neQira ? "Po" : "Jo"));
    }

    public int getMaxDiteQira() {
        return 7;
    }
}

class Vetura extends Automjeti {
    private final int nrDyerve;
    private final boolean kaKlima;

    Vetura(int id, String marka, String targa, int nrDyerve, boolean kaKlima) {
        super(id, marka, targa);
        if (nrDyerve == 2 || nrDyerve == 4 || nrDyerve == 5) {
            this.nrDyerve = nrDyerve;
        } else {
            System.out.println("Me na fal ama ky numer smunet me u marr parasysh, po e kthejme ne 4!");
            this.nrDyerve = 4;
        }
        this.kaKlima = kaKlima;
    }

    @Override
    public void shtypTeDhenat() {
        String gjendjaKlimes = kaKlima ? "Ka klime" : "Nuk ka klime";
        super.shtypTeDhenat();
        System.out.println(" | Dyer: " + nrDyerve + " | " + gjendjaKlimes);
    }

    @Override
    public int getMaxDiteQira() {
        return 14;
    }
}

class Kamioni extends Automjeti {
    private final double kapacitetiTon;

    Kamioni(int id, String marka, String targa, double kapacitetiTon) {
        super(id, marka, targa);
        if (kapacitetiTon > 0) {
            this.kapacitetiTon = kapacitetiTon;
        } else {
            System.out.println("Me na fal ama kapaciteti duhet > 0, po e vendosim ne 5.0!");
            this.kapacitetiTon = 5.0;
        }
    }

    @Override
    public void shtypTeDhenat() {
        super.shtypTeDhenat();
        System.out.println(" | Kapaciteti: " + kapacitetiTon + " ton");
    }

    @Override
    public int getMaxDiteQira() {
        return 30;
    }
}

class Kompania {
    private final int id;
    private final String emri;
    private final String qyteti;
    private final ArrayList<Automjeti> automjetet;

    Kompania(int id, String emri, String qyteti) {
        this.id = id;
        this.emri = emri;
        this.qyteti = qyteti;
        this.automjetet = new ArrayList<>();
    }

    private Automjeti gjej(int idAutomjeti) {
        for (Automjeti a : automjetet) {
            if (a.getId() == idAutomjeti) {
                return a;
            }
        }
        return null;
    }

    public boolean regjistroAutomjet(Automjeti a) {
        if (a == null) {
            System.out.println("Gabim: automjeti nuk mund te jete null.");
            return false;
        }
        if (gjej(a.getId()) != null) {
            System.out.println("Gabim: ekziston tashme automjet me id " + a.getId() + ".");
            return false;
        }
        automjetet.add(a);
        return true;
    }

    public boolean cregjistroAutomjet(int idAutomjeti) {
        Automjeti a = gjej(idAutomjeti);
        if (a == null) {
            System.out.println("Gabim: nuk gjendet automjeti me id " + idAutomjeti + ".");
            return false;
        }
        if (a.isNeQira()) {
            System.out.println("Gabim: automjeti eshte aktualisht me qira dhe nuk mund te cregjistrohet.");
            return false;
        }
        automjetet.remove(a);
        return true;
    }

    public void shtypVeturat() {
        System.out.println("--- Veturat ---");
        for (Automjeti a : automjetet) {
            if (a instanceof Vetura) {
                a.shtypTeDhenat();
            }
        }
        System.out.println();
    }

    public void shtypKamionat() {
        System.out.println("--- Kamionet ---");
        for (Automjeti a : automjetet) {
            if (a instanceof Kamioni) {
                a.shtypTeDhenat();
            }
        }
        System.out.println();
    }

    public boolean jepMeQira(int idAutomjeti, int dite) {
        Automjeti a = gjej(idAutomjeti);
        if (a == null) {
            System.out.println("Gabim: nuk ekziston automjeti me id " + idAutomjeti + ".");
            return false;
        }
        if (a.isNeQira()) {
            System.out.println("Gabim: automjeti eshte tashme me qira.");
            return false;
        }
        if (dite <= 0 || dite > a.getMaxDiteQira()) {
            System.out.println("Gabim: numri i diteve duhet te jete mes 1 dhe " + a.getMaxDiteQira() + ".");
            return false;
        }
        a.setNeQira(true);
        a.shtoDiteQira(dite);
        return true;
    }

    public boolean ktheAutomjetin(int idAutomjeti) {
        Automjeti a = gjej(idAutomjeti);
        if (a == null) {
            System.out.println("Gabim: nuk ekziston automjeti me id " + idAutomjeti + ".");
            return false;
        }
        if (!a.isNeQira()) {
            System.out.println("Gabim: ky automjet nuk eshte me qira.");
            return false;
        }
        a.setNeQira(false);
        return true;
    }

    public Automjeti automjetiMeMeShumeDiteTeDhenaMeQira() {
        if (automjetet.isEmpty()) {
            return null;
        }
        Automjeti max = automjetet.get(0);
        for (Automjeti a : automjetet) {
            if (a.getDitetEDhenaMeQira() > max.getDitetEDhenaMeQira()) {
                max = a;
            }
        }
        return max;
    }
}