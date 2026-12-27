package succinctstaticgraphgui;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.awt.event.*;
import java.util.*;
import java.util.BitSet;


public class SuccinctStaticGraphGUI extends JFrame {

    CardLayout card = new CardLayout();
    JPanel mainPanel = new JPanel(card);

    Graph graph = new Graph();
    GraphPanel graphPanel = new GraphPanel(graph);

    JTextArea queryOutput = new JTextArea();

    public SuccinctStaticGraphGUI() {
        setTitle("Succinct Static Graph Representation");
        setSize(1200, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        add(createTopBar(), BorderLayout.NORTH);

        mainPanel.add(createGraphPage(), "PAGE1");
        mainPanel.add(createQueryPage(), "PAGE2");
        mainPanel.add(createVisualizationPage(), "PAGE3");

        add(mainPanel, BorderLayout.CENTER);
        card.show(mainPanel, "PAGE1");
    }

    
    private JPanel createTopBar() {
        JPanel bar = new JPanel() {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                GradientPaint gp = new GradientPaint(0, 0, new Color(52,102,164),
                        0, getHeight(), new Color(41,128,185));
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        bar.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        bar.setLayout(new FlowLayout(FlowLayout.LEFT, 15, 5));

        JButton b1 = gradientButton("Graph Creation");
        JButton b2 = gradientButton("Perform Queries");
        JButton b3 = gradientButton("Graph Visualization");

        b1.addActionListener(e -> card.show(mainPanel, "PAGE1"));
        b2.addActionListener(e -> card.show(mainPanel, "PAGE2"));
        b3.addActionListener(e -> card.show(mainPanel, "PAGE3"));

        bar.add(b1);
        bar.add(b2);
        bar.add(b3);

        return bar;
    }

    private JButton gradientButton(String text) {
        JButton b = new JButton(text);
        b.setFont(new Font("Arial", Font.BOLD, 15));
        b.setForeground(Color.WHITE);
        b.setFocusPainted(false);
        b.setContentAreaFilled(false);
        b.setOpaque(false);
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        b.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        b.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                b.setForeground(new Color(255,220,120));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                b.setForeground(Color.WHITE);
            }
        });
        b.setUI(new RoundedButtonUI(new Color(66,133,244), new Color(52,102,204)));
        return b;
    }


  
    private JPanel createGraphPage() {

        JPanel outer = new JPanel(new BorderLayout());

        JLabel project = new JLabel("Succinct Static Graph Representation", JLabel.CENTER);
        project.setFont(new Font("Arial", Font.BOLD, 36));
        project.setForeground(new Color(52, 102, 164));
        project.setBorder(BorderFactory.createEmptyBorder(30, 0, 10, 0));
        outer.add(project, BorderLayout.NORTH);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(245,247,250));
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(12,12,12,12);

        JTextField nodeField = new JTextField(10);
        JTextField fromField = new JTextField(5);
        JTextField toField = new JTextField(5);

        nodeField.setFont(new Font("Arial", Font.PLAIN, 14));
        fromField.setFont(new Font("Arial", Font.PLAIN, 14));
        toField.setFont(new Font("Arial", Font.PLAIN, 14));

        JButton createBtn = gradientButton("Create Graph");
        JButton addEdgeBtn = gradientButton("Add Edge");
        JButton lockBtn = gradientButton("Lock Graph");

        addEdgeBtn.setEnabled(false);

        JLabel title = new JLabel("Graph Creation", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 32));
        c.gridx = 0; c.gridy = 0; c.gridwidth = 2;
        panel.add(title,c);

        c.gridwidth = 1; c.gridy++;
        panel.add(new JLabel("Total Nodes:"),c);
        c.gridx = 1;
        panel.add(nodeField,c);

        c.gridx=0;c.gridy++;c.gridwidth=2;
        panel.add(createBtn,c);

        c.gridwidth=1;c.gridy++;
        panel.add(new JLabel("From Node:"),c);
        c.gridx=1;
        panel.add(fromField,c);

        c.gridx=0;c.gridy++;
        panel.add(new JLabel("To Node:"),c);
        c.gridx=1;
        panel.add(toField,c);

        c.gridx=0;c.gridy++; panel.add(addEdgeBtn,c);
        c.gridx=1; panel.add(lockBtn,c);

        
        createBtn.addActionListener(e -> {
            try {
                int n = Integer.parseInt(nodeField.getText());
                if(n <= 0) throw new NumberFormatException();
                graph.init(n);
                JOptionPane.showMessageDialog(this, "Graph created with " + n + " nodes");
                addEdgeBtn.setEnabled(true);
            } catch(NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Enter valid positive integer for nodes!");
            }
        });

        addEdgeBtn.addActionListener(e -> {
            try {
                int u = Integer.parseInt(fromField.getText());
                int v = Integer.parseInt(toField.getText());
                if(u<0 || u>=graph.n || v<0 || v>=graph.n) throw new Exception();
                graph.addEdge(u,v);
            } catch(Exception ex) {
                JOptionPane.showMessageDialog(this,"Enter valid node IDs (0 to n-1)");
            }
        });

        lockBtn.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, "Graph has been locked.\nNo more edges can be added.");
            addEdgeBtn.setEnabled(false);
        });

        outer.add(panel,BorderLayout.CENTER);
        return outer;
    }


  
    private JPanel createQueryPage() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(245,247,250));

        JPanel left = new JPanel(new GridLayout(6,1,10,10));
        left.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(52,102,164),2),
                "Queries", TitledBorder.CENTER, TitledBorder.TOP,
                new Font("Arial",Font.BOLD,16), new Color(52,102,164)
        ));
        left.setBackground(new Color(245,247,250));

        JTextField nodeQuery = new JTextField();
        JButton neighborsBtn = gradientButton("Get Neighbors");
        JButton degreeBtn = gradientButton("Get Degree");
        JButton memoryBtn = gradientButton("Memory Performance");

        queryOutput.setEditable(false);
        queryOutput.setBackground(new Color(240,240,240));
        queryOutput.setFont(new Font("Consolas",Font.PLAIN,14));
        queryOutput.setBorder(BorderFactory.createLineBorder(new Color(52,102,164),2));

        left.add(new JLabel("Node ID:"));
        left.add(nodeQuery);
        left.add(neighborsBtn);
        left.add(degreeBtn);
        left.add(memoryBtn);

        panel.add(left,BorderLayout.WEST);
        panel.add(new JScrollPane(queryOutput),BorderLayout.CENTER);

        neighborsBtn.addActionListener(e -> {
            try {
                int u = Integer.parseInt(nodeQuery.getText());
                if(u<0||u>=graph.n) throw new Exception();
                queryOutput.setText("Neighbors of " + u + ":\n" + graph.neighbors(u));
            } catch(Exception ex) { JOptionPane.showMessageDialog(this,"Enter valid node ID!"); }
        });

        degreeBtn.addActionListener(e -> {
            try {
                int u = Integer.parseInt(nodeQuery.getText());
                if(u<0||u>=graph.n) throw new Exception();
                queryOutput.setText("Degree of " + u + " = " + graph.degree(u));
            } catch(Exception ex) { JOptionPane.showMessageDialog(this,"Enter valid node ID!"); }
        });

        memoryBtn.addActionListener(e -> {
            long matrixBits = (long)graph.n * graph.n;
            long bitsetBits = graph.totalEdges();
            long compressedBits = bitsetBits/2;
            queryOutput.setText(
                    "MEMORY PERFORMANCE (BITS)\n\n" +
                    "Adjacency Matrix : " + matrixBits + " bits\n" +
                    "Succinct (BitSet) : " + bitsetBits + " bits\n" +
                    "Compressed Est.  : " + compressedBits + " bits\n\n" +
                    "Memory Saved ≈ " + (100 - (compressedBits*100/matrixBits)) + " %"
            );
        });

        return panel;
    }


  
    private JPanel createVisualizationPage() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createLineBorder(new Color(52,102,164),2));
        panel.add(graphPanel,BorderLayout.CENTER);
        return panel;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() ->
                new SuccinctStaticGraphGUI().setVisible(true)
        );
    }
}



