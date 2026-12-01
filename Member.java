public class Member {
    private final String memberId;
    private final String name;
    private final String membershipType;
    private final double finePerDay;

    public Member(String memberId, String name, String membershipType) {
        this.memberId = memberId;
        this.name = name;
        this.membershipType = membershipType;

        // Different membership categories have different fine rates.
        if (membershipType.equalsIgnoreCase("Faculty")) {
            finePerDay = 1.0;
        } else {
            finePerDay = 2.0; // Student is the default category.
        }
    }

    public String getMemberId() { return memberId; }
    public String getName() { return name; }
    public String getMembershipType() { return membershipType; }
    public double getFinePerDay() { return finePerDay; }

    public double calculateFine(long overdueDays) {
        return overdueDays * finePerDay;
    }
}
