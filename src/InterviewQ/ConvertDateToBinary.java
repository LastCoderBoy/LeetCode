package InterviewQ;

public class ConvertDateToBinary {
    public static void main(String[] args) {
        System.out.println(convertDateToBinary("2080-02-29"));
    }

    private static String convertDateToBinary(String date) {
        String[] nums = date.split("-");

        String year = Integer.toBinaryString(Integer.parseInt(nums[0]));
        String month = Integer.toBinaryString(Integer.parseInt(nums[1]));
        String day = Integer.toBinaryString(Integer.parseInt(nums[2]));

        return year + "-" + month + "-" + day;
    }
}