class Graph {
    int n;
    BitSet[] adj;
    Map<Long,Integer> multiEdges = new HashMap<>();

    void init(int nodes){
        n=nodes;
        adj = new BitSet[n];
        for(int i=0;i<n;i++) adj[i]=new BitSet(n);
        multiEdges.clear();
    }

    void addEdge(int u,int v){
        adj[u].set(v);
        adj[v].set(u);
        long key = ((long)u)*n+v;
        multiEdges.put(key,multiEdges.getOrDefault(key,0)+1);
        if(u!=v){
            long key2 = ((long)v)*n+u;
            multiEdges.put(key2,multiEdges.getOrDefault(key2,0)+1);
        }
    }

    Set<Integer> neighbors(int u){
        Set<Integer> res = new HashSet<>();
        for(int i=adj[u].nextSetBit(0); i>=0; i=adj[u].nextSetBit(i+1))
            res.add(i);
        return res;
    }

    int degree(int u){
        int deg=0;
        for(int i:neighbors(u)){
            long key = ((long)u)*n+i;
            deg+=multiEdges.getOrDefault(key,0);
        }
        return deg;
    }

    int totalEdges(){
        int sum=0;
        for(int count:multiEdges.values()) sum+=count;
        return sum/2;
    }
}

/* ===========================
GRAPH VISUALIZATION PANEL
=========================== */
class GraphPanel extends JPanel {

