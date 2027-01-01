package cviceni3;

public class Main {
    public static void main(String[] args) {
        Employee e1 = new Employee("Prokop", "Buben",
                "hudebník");
        Employee e2 = new Employee("Tomáš", "Fuk",
                "programátor");
        TeamLeaderNededi leader = new TeamLeaderNededi("Karel", "Důležitý",
                10);
        leader.addTeamMember(e1);
        leader.addTeamMember(e2);
        System.out.println(leader.toString());
    }
}