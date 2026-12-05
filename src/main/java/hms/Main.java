
package hms;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import java.awt.*;
import java.io.File;
import java.io.PrintWriter;
import java.sql.*;
import java.util.*;
import java.util.List;

public class Main {

    // DEEP TEAL THEME WITH BLACK TEXT
    private static final Color BG = Color.decode("#1F5E6B");
    private static final Color CARD = Color.decode("#EFE9E1");

    private static final Color TEAL = Color.decode("#1F5E6B");
    private static final Color TEAL_DARK = Color.decode("#164650");
    private static final Color TEAL_LIGHT = Color.decode("#E1ECEE");

    private static final Color TEXT = Color.BLACK;
    private static final Color MUTED = Color.BLACK;
    private static final Color LINE = Color.decode("#D5CEC4");

    private static final Color WHITE = Color.WHITE;
    private static final Color OCHRE = Color.decode("#B8863B");

    private final JFrame frame =
            new JFrame("CarePoint | Hospital Management");

    private final JPanel content =
            new JPanel(new BorderLayout());

    private final JLabel pageTitle = new JLabel("Overview");
    private final JLabel pageSubtitle =
            new JLabel("Your hospital at a glance");

    private final JPanel navButtons = new JPanel();

    private final Map<String, JButton> navigation =
            new LinkedHashMap<>();

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(
                        UIManager.getSystemLookAndFeelClassName()
                );
            } catch (Exception ignored) {}

            applyPaletteDefaults();
            new Main().show();
        });
    }

    // GLOBAL COMPONENT COLOURS

    private static void applyPaletteDefaults() {
        Object[][] defaults = {
                {"Panel.background", CARD},
                {"OptionPane.background", CARD},
                {"OptionPane.messageForeground", TEXT},

                {"Label.foreground", TEXT},

                {"Button.background", TEAL_LIGHT},
                {"Button.foreground", TEXT},

                {"TextField.background", CARD},
                {"TextField.foreground", TEXT},
                {"TextArea.background", CARD},
                {"TextArea.foreground", TEXT},

                {"ComboBox.background", CARD},
                {"ComboBox.foreground", TEXT},

                {"List.background", CARD},
                {"List.foreground", TEXT},

                {"Table.background", CARD},
                {"Table.foreground", TEXT},
                {"Table.selectionBackground", TEAL_LIGHT},
                {"Table.selectionForeground", TEXT},

                {"TableHeader.background", TEAL_LIGHT},
                {"TableHeader.foreground", TEXT},

                {"ScrollPane.background", CARD},
                {"Viewport.background", CARD},

                {"ToolTip.background", CARD},
                {"ToolTip.foreground", TEXT}
        };

        for (Object[] item : defaults) {
            UIManager.put((String) item[0], item[1]);
        }
    }

    // START APPLICATION

    private void show() {
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setMinimumSize(new Dimension(1050, 680));
        frame.setSize(1280, 800);
        frame.setLocationRelativeTo(null);
        frame.setLayout(new BorderLayout());

        frame.add(sidebar(), BorderLayout.WEST);
        frame.add(mainShell(), BorderLayout.CENTER);

        navigate("Overview");

        frame.setVisible(true);
    }

    // SIDEBAR

    private JPanel sidebar() {
        JPanel side = new JPanel(new BorderLayout());

        side.setPreferredSize(new Dimension(238, 0));
        side.setBackground(TEAL_LIGHT);
        side.setBorder(new EmptyBorder(22, 16, 18, 16));

        JPanel brand = new JPanel(new BorderLayout(10, 0));
        brand.setOpaque(false);

        JLabel mark = new JLabel("✚", SwingConstants.CENTER);
        mark.setOpaque(true);
        mark.setBackground(TEAL);
        mark.setForeground(Color.WHITE);
        mark.setFont(new Font("Segoe UI", Font.BOLD, 23));
        mark.setPreferredSize(new Dimension(42, 42));

        JPanel brandText = new JPanel();
        brandText.setOpaque(false);
        brandText.setLayout(
                new BoxLayout(brandText, BoxLayout.Y_AXIS)
        );

        JLabel name = new JLabel("CarePoint");
        name.setForeground(Color.BLACK);
        name.setFont(new Font("Segoe UI", Font.BOLD, 19));

        JLabel sub = new JLabel("HOSPITAL MANAGEMENT");
        sub.setForeground(Color.BLACK);
        sub.setFont(new Font("Segoe UI", Font.PLAIN, 9));

        brandText.add(name);
        brandText.add(Box.createVerticalStrut(3));
        brandText.add(sub);

        brand.add(mark, BorderLayout.WEST);
        brand.add(brandText, BorderLayout.CENTER);

        side.add(brand, BorderLayout.NORTH);

        navButtons.setOpaque(false);
        navButtons.setLayout(
                new BoxLayout(navButtons, BoxLayout.Y_AXIS)
        );
        navButtons.setBorder(
                new EmptyBorder(36, 0, 0, 0)
        );

        JLabel section = new JLabel("WORKSPACE");
        section.setForeground(Color.BLACK);
        section.setFont(
                new Font("Segoe UI", Font.BOLD, 10)
        );
        section.setBorder(
                new EmptyBorder(0, 12, 12, 0)
        );

        navButtons.add(section);

        addNav("▦", "Overview");
        addNav("♙", "Patients");
        addNav("✚", "Doctors");
        addNav("▣", "Appointments");
        addNav("＄", "Bills");

        navButtons.add(Box.createVerticalStrut(24));

        JLabel tools = new JLabel("INSIGHTS");
        tools.setForeground(Color.BLACK);
        tools.setFont(
                new Font("Segoe UI", Font.BOLD, 10)
        );
        tools.setBorder(
                new EmptyBorder(0, 12, 12, 0)
        );

        navButtons.add(tools);
        addNav("▤", "Reports");

        side.add(navButtons, BorderLayout.CENTER);

        JPanel footer = new JPanel();
        footer.setOpaque(false);
        footer.setLayout(
                new BoxLayout(footer, BoxLayout.Y_AXIS)
        );

        JSeparator sep = new JSeparator();
        sep.setForeground(TEAL);
        footer.add(sep);
        footer.add(Box.createVerticalStrut(14));

        JLabel db = new JLabel("●  DATABASE CONNECTED");
        db.setForeground(Color.BLACK);
        db.setFont(
                new Font("Segoe UI", Font.BOLD, 10)
        );

        JLabel version = new JLabel(
                "Java Desktop Edition  •  v1.0"
        );
        version.setForeground(Color.BLACK);
        version.setFont(
                new Font("Segoe UI", Font.PLAIN, 10)
        );

        footer.add(db);
        footer.add(Box.createVerticalStrut(7));
        footer.add(version);

        side.add(footer, BorderLayout.SOUTH);

        return side;
    }

    private void addNav(String icon, String label) {
        JButton b = new JButton(
                "  " + icon + "     " + label
        );

        b.setHorizontalAlignment(SwingConstants.LEFT);
        b.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 44)
        );
        b.setPreferredSize(new Dimension(200, 44));
        b.setFont(new Font("Segoe UI", Font.PLAIN, 13));

        b.setForeground(Color.BLACK);
        b.setBackground(TEAL_LIGHT);
        b.setBorder(
                new EmptyBorder(0, 12, 0, 8)
        );

        b.setFocusPainted(false);
        b.setCursor(
                Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)
        );
        b.setOpaque(true);

        b.addActionListener(e -> navigate(label));

        navButtons.add(b);
        navigation.put(label, b);
    }

    // MAIN CONTENT HEADER

    private JPanel mainShell() {
        JPanel shell = new JPanel(new BorderLayout());
        shell.setBackground(BG);

        JPanel top = new JPanel(new BorderLayout());
        top.setBackground(TEAL);
        top.setBorder(
                new CompoundBorder(
                        new MatteBorder(0, 0, 1, 0, TEAL_DARK),
                        new EmptyBorder(20, 30, 18, 30)
                )
        );

        JPanel titles = new JPanel();
        titles.setOpaque(false);
        titles.setLayout(
                new BoxLayout(titles, BoxLayout.Y_AXIS)
        );

        pageTitle.setFont(
                new Font("Segoe UI", Font.BOLD, 23)
        );
        pageTitle.setForeground(Color.WHITE);

        pageSubtitle.setFont(
                new Font("Segoe UI", Font.PLAIN, 12)
        );
        pageSubtitle.setForeground(Color.BLACK);

        titles.add(pageTitle);
        titles.add(Box.createVerticalStrut(4));
        titles.add(pageSubtitle);

        JPanel right = new JPanel(
                new FlowLayout(FlowLayout.RIGHT, 10, 2)
        );
        right.setOpaque(false);

        JLabel today = new JLabel(
                new java.text.SimpleDateFormat(
                        "EEE, dd MMM yyyy"
                ).format(new java.util.Date())
        );

        today.setForeground(Color.BLACK);
        today.setFont(
                new Font("Segoe UI", Font.PLAIN, 12)
        );

        JLabel avatar = new JLabel("  A  ");
        avatar.setOpaque(true);
        avatar.setBackground(TEAL_LIGHT);
        avatar.setForeground(Color.BLACK);
        avatar.setFont(
                new Font("Segoe UI", Font.BOLD, 13)
        );
        avatar.setBorder(
                new EmptyBorder(9, 5, 9, 5)
        );

        right.add(today);
        right.add(avatar);

        top.add(titles, BorderLayout.WEST);
        top.add(right, BorderLayout.EAST);

        content.setBackground(BG);
        content.setBorder(
                new EmptyBorder(24, 30, 28, 30)
        );

        shell.add(top, BorderLayout.NORTH);
        shell.add(content, BorderLayout.CENTER);

        return shell;
    }

    // PAGE NAVIGATION

    private void navigate(String page) {
        for (Map.Entry<String, JButton> entry
                : navigation.entrySet()) {

            boolean selected =
                    entry.getKey().equals(page);

            JButton button = entry.getValue();

            button.setBackground(
                    selected ? CARD : TEAL_LIGHT
            );

            button.setForeground(Color.BLACK);

            button.setBorder(
                    new CompoundBorder(
                            new MatteBorder(
                                    0,
                                    selected ? 3 : 0,
                                    0,
                                    0,
                                    selected ? TEAL : TEAL_LIGHT
                            ),
                            new EmptyBorder(
                                    0,
                                    selected ? 9 : 12,
                                    0,
                                    8
                            )
                    )
            );
        }

        pageTitle.setText(
                page.equals("Overview")
                        ? "Good day, welcome back"
                        : page
        );

        pageSubtitle.setText(
                switch (page) {
                    case "Overview" ->
                            "Here is what's happening at your hospital today.";
                    case "Reports" ->
                            "Explore your hospital database and export records.";
                    default ->
                            "View and manage your "
                                    + page.toLowerCase(Locale.ROOT)
                                    + " records.";
                }
        );

        content.removeAll();

        if (page.equals("Overview")) {
            content.add(dashboard(), BorderLayout.CENTER);
        } else if (page.equals("Reports")) {
            content.add(reports(), BorderLayout.CENTER);
        } else {
            content.add(
                    dataPage(page.toLowerCase(Locale.ROOT)),
                    BorderLayout.CENTER
            );
        }

        content.revalidate();
        content.repaint();
    }

    // DASHBOARD

    private JPanel dashboard() {
        JPanel p = new JPanel(
                new BorderLayout(0, 22)
        );
        p.setOpaque(false);

        JPanel intro = new JPanel(new BorderLayout());
        intro.setOpaque(false);

        JLabel heading = new JLabel("Hospital overview");
        heading.setFont(
                new Font("Segoe UI", Font.BOLD, 17)
        );
        heading.setForeground(Color.WHITE);

        JLabel hint = new JLabel(
                "A quick snapshot of your hospital operations"
        );
        hint.setFont(
                new Font("Segoe UI", Font.PLAIN, 12)
        );
        hint.setForeground(Color.BLACK);

        JPanel it = new JPanel();
        it.setOpaque(false);
        it.setLayout(
                new BoxLayout(it, BoxLayout.Y_AXIS)
        );

        it.add(heading);
        it.add(Box.createVerticalStrut(4));
        it.add(hint);

        intro.add(it, BorderLayout.WEST);
        p.add(intro, BorderLayout.NORTH);

        JPanel center = new JPanel(
                new BorderLayout(0, 18)
        );
        center.setOpaque(false);

        JPanel cards = new JPanel(
                new GridLayout(1, 4, 14, 0)
        );
        cards.setOpaque(false);

        cards.add(statCard(
                "TOTAL PATIENTS",
                count("patients"),
                "Registered patient records",
                "♙",
                TEAL_LIGHT,
                TEAL
        ));

        cards.add(statCard(
                "TOTAL DOCTORS",
                count("doctors"),
                "Available doctor profiles",
                "✚",
                CARD,
                TEAL
        ));

        cards.add(statCard(
                "APPOINTMENTS",
                count("appointments"),
                "Appointments on record",
                "▣",
                TEAL_LIGHT,
                TEAL_DARK
        ));

        cards.add(statCard(
                "BILLS GENERATED",
                count("bills"),
                "Billing records created",
                "＄",
                Color.decode("#F3E8D2"),
                OCHRE
        ));

        center.add(cards, BorderLayout.NORTH);

        JPanel lower = new JPanel(
                new GridLayout(1, 2, 14, 0)
        );
        lower.setOpaque(false);

        lower.add(recentPanel());
        lower.add(quickPanel());

        center.add(lower, BorderLayout.CENTER);

        p.add(center, BorderLayout.CENTER);

        return p;
    }

    private JPanel statCard(
            String label,
            String value,
            String desc,
            String icon,
            Color iconBg,
            Color accent
    ) {
        JPanel card = whiteCard();
        card.setLayout(
                new BorderLayout(0, 12)
        );

        card.setBorder(
                new CompoundBorder(
                        new LineBorder(LINE),
                        new EmptyBorder(18, 18, 18, 18)
                )
        );

        JPanel top = new JPanel(new BorderLayout());
        top.setOpaque(false);

        JLabel l = new JLabel(label);
        l.setFont(
                new Font("Segoe UI", Font.BOLD, 10)
        );
        l.setForeground(Color.BLACK);

        JLabel i = new JLabel(
                icon, SwingConstants.CENTER
        );
        i.setFont(
                new Font("Segoe UI", Font.BOLD, 18)
        );
        i.setForeground(Color.BLACK);
        i.setOpaque(true);
        i.setBackground(iconBg);
        i.setPreferredSize(new Dimension(42, 42));

        top.add(l, BorderLayout.WEST);
        top.add(i, BorderLayout.EAST);

        JLabel v = new JLabel(value);
        v.setFont(
                new Font("Segoe UI", Font.BOLD, 28)
        );
        v.setForeground(Color.BLACK);

        JLabel d = new JLabel(desc);
        d.setFont(
                new Font("Segoe UI", Font.PLAIN, 11)
        );
        d.setForeground(Color.BLACK);

        card.add(top, BorderLayout.NORTH);
        card.add(v, BorderLayout.CENTER);
        card.add(d, BorderLayout.SOUTH);

        return card;
    }

    // RECENT PATIENTS

    private JPanel recentPanel() {
        JPanel panel = whiteCard();
        panel.setLayout(new BorderLayout());

        panel.setBorder(
                new CompoundBorder(
                        new LineBorder(LINE),
                        new EmptyBorder(18, 18, 14, 18)
                )
        );

        JLabel title = new JLabel("Recent patients");
        title.setFont(
                new Font("Segoe UI", Font.BOLD, 15)
        );
        title.setForeground(Color.BLACK);

        JLabel sub = new JLabel(
                "Latest patient records in your database"
        );
        sub.setFont(
                new Font("Segoe UI", Font.PLAIN, 11)
        );
        sub.setForeground(Color.BLACK);

        JPanel h = new JPanel();
        h.setOpaque(false);
        h.setLayout(
                new BoxLayout(h, BoxLayout.Y_AXIS)
        );

        h.add(title);
        h.add(Box.createVerticalStrut(4));
        h.add(sub);

        panel.add(h, BorderLayout.NORTH);

        String[] cols = {
                "PATIENT", "AGE", "GENDER", "PHONE"
        };

        DefaultTableModel m =
                new DefaultTableModel(cols, 0) {
                    @Override
                    public boolean isCellEditable(int r, int c) {
                        return false;
                    }
                };

        try (
                Connection c = Db.connect();
                Statement s = c.createStatement();
                ResultSet r = s.executeQuery(
                        "SELECT name,age,gender,phone "
                                + "FROM patients "
                                + "ORDER BY patient_id DESC LIMIT 5"
                )
        ) {
            while (r.next()) {
                m.addRow(new Object[]{
                        r.getString(1),
                        r.getInt(2),
                        r.getString(3),
                        r.getString(4)
                });
            }
        } catch (Exception e) {
            m.addRow(new Object[]{
                    "Unable to load", "—", "—", "Check DB"
            });
        }

        JTable t = styledTable(m);

        JScrollPane sp = new JScrollPane(t);
        sp.setBorder(new EmptyBorder(12, 0, 0, 0));
        sp.getViewport().setBackground(CARD);

        panel.add(sp, BorderLayout.CENTER);

        return panel;
    }

    // QUICK ACTIONS

    private JPanel quickPanel() {
        JPanel panel = whiteCard();
        panel.setLayout(
                new BorderLayout(0, 14)
        );

        panel.setBorder(
                new CompoundBorder(
                        new LineBorder(LINE),
                        new EmptyBorder(18, 18, 18, 18)
                )
        );

        JLabel title = new JLabel("Quick actions");
        title.setFont(
                new Font("Segoe UI", Font.BOLD, 15)
        );
        title.setForeground(Color.BLACK);

        panel.add(title, BorderLayout.NORTH);

        JPanel actions = new JPanel(
                new GridLayout(4, 1, 0, 10)
        );
        actions.setOpaque(false);

        actions.add(actionButton(
                "＋   Manage patient records", "Patients"
        ));

        actions.add(actionButton(
                "＋   Manage doctor records", "Doctors"
        ));

        actions.add(actionButton(
                "▣   View appointments", "Appointments"
        ));

        actions.add(actionButton(
                "▤   Open reports", "Reports"
        ));

        panel.add(actions, BorderLayout.CENTER);

        return panel;
    }

    private JButton actionButton(String text, String page) {
        JButton b = new JButton(text);

        b.setHorizontalAlignment(SwingConstants.LEFT);
        b.setFont(
                new Font("Segoe UI", Font.PLAIN, 12)
        );

        b.setForeground(Color.BLACK);
        b.setBackground(CARD);
        b.setBorder(
                new CompoundBorder(
                        new LineBorder(LINE),
                        new EmptyBorder(12, 14, 12, 14)
                )
        );

        b.setFocusPainted(false);
        b.setCursor(
                Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)
        );

        b.addActionListener(e -> navigate(page));

        return b;
    }

    // DATA MANAGEMENT

    private JPanel dataPage(String table) {
        JPanel panel = whiteCard();
        panel.setLayout(
                new BorderLayout(0, 14)
        );

        panel.setBorder(
                new CompoundBorder(
                        new LineBorder(LINE),
                        new EmptyBorder(18, 18, 18, 18)
                )
        );

        JPanel head = new JPanel(new BorderLayout());
        head.setOpaque(false);

        JPanel labels = new JPanel();
        labels.setOpaque(false);
        labels.setLayout(
                new BoxLayout(labels, BoxLayout.Y_AXIS)
        );

        JLabel title = new JLabel(cap(table) + " records");
        title.setFont(
                new Font("Segoe UI", Font.BOLD, 16)
        );
        title.setForeground(Color.BLACK);

        JLabel desc = new JLabel(
                "Search, add, update or remove records from your database"
        );
        desc.setFont(
                new Font("Segoe UI", Font.PLAIN, 11)
        );
        desc.setForeground(Color.BLACK);

        labels.add(title);
        labels.add(Box.createVerticalStrut(4));
        labels.add(desc);

        head.add(labels, BorderLayout.WEST);

        JPanel actions = new JPanel(
                new FlowLayout(FlowLayout.RIGHT, 8, 0)
        );
        actions.setOpaque(false);

        JTextField search = new JTextField(15);
        search.setFont(
                new Font("Segoe UI", Font.PLAIN, 12)
        );
        search.setForeground(Color.BLACK);
        search.setBackground(CARD);
        search.setBorder(
                new CompoundBorder(
                        new LineBorder(LINE),
                        new EmptyBorder(8, 10, 8, 10)
                )
        );
        search.setToolTipText("Search visible records");

        JButton refresh = smallButton("↻ Refresh", false);
        JButton add = smallButton("＋ Add record", true);

        actions.add(search);
        actions.add(refresh);
        actions.add(add);

        head.add(actions, BorderLayout.EAST);
        panel.add(head, BorderLayout.NORTH);

        DefaultTableModel model = new DefaultTableModel();
        JTable tableView = styledTable(model);

        JScrollPane scroll = new JScrollPane(tableView);
        scroll.setBorder(new LineBorder(LINE));
        scroll.getViewport().setBackground(CARD);

        panel.add(scroll, BorderLayout.CENTER);

        JLabel countLabel = new JLabel("Loading records…");
        countLabel.setForeground(Color.BLACK);
        countLabel.setFont(
                new Font("Segoe UI", Font.PLAIN, 11)
        );

        final List<String> primary = new ArrayList<>();

        Runnable load = () -> {
            try (
                    Connection c = Db.connect();
                    Statement s = c.createStatement();
                    ResultSet rs = s.executeQuery(
                            "SELECT * FROM `" + safe(table) + "`"
                    )
            ) {
                ResultSetMetaData md = rs.getMetaData();
                int n = md.getColumnCount();

                Vector<String> cols = new Vector<>();

                for (int i = 1; i <= n; i++) {
                    cols.add(md.getColumnLabel(i));
                }

                Vector<Vector<Object>> rows = new Vector<>();

                while (rs.next()) {
                    Vector<Object> row = new Vector<>();

                    for (int i = 1; i <= n; i++) {
                        row.add(rs.getObject(i));
                    }

                    rows.add(row);
                }

                model.setDataVector(rows, cols);

                countLabel.setText(
                        rows.size() + " record(s)  •  "
                                + n + " column(s)"
                );

                primary.clear();
                primary.addAll(primaryKeys(c, table));

            } catch (Exception ex) {
                model.setDataVector(
                        new Object[][]{},
                        new Object[]{"Database error"}
                );

                countLabel.setText(ex.getMessage());
            }
        };

        load.run();

        refresh.addActionListener(e -> load.run());

        search.getDocument().addDocumentListener(
                new javax.swing.event.DocumentListener() {

                    private void apply() {
                        String q = search.getText();

                        if (tableView.getRowSorter()
                                instanceof TableRowSorter<?> sorter) {
                            sorter.setRowFilter(
                                    q.isBlank()
                                            ? null
                                            : RowFilter.regexFilter(
                                                    "(?i)" +
                                                    java.util.regex.Pattern.quote(q)
                                            )
                            );
                        }
                    }

                    @Override
                    public void insertUpdate(
                            javax.swing.event.DocumentEvent e
                    ) {
                        apply();
                    }

                    @Override
                    public void removeUpdate(
                            javax.swing.event.DocumentEvent e
                    ) {
                        apply();
                    }

                    @Override
                    public void changedUpdate(
                            javax.swing.event.DocumentEvent e
                    ) {
                        apply();
                    }
                }
        );

        add.addActionListener(
                e -> editRecord(table, null, load)
        );

        JButton edit = smallButton("✎  Edit selected", false);
        JButton del = smallButton("Delete selected", false);

        JPanel bottom = new JPanel(new BorderLayout());
        bottom.setOpaque(false);

        JPanel bottomButtons = new JPanel(
                new FlowLayout(FlowLayout.RIGHT, 8, 0)
        );
        bottomButtons.setOpaque(false);
        bottomButtons.add(edit);
        bottomButtons.add(del);

        bottom.add(countLabel, BorderLayout.WEST);
        bottom.add(bottomButtons, BorderLayout.EAST);

        panel.add(bottom, BorderLayout.SOUTH);

        edit.addActionListener(e -> {
            int row = tableView.getSelectedRow();

            if (row < 0) {
                msg("Select a record to edit.");
                return;
            }

            int modelRow =
                    tableView.convertRowIndexToModel(row);

            Map<String, Object> values =
                    new LinkedHashMap<>();

            for (int i = 0; i < model.getColumnCount(); i++) {
                values.put(
                        model.getColumnName(i),
                        model.getValueAt(modelRow, i)
                );
            }

            editRecord(table, values, load);
        });

        del.addActionListener(e -> {
            int row = tableView.getSelectedRow();

            if (row < 0) {
                msg("Select a record to delete.");
                return;
            }

            if (primary.isEmpty()) {
                msg("No primary key found; deletion is disabled for this table.");
                return;
            }

            int modelRow =
                    tableView.convertRowIndexToModel(row);

            String key = primary.get(0);

            Object val = model.getValueAt(
                    modelRow,
                    model.findColumn(key)
            );

            if (JOptionPane.showConfirmDialog(
                    frame,
                    "Delete this record? This cannot be undone.",
                    "Confirm delete",
                    JOptionPane.YES_NO_OPTION
            ) != JOptionPane.YES_OPTION) {
                return;
            }

            try (
                    Connection c = Db.connect();
                    PreparedStatement ps = c.prepareStatement(
                            "DELETE FROM `" + safe(table)
                                    + "` WHERE `" + safe(key) + "`=?"
                    )
            ) {
                ps.setObject(1, val);

                int changed = ps.executeUpdate();

                if (changed > 0) {
                    msg("Record deleted successfully.");
                    load.run();
                } else {
                    msg("No record was deleted. Refresh the list and try again.");
                }

            } catch (Exception ex) {
                if (isParentForeignKeyViolation(ex)) {
                    JOptionPane.showMessageDialog(
                            frame,
                            "This record cannot be deleted because other records "
                                    + "are linked to it (for example, appointments or bills).\n\n"
                                    + "Those related records are being protected, "
                                    + "and no data was deleted.",
                            "Record is in use",
                            JOptionPane.WARNING_MESSAGE
                    );
                } else {
                    error(ex);
                }
            }
        });

        return panel;
    }

    // ADD AND EDIT RECORDS

    private void editRecord(
            String table,
            Map<String, Object> old,
            Runnable reload
    ) {
        try (Connection c = Db.connect()) {
            DatabaseMetaData meta = c.getMetaData();

            Map<String, String> types = new LinkedHashMap<>();
            Set<String> auto = new HashSet<>();

            try (
                    ResultSet rs = meta.getColumns(
                            c.getCatalog(), null, table, null
                    )
            ) {
                while (rs.next()) {
                    String col = rs.getString("COLUMN_NAME");

                    types.put(col, rs.getString("TYPE_NAME"));

                    if ("YES".equalsIgnoreCase(
                            rs.getString("IS_AUTOINCREMENT")
                    )) {
                        auto.add(col);
                    }
                }
            }

            if (types.isEmpty()) {
                msg("Could not read table columns.");
                return;
            }

            JPanel form = new JPanel(new GridBagLayout());
            form.setBackground(CARD);

            GridBagConstraints g = new GridBagConstraints();
            g.insets = new Insets(5, 6, 5, 6);
            g.fill = GridBagConstraints.HORIZONTAL;
            g.weightx = 1;

            Map<String, JTextField> fields = new LinkedHashMap<>();

            int y = 0;

            for (String col : types.keySet()) {
                if (old == null && auto.contains(col)) {
                    continue;
                }

                g.gridx = 0;
                g.gridy = y;
                g.weightx = 0;

                JLabel label = new JLabel(col);
                label.setForeground(Color.BLACK);
                label.setFont(
                        new Font("Segoe UI", Font.PLAIN, 12)
                );

                form.add(label, g);

                g.gridx = 1;
                g.weightx = 1;

                JTextField field = new JTextField(
                        old == null
                                ? ""
                                : Objects.toString(old.get(col), ""),
                        22
                );

                field.setBackground(CARD);
                field.setForeground(Color.BLACK);
                field.setFont(
                        new Font("Segoe UI", Font.PLAIN, 12)
                );

                fields.put(col, field);
                form.add(field, g);

                y++;
            }

            int result = JOptionPane.showConfirmDialog(
                    frame,
                    new JScrollPane(form),
                    old == null ? "Add " + table : "Edit " + table,
                    JOptionPane.OK_CANCEL_OPTION,
                    JOptionPane.PLAIN_MESSAGE
            );

            if (result != JOptionPane.OK_OPTION) {
                return;
            }

            if (old == null) {
                String cols = String.join(
                        ",",
                        fields.keySet().stream()
                                .map(x -> "`" + safe(x) + "`")
                                .toList()
                );

                String marks = String.join(
                        ",",
                        Collections.nCopies(fields.size(), "?")
                );

                try (
                        PreparedStatement ps = c.prepareStatement(
                                "INSERT INTO `" + safe(table)
                                        + "` (" + cols + ") VALUES ("
                                        + marks + ")"
                        )
                ) {
                    int i = 1;

                    for (JTextField f : fields.values()) {
                        ps.setString(i++, f.getText().trim());
                    }

                    ps.executeUpdate();
                }

            } else {
                List<String> keys = primaryKeys(c, table);

                if (keys.isEmpty()) {
                    msg("No primary key found; editing is disabled for this table.");
                    return;
                }

                String set = String.join(
                        ",",
                        fields.keySet().stream()
                                .map(x -> "`" + safe(x) + "`=?")
                                .toList()
                );

                String where = String.join(
                        " AND ",
                        keys.stream()
                                .map(x -> "`" + safe(x) + "`=?")
                                .toList()
                );

                try (
                        PreparedStatement ps = c.prepareStatement(
                                "UPDATE `" + safe(table)
                                        + "` SET " + set
                                        + " WHERE " + where
                        )
                ) {
                    int i = 1;

                    for (JTextField f : fields.values()) {
                        ps.setString(i++, f.getText().trim());
                    }

                    for (String key : keys) {
                        ps.setObject(i++, old.get(key));
                    }

                    ps.executeUpdate();
                }
            }

            reload.run();

        } catch (Exception ex) {
            error(ex);
        }
    }

    // REPORTS

    private JPanel reports() {
        JPanel p = new JPanel(
                new BorderLayout(0, 16)
        );
        p.setOpaque(false);

        JPanel intro = whiteCard();
        intro.setLayout(
                new BorderLayout(0, 8)
        );

        intro.setBorder(
                new CompoundBorder(
                        new LineBorder(LINE),
                        new EmptyBorder(20, 20, 20, 20)
                )
        );

        JLabel h = new JLabel("Database summary");
        h.setFont(
                new Font("Segoe UI", Font.BOLD, 16)
        );
        h.setForeground(Color.BLACK);

        JLabel d = new JLabel(
                "Review the tables currently available in hospital_db."
        );
        d.setFont(
                new Font("Segoe UI", Font.PLAIN, 12)
        );
        d.setForeground(Color.BLACK);

        JPanel tx = new JPanel();
        tx.setOpaque(false);
        tx.setLayout(
                new BoxLayout(tx, BoxLayout.Y_AXIS)
        );

        tx.add(h);
        tx.add(d);

        intro.add(tx, BorderLayout.NORTH);

        String[] cols = {
                "TABLE NAME", "RECORD COUNT", "COLUMNS"
        };

        DefaultTableModel m =
                new DefaultTableModel(cols, 0) {
                    @Override
                    public boolean isCellEditable(int r, int c) {
                        return false;
                    }
                };

        try (
                Connection c = Db.connect();
                ResultSet rs = c.getMetaData().getTables(
                        c.getCatalog(),
                        null,
                        "%",
                        new String[]{"TABLE"}
                )
        ) {
            while (rs.next()) {
                String name = rs.getString("TABLE_NAME");

                try (
                        Statement s = c.createStatement();
                        ResultSet r = s.executeQuery(
                                "SELECT COUNT(*) FROM `" + safe(name) + "`"
                        )
                ) {
                    r.next();

                    int columnCount = 0;

                    try (
                            ResultSet cr = c.getMetaData().getColumns(
                                    c.getCatalog(),
                                    null,
                                    name,
                                    null
                            )
                    ) {
                        while (cr.next()) {
                            columnCount++;
                        }
                    }

                    m.addRow(new Object[]{
                            name,
                            r.getLong(1),
                            columnCount
                    });
                }
            }

        } catch (Exception ex) {
            m.addRow(new Object[]{
                    "Database error", ex.getMessage(), ""
            });
        }

        JTable t = styledTable(m);

        JScrollPane sp = new JScrollPane(t);
        sp.setPreferredSize(new Dimension(500, 250));
        sp.setBorder(new LineBorder(LINE));
        sp.getViewport().setBackground(CARD);

        intro.add(sp, BorderLayout.CENTER);

        JButton export = smallButton(
                "↓ Export table list as CSV", true
        );

        export.addActionListener(e -> exportCsv(m));

        JPanel bottom = new JPanel(
                new FlowLayout(FlowLayout.RIGHT)
        );
        bottom.setOpaque(false);
        bottom.add(export);

        p.add(intro, BorderLayout.CENTER);
        p.add(bottom, BorderLayout.SOUTH);

        return p;
    }

    // CSV EXPORT

    private void exportCsv(DefaultTableModel m) {
        JFileChooser fc = new JFileChooser();

        fc.setSelectedFile(
                new File("hospital_database_summary.csv")
        );

        if (fc.showSaveDialog(frame)
                != JFileChooser.APPROVE_OPTION) {
            return;
        }

        try (PrintWriter out =
                     new PrintWriter(fc.getSelectedFile())) {

            for (int c = 0; c < m.getColumnCount(); c++) {
                if (c > 0) {
                    out.print(',');
                }

                out.print(m.getColumnName(c));
            }

            out.println();

            for (int r = 0; r < m.getRowCount(); r++) {
                for (int c = 0; c < m.getColumnCount(); c++) {
                    if (c > 0) {
                        out.print(',');
                    }

                    String v = Objects.toString(
                            m.getValueAt(r, c), ""
                    ).replace("\"", "\"\"");

                    out.print('"' + v + '"');
                }

                out.println();
            }

            msg("CSV exported successfully.");

        } catch (Exception ex) {
            error(ex);
        }
    }

    // FOREIGN KEY PROTECTION

    private boolean isParentForeignKeyViolation(Exception ex) {
        Throwable current = ex;

        while (current != null) {
            if (current instanceof SQLException sql) {
                String state = sql.getSQLState();

                if ("23000".equals(state)
                        && sql.getErrorCode() == 1451) {
                    return true;
                }

                if (sql.getErrorCode() == 1451) {
                    return true;
                }
            }

            current = current.getCause();
        }

        return false;
    }

    // DATABASE HELPERS

    private String count(String table) {
        try (
                Connection c = Db.connect();
                Statement s = c.createStatement();
                ResultSet r = s.executeQuery(
                        "SELECT COUNT(*) FROM `" + safe(table) + "`"
                )
        ) {
            r.next();
            return String.valueOf(r.getInt(1));

        } catch (Exception e) {
            return "—";
        }
    }

    private List<String> primaryKeys(
            Connection c,
            String table
    ) throws SQLException {
        List<String> keys = new ArrayList<>();

        try (
                ResultSet rs = c.getMetaData().getPrimaryKeys(
                        c.getCatalog(),
                        null,
                        table
                )
        ) {
            while (rs.next()) {
                keys.add(rs.getString("COLUMN_NAME"));
            }
        }

        return keys;
    }

    // TABLE STYLING

    private JTable styledTable(DefaultTableModel model) {
        JTable t = new JTable(model);

        t.setFont(
                new Font("Segoe UI", Font.PLAIN, 12)
        );

        t.setBackground(CARD);
        t.setForeground(Color.BLACK);
        t.setRowHeight(38);
        t.setShowVerticalLines(false);
        t.setGridColor(LINE);

        t.setSelectionBackground(TEAL_LIGHT);
        t.setSelectionForeground(Color.BLACK);

        t.setFillsViewportHeight(true);
        t.setAutoCreateRowSorter(true);

        t.getTableHeader().setFont(
                new Font("Segoe UI", Font.BOLD, 10)
        );

        t.getTableHeader().setForeground(Color.BLACK);
        t.getTableHeader().setBackground(TEAL_LIGHT);

        t.getTableHeader().setPreferredSize(
                new Dimension(0, 38)
        );

        t.getTableHeader().setBorder(
                new MatteBorder(0, 0, 1, 0, LINE)
        );

        return t;
    }

    // CARD BACKGROUND

    private JPanel whiteCard() {
        JPanel p = new JPanel();
        p.setBackground(CARD);
        return p;
    }

    // BUTTON STYLING

    private JButton smallButton(
            String text,
            boolean primary
    ) {
        JButton b = new JButton(text);

        b.setFont(
                new Font("Segoe UI", Font.BOLD, 11)
        );

        b.setForeground(Color.BLACK);

        b.setBackground(
                primary ? TEAL_LIGHT : CARD
        );

        b.setBorder(
                new CompoundBorder(
                        new LineBorder(primary ? TEAL_DARK : LINE),
                        new EmptyBorder(9, 13, 9, 13)
                )
        );

        b.setFocusPainted(false);
        b.setCursor(
                Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)
        );
        b.setOpaque(true);

        return b;
    }

    // GENERAL HELPERS

    private String safe(String name) {
        if (!name.matches("[A-Za-z0-9_]+")) {
            throw new IllegalArgumentException(
                    "Unexpected SQL identifier"
            );
        }

        return name;
    }

    private String cap(String s) {
        return s.substring(0, 1).toUpperCase(Locale.ROOT)
                + s.substring(1);
    }

    private void msg(String s) {
        JOptionPane.showMessageDialog(
                frame,
                s,
                "CarePoint",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    private void error(Exception e) {
        JOptionPane.showMessageDialog(
                frame,
                e.getMessage(),
                "Operation failed",
                JOptionPane.ERROR_MESSAGE
        );
    }
}
