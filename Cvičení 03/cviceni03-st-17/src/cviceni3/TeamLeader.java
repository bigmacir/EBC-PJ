package cviceni3;

public class TeamLeader extends Employee {
    private int numOfTeamMembers;
    Employee[] teamMembers;

    public TeamLeader(String name, String surname, int maxNumOfTeamMembers) {
        super(name, surname, "já to tady řídím");
        teamMembers = new Employee[maxNumOfTeamMembers];
        numOfTeamMembers = 0;
    }

    public boolean addTeamMember(Employee employee) {
        if (employee == null) return false;
        if (numOfTeamMembers < teamMembers.length) {
            teamMembers[numOfTeamMembers++] = employee;
            return true;
        }
        return false;
    }

    static TeamLeader getNewTeamLeader(String name, String surname,
                                       String maxNumOfTeamMembersStr) {
        return new TeamLeader(name, surname, Integer.parseInt(maxNumOfTeamMembersStr));
    }

    @Override
    public String getJobDescription() {
        StringBuilder sb = new StringBuilder(super.getJobDescription());
        sb.append("\nVedu tyto lidi:");
        for (int i = 0; i < numOfTeamMembers; i++) {
            sb.append("\n" + teamMembers[i].toString());
        }
        return sb.toString();
    }
}