    Graph graph;
    Map<Integer,Point> pos = new HashMap<>();
    Random rand = new Random();

    static final int MAX_VISUAL_NODES = 500;
    static final int NODE_RADIUS = 10;
    static final int MIN_DIST = 28;

    int selectedNode=-1;
    Set<Integer> highlighted = new HashSet<>();

    GraphPanel(Graph g){
        graph=g;
        setBackground(Color.WHITE);
        addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e){
                for(int i: pos.keySet()){
                    Point p = pos.get(i);
                    if(e.getPoint().distance(p)<=NODE_RADIUS){
                        selectedNode=i;
                        highlighted.clear();
                        highlighted.add(i);
                        highlighted.addAll(graph.neighbors(i));
                        repaint();
                        return;
                    }
                }
            }
        });
    }

    private void generateLayout(){
        if(!pos.isEmpty()) return;
        int w=getWidth()-60, h=getHeight()-60;
        if(w<=0||h<=0) return;
        for(int i=0;i<graph.n;i++){
            Point p; boolean ok;
            do{
                ok=true;
                p=new Point(30+rand.nextInt(w),30+rand.nextInt(h));
                for(Point o:pos.values()) if(p.distance(o)<MIN_DIST) ok=false;
            }while(!ok);
            pos.put(i,p);
        }
    }

    protected void paintComponent(Graphics g){
        super.paintComponent(g);
        Graphics2D g2=(Graphics2D)g;

        if(graph.n==0) return;
        if(graph.n>MAX_VISUAL_NODES){
            g2.setColor(Color.RED);
            g2.setFont(new Font("Arial",Font.BOLD,18));
            String msg="Graph too large to visualize (Max 500 nodes). Perform queries only.";
            FontMetrics fm = g2.getFontMetrics();
            g2.drawString(msg,(getWidth()-fm.stringWidth(msg))/2,getHeight()/2);
            return;
        }

        generateLayout();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,RenderingHints.VALUE_ANTIALIAS_ON);

        g2.setColor(Color.LIGHT_GRAY);
        for(int u=0;u<graph.n;u++){
            Point pu = pos.get(u);
            for(int v=graph.adj[u].nextSetBit(0);v>=0;v=graph.adj[u].nextSetBit(v+1)){
                if(u<=v){
                    long key = ((long)u)*graph.n+v;
                    int count=graph.multiEdges.getOrDefault(key,1);
                    if(u==v){
                        for(int k=0;k<count;k++){
                            int size=20+k*6;
                            g2.drawArc(pu.x-size/2,pu.y-size/2,size,size,0,270);
                        }
                    } else {
                        Point pv = pos.get(v);
                        for(int k=0;k<count;k++){
                            int offset = (k-(count-1)/2.0>0?1:-1)*(k+1)*6;
                            int mx=(pu.x+pv.x)/2+offset;
                            int my=(pu.y+pv.y)/2-offset;
                            g2.drawLine(pu.x,pu.y,mx,my);
                            g2.drawLine(mx,my,pv.x,pv.y);
                        }
                    }
                }
            }
        }

        g2.setFont(new Font("Arial",Font.BOLD,8));
        for(int i:pos.keySet()){
            Point p = pos.get(i);
            if(i==selectedNode) g2.setColor(Color.RED);
            else if(highlighted.contains(i)) g2.setColor(Color.ORANGE);
            else g2.setColor(new Color(66,133,244));

            g2.fillOval(p.x-NODE_RADIUS,p.y-NODE_RADIUS,NODE_RADIUS*2,NODE_RADIUS*2);
            g2.setColor(Color.WHITE);
            String s=""+i;
            FontMetrics fm=g2.getFontMetrics();
            g2.drawString(s,p.x-fm.stringWidth(s)/2,p.y+fm.getAscent()/2-1);
        }
    }
}



class RoundedButtonUI extends javax.swing.plaf.basic.BasicButtonUI {
    private Color startColor, endColor;
    public RoundedButtonUI(Color start, Color end){ startColor=start; endColor=end; }
    public void paint(Graphics g,JComponent c){
        Graphics2D g2=(Graphics2D)g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,RenderingHints.VALUE_ANTIALIAS_ON);
        JButton b=(JButton)c;
        int w=b.getWidth(); int h=b.getHeight();
        GradientPaint gp=new GradientPaint(0,0,startColor,0,h,endColor);
        g2.setPaint(gp);
        g2.fillRoundRect(0,0,w,h,15,15);
        g2.setColor(Color.BLACK);
        g2.drawRoundRect(0,0,w-1,h-1,15,15);
        super.paint(g,c);
    }
}
