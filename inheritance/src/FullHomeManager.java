import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.util.ArrayList;

    public class FullHomeManager extends JFrame {
        private ArrayList<SmartDevice> devices = new ArrayList<>();
        private JPanel gridPanel;
        private JTextArea uiConsole; // The UI-based console

        public FullHomeManager() {
            initDevices();
            setupDashboard();
        }

        private void initDevices() {
            devices.add(new KitchenAppliance("Smart Refrigerator"));
            devices.add(new KitchenAppliance("Coffee Brewer"));
            devices.add(new KitchenAppliance("Microwave"));
            devices.add(new Security("Front Door Lock"));
            devices.add(new Security("Backyard Camera"));
            devices.add(new Security("Smoke Detector"));
            devices.add(new Entertainment("Main OLED TV"));
            devices.add(new Entertainment("Gaming Console"));
            devices.add(new Entertainment("Music System"));
            devices.add(new Climate("Central AC"));
            devices.add(new Climate("Living Room Heater"));
            devices.add(new Climate("Humidifier"));
        }

        private void setupDashboard() {
            setTitle("HomeControl Pro v6.0");
            setSize(1100, 800);
            setDefaultCloseOperation(EXIT_ON_CLOSE);
            getContentPane().setBackground(new Color(15, 15, 15));
            setLayout(new BorderLayout(10, 10));

            // 1. Top Banner
            JLabel banner = new JLabel("SMART HOME COMMAND CENTER", SwingConstants.CENTER);
            banner.setForeground(new Color(0, 195, 255));
            banner.setFont(new Font("Monospaced", Font.BOLD, 32));
            banner.setBorder(new EmptyBorder(15, 0, 15, 0));
            add(banner, BorderLayout.NORTH);

            // 2. Central Device Grid
            gridPanel = new JPanel(new GridLayout(4, 3, 15, 15));
            gridPanel.setBackground(new Color(15, 15, 15));
            gridPanel.setBorder(new EmptyBorder(0, 20, 10, 20));
            refreshUI();
            add(new JScrollPane(gridPanel), BorderLayout.CENTER);

            // 3. UI CONSOLE (UX Improvement)
            uiConsole = new JTextArea(10, 50);
            uiConsole.setBackground(new Color(25, 25, 25));
            uiConsole.setForeground(new Color(50, 255, 50)); // Matrix Green
            uiConsole.setFont(new Font("Monospaced", Font.PLAIN, 12));
            uiConsole.setEditable(false);

            JScrollPane consoleScroll = new JScrollPane(uiConsole);
            consoleScroll.setBorder(BorderFactory.createTitledBorder(
                    BorderFactory.createLineBorder(Color.DARK_GRAY), "LIVE SYSTEM CONSOLE",
                    TitledBorder.LEFT, TitledBorder.TOP, null, Color.CYAN));

            add(consoleScroll, BorderLayout.SOUTH);

            updateUIConsole("System Booting... 12 Devices Found.");
        }

        private void refreshUI() {
            gridPanel.removeAll();
            for (SmartDevice d : devices) {
                gridPanel.add(createDeviceCard(d));
            }
            gridPanel.revalidate();
            gridPanel.repaint();
        }

        private JButton createDeviceCard(SmartDevice d) {
            String stateStr = d.isOn() ? "ONLINE" : "OFFLINE";
            JButton card = new JButton("<html><center><b>" + d.getName() + "</b><br>" + stateStr + "</center></html>");
            card.setFont(new Font("Segoe UI", Font.PLAIN, 15));
            card.setFocusPainted(false);
            card.setBackground(d.isOn() ? new Color(39, 174, 96) : new Color(44, 62, 80));
            card.setForeground(Color.WHITE);
            card.addActionListener(e -> showControlInterface(d));
            return card;
        }

        private void showControlInterface(SmartDevice d) {
            JDialog dialog = new JDialog(this, d.getName() + " Control Panel", true);
            dialog.setSize(400, 300);
            dialog.setLocationRelativeTo(this);

            JPanel p = new JPanel(new BorderLayout());
            p.setBorder(new EmptyBorder(25, 25, 25, 25));

            if (d.isOn()) {
                p.setBackground(new Color(20, 40, 30)); // Deep Green Theme
                JLabel lbl = new JLabel("DEVICE IS ACTIVE", SwingConstants.CENTER);
                lbl.setFont(new Font("SansSerif", Font.BOLD, 18));
                lbl.setForeground(Color.GREEN);

                JButton btnOff = new JButton("POWER OFF");
                btnOff.addActionListener(e -> {
                    String log = d.setPower(false); // Update Backend
                    updateUIConsole(log);          // Update UI Console
                    dialog.dispose();
                    refreshUI();
                });
                p.add(lbl, BorderLayout.NORTH);
                p.add(btnOff, BorderLayout.CENTER);
            } else {
                p.setBackground(new Color(40, 20, 20)); // Deep Red Theme
                JLabel lbl = new JLabel("DEVICE IS STANDBY", SwingConstants.CENTER);
                lbl.setFont(new Font("SansSerif", Font.BOLD, 18));
                lbl.setForeground(Color.RED);

                JButton btnOn = new JButton("POWER ON");
                btnOn.addActionListener(e -> {
                    String log = d.setPower(true); // Update Backend
                    updateUIConsole(log);         // Update UI Console
                    dialog.dispose();
                    refreshUI();
                });
                p.add(lbl, BorderLayout.NORTH);
                p.add(btnOn, BorderLayout.CENTER);
            }

            dialog.add(p);
            dialog.setVisible(true);
        }

        private void updateUIConsole(String msg) {
            uiConsole.append("> " + msg + "\n");
            uiConsole.setCaretPosition(uiConsole.getDocument().getLength()); // Auto-scroll
        }

        public static void main(String[] args) {
            System.out.println("--- SMART HOME CORE INITIALIZED ---");
            SwingUtilities.invokeLater(() -> new FullHomeManager().setVisible(true));
        }

    }
