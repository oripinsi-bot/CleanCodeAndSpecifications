package lab;

/**
 * ==========================================================================
 *  ส่วน B — ฝึกเขียน Spec (JavaDoc) เอง
 * --------------------------------------------------------------------------
 *  โค้ดข้างล่างนี้ "ทำงานถูกต้องแล้ว" — ห้ามแก้ตัวโค้ด
 *  หน้าที่ของนิสิต: อ่านโค้ด แล้วเติม JavaDoc ให้แต่ละเมธอด
 *
 *  ต้องมีอย่างน้อย:
 *    - บรรทัดสรุปว่าเมธอด "ทำอะไร" (what, ไม่ใช่ how)
 *    - @param   ของทุกพารามิเตอร์ พร้อมข้อจำกัด (pre-condition)
 *    - @return  อธิบายค่าที่คืน (post-condition)
 *    - @throws  ทุก exception ที่โยน พร้อมเงื่อนไข
 * ==========================================================================
 */
public class Specs {

    // TODO ข้อ 4: เขียน JavaDoc ให้เมธอดนี้
    /**
    *หาค่าในตำแหน่งของ arr ที่ตรงกับ key 
    *@param arr อาเรย์, ต้องไม่เป็น null
    *@param key เท่ากับค่าในตำแหน่งของ arr
    *@return ค่าในตำแหน่งของ arr
    *@throws IllegalArgumentException ถ้า arr เป็น null
    */
    public static int firstIndexOf(int[] arr, int key) {
        // TODO: ถ้า arr เป็น null ให้ throw IllegalArgumentException
        // TODO: วนลูป
        if (arr == null) throw new IllegalArgumentException("arr must not be null");
        for (int i = 0; i < arr.length; i++)
            if (arr[i] == key) return i;
        return -1;
    }

    // TODO ข้อ 5: เขียน JavaDoc ให้เมธอดนี้
    /**
     * หาพื้นที่วงกลม
     * @param radius ต้องมากกว่าหรือเท่ากับ 0
     * @return พื้นที่วงกลม
     * @throws IllegalArgumentException ถ้า radius น้อยกว่า 0
     */
    public static double circleArea(double radius) {
        // TODO: ถ้า radius น้อยกว่า 0 ให้ throw IllegalArgumentException
        if (radius < 0) throw new IllegalArgumentException("radius must be >= 0");
        return Math.PI * radius * radius;
    }

    // TODO ข้อ 6: เขียน JavaDoc ให้เมธอดนี้
    /**
     * นำ s ไปตัดช่องว่างหน้า-หลัง แล้วแปลงเป็นตัวพิมพ์เล็ก
     * @param s ที่เป็นตัวอักษรที่รับเข้ามา ต้องไม่เป็น null ถ้า s เป็น null ให้ return กลับไป
     * @return ตัดช่องว่างหน้าหลังและแปลงเป็นตัวพิมพ์เล็กทั้งหมด
     */
    //   (เมธอดนี้ตัดช่องว่างหน้า-หลัง แล้วแปลงเป็นตัวพิมพ์เล็ก;
    //    input null ให้คืน string ว่าง)
    public static String normalize(String s) {
        if (s == null) return "";
        return s.trim().toLowerCase();
    }
}
