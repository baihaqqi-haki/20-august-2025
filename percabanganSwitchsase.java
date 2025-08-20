    import java.util.Scanner;
public class percabanganSwitchsase {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Masukkan warna lampu");
        String lampu = input.nextLine();

        switch (lampu) {
            case "merah":
                System.out.println("Berhenti");
                break;
            case "kuning":
                System.out.println("Hati-hati");
                break;
            case "hijau":
                System.out.println("Jalan");
                break;
            default:
                System.out.println("Warna tidak dikenali");
        }
    }
}
