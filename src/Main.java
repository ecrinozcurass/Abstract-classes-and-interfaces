public class Main {
    public static void main(String[] args) {

        MembershipPlan[] plans = new MembershipPlan[] {
                new GymMembershipPlan("GYM-100", "Anna Kowalska", 3, 99.0, true, 12, false),
                new OnlineCoachingPlan("ONL-300", "Test Client", 6, 89.0, true, 2, true, true)
        };

        for (MembershipPlan plan : plans) {
            plan.printSummary();
            System.out.println(plan);
            System.out.println("-----");
        }
    }
}