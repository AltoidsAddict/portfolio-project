import components.set.Set;
import components.simplewriter.SimpleWriter;
import components.simplewriter.SimpleWriter1L;

public final class RaidReport {

    private RaidReport() {
    }

    private static void populateRoster(RaidRoster roster) {

        roster.addRaider(new Raider("joe", Raider.Role.TANK,
                Raider.Spec.PROTECTION_WARRIOR));

        roster.addRaider(
                new Raider("mamma", Raider.Role.TANK, Raider.Spec.FERAL_DRUID));

        roster.addRaider(new Raider("shmoe", Raider.Role.HEALER,
                Raider.Spec.HOLY_PRIEST));

        roster.addRaider(new Raider("daddie", Raider.Role.HEALER,
                Raider.Spec.RESTORATION_SHAMAN));

        for (int i = 1; i <= 6; i++) {
            roster.addRaider(new Raider("DPS" + i, Raider.Role.DPS,
                    Raider.Spec.FROST_MAGE));
        }
    }

    private static void outputHeader(SimpleWriter out) {
        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head>");
        out.println("<title>Raid Report</title>");
        out.println("</head>");
        out.println("<body>");
        out.println("<h1>Raid Composition Report</h1>");
    }

    private static void outputAssessment(RaidAssessment result,
            SimpleWriter out) {

        out.println("<h2>Raid Assessment</h2>");

        out.println("<p>Raid Size: " + result.currentSize() + "/"
                + result.targetSize() + "</p>");

        out.println("<p>Tanks: " + result.tankCount() + " - "
                + (result.tankCheck() ? "PASS" : "FAIL") + "</p>");

        out.println("<p>Healers: " + result.healsCount() + " - "
                + (result.healCheck() ? "PASS" : "FAIL") + "</p>");

        out.println("<p>DPS: " + result.dpsCount() + " - "
                + (result.dpsCheck() ? "PASS" : "FAIL") + "</p>");

        out.println("<p>Missing Players: " + result.missingPlayers() + "</p>");

        out.println("<p>Excess Players: " + result.excessPlayers() + "</p>");

        out.println("<h3>Raid Status: "
                + (result.isReady() ? "READY" : "NOT READY") + "</h3>");
    }

    private static void outputRoleTable(Set<Raider> raiders, String role,
            SimpleWriter out) {

        out.println("<h2>" + role + "</h2>");
        out.println("<table border=\"1\">");

        out.println("<tr>");
        out.println("<th>Name</th>");
        out.println("<th>Class</th>");
        out.println("<th>Specialization</th>");
        out.println("</tr>");

        for (Raider player : raiders) {
            out.println("<tr>");
            out.println("<td>" + player.name() + "</td>");
            out.println("<td>" + player.playerClass() + "</td>");
            out.println("<td>" + player.spec() + "</td>");
            out.println("</tr>");
        }

        out.println("</table>");
    }

    private static void outputFooter(SimpleWriter out) {
        out.println("</body>");
        out.println("</html>");
    }

    public static void main(String[] args) {

        RaidRoster roster = new RaidRoster1L();
        SimpleWriter out = new SimpleWriter1L("RaidReport.html");

        populateRoster(roster);

        RaidAssessment result = roster.assess(10);

        outputHeader(out);
        outputAssessment(result, out);

        outputRoleTable(roster.listByRole(Raider.Role.TANK), "Tanks", out);

        outputRoleTable(roster.listByRole(Raider.Role.HEALER), "Healers", out);

        outputRoleTable(roster.listByRole(Raider.Role.DPS), "DPS", out);

        outputFooter(out);

        out.close();
    }
}
