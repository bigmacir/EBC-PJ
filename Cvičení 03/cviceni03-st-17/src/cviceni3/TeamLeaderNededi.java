package cviceni3;

public class TeamLeaderNededi  {
    private int numOfTeamMembers;
    Employee[] teamMembers;
    Employee employee;

    public TeamLeaderNededi(String name, String surname, int maxNumOfTeamMembers) {
        employee = new Employee(name, surname, "já to tady řídím");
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

    static TeamLeaderNededi getNewTeamLeader(String name, String surname,
                                             String maxNumOfTeamMembersStr) {
        return new TeamLeaderNededi(name, surname, Integer.parseInt(maxNumOfTeamMembersStr));
    }

    public String getJobDescription() {
        StringBuilder sb = new StringBuilder(employee.getJobDescription());
        sb.append("\nVedu tyto lidi:");
        for (int i = 0; i < numOfTeamMembers; i++) {
            sb.append("\n" + teamMembers[i].toString());
        }
        return sb.toString();
    }

    @Override
    public String toString() {
        return "Jsem " + employee.getName() + " " + employee.getSurname() + ", " + getJobDescription() + ".";
    }
}
