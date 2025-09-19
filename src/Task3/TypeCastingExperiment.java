package Task3;

public class TypeCastingExperiment {
    public static void main(String[] args) {
        System.out.println("=== EKSPERIMEN TYPE CASTING ===");
        // 1. Implicit Casting (Widening)
        int intValue = 100;
        long longValue = intValue; // Automatic conversion
        double doubleValue = longValue; // Automatic conversion

        System.out.println("Implicit Casting:");
        System.out.println("int: " + intValue + " -> long: " + longValue + " -> double: " + doubleValue);

        // 2. Explicit Casting (Narrowing) - Tanpa Data Loss
        double preciseValue = 123.0;
        int convertedInt = (int) preciseValue;

        System.out.println("\\nExplicit Casting (no data loss):");
        System.out.println("double: " + preciseValue + " -> int: " + convertedInt);

        // 3. Explicit Casting - Dengan Data Loss
        double decimalValue = 123.789;
        int truncatedInt = (int) decimalValue;

        System.out.println("\\nExplicit Casting (with data loss):");
        System.out.println("double: " + decimalValue + " -> int: " + truncatedInt);

        // 4. Overflow Example
        int largeInt = 300;
        byte overflowByte = (byte) largeInt;

        System.out.println("\\nOverflow Example:");
        System.out.println("int: " + largeInt + " -> byte: " + overflowByte);



        // TODO: Eksperimen dengan kasus-kasus berikut:
        // - Convert long ke int dengan nilai besar
        // - Convert float ke int
        // - Convert double ke float
        // Analisis kapan terjadi data loss dan kapan tidak


        // Convert long ke int dengan nilai besar

        long bigLong = 2_000_000_000L; // masih dalam range int
        int fromLongToInt1 = (int) bigLong;
        long veryBigLong = 10_000_000_000L; // melebihi range int
        int fromLongToInt2 = (int) veryBigLong;

        System.out.println("\nConvert long to int:");
        System.out.println("long: " + bigLong + " -> int: " + fromLongToInt1 + " (no data loss)");
        System.out.println("long: " + veryBigLong + " -> int: " + fromLongToInt2 + " (data loss terjadi)");

        //Convert float ke int

        float floatValue = 123.456f;
        int fromFloatToInt = (int) floatValue;

        System.out.println("\nConvert float to int:");
        System.out.println("float: " + floatValue + " -> int: " + fromFloatToInt + " (pecahan hilang)");

        //Convert double ke float

        double bigDouble = 12345.67890123456789;
        float fromDoubleToFloat = (float) bigDouble;

        System.out.println("\nConvert double to float:");
        System.out.println("double: " + bigDouble + " -> float: " + fromDoubleToFloat + " (presisi berkurang)");

        //Analisis kapan data loss dan kapan tidak

        System.out.println("\n=== Analisis Data Loss ===");
        System.out.println("- Implicit Casting (kecil -> besar) tidak menyebabkan data loss");
        System.out.println("- Explicit Casting (besar -> kecil) dapat menyebabkan:");
        System.out.println("   * Hilangnya pecahan (contoh: double/float ke int)");
        System.out.println("   * Overflow jika nilai melebihi range tipe target (contoh: long ke int, int ke byte)");
        System.out.println("- double ke float: presisi berkurang karena float hanya 32-bit sedangkan double 64-bit");
    }
}
