import javax.swing.*;
import java.awt.*;
import java.util.*;

public class QuizScreen extends GradientPanel {

    // ─── All questions ────────────────────────────
    private static final String[][] ALL_Q = {
        {"butterfly","A butterfly lands softly on your hand in a dream. What does it truly mean?","A beautiful transformation is happening and something new is beginning in your life","You are afraid of small things in your daily life","Summer is approaching and change is in the weather"},
        {"flying","You are soaring freely above golden clouds in your dream. What does this reveal?","You desire freedom and are rising above the challenges in your waking life","You are physically tired and your body wants rest","You will take a long journey by air very soon"},
        {"book","You find a glowing book in your dream filled with beautiful maps. What does it mean?","You are seeking knowledge and new experiences are waiting for you to discover","You have been forgetting to study and your mind is reminding you","Someone will give you an important message soon"},
        {"stars","You reach out and a star melts into warm golden light in your hand. What does this mean?","Your goals and dreams are within reach if you keep moving forward with belief","You stay up too late at night and need more sleep","Fame and recognition are coming to you very soon"},
        {"water","Warm gentle rain falls around you and you feel deeply relieved. What does water represent?","Your emotions are being cleansed and your inner peace is being restored","Your body needs more hydration in your waking life","A storm is coming and you should prepare yourself"},
        {"tree","You sit beneath an ancient tree and feel its deep roots beneath the earth. What does it mean?","You are growing stronger and your connection to your roots and family gives you stability","You should spend more time outdoors surrounded by nature","You need to plant a garden or care for plants at home"},
        {"light","A warm golden light fills a dark room and you feel completely safe. What does it symbolise?","Clarity and hope are arriving and a breakthrough moment is near in your life","You should wake up earlier and let more sunlight into your home","A spiritual reward is coming to you as payment for your good deeds"},
        {"moon","A full silver moon glows above you and fills you with quiet wonder. What does it mean?","Your imagination and hidden inner world are rich and full of beautiful mystery","You are a night person and your energy peaks after sunset","Romance and love are coming your way in the near future"},
        {"ship","You stand at the bow of a beautiful ship sailing toward a glowing horizon. What does it mean?","You are on an important life journey and the destination ahead holds great promise","You have a hidden talent for sailing and the sea is calling you","Travel plans are forming and you will visit somewhere near water"},
        {"ocean","You swim in a warm glowing ocean and feel no fear at all. What does the ocean represent?","You are exploring your deep emotions and finding peace within your own mind","You need a holiday near the sea to recharge your energy","You are physically exhausted and your body is asking for rest"},
        {"rainbow","A perfect rainbow arches across the sky after a gentle rain. What does it truly mean?","Hope and success are arriving after a period of difficulty and patient waiting","The weather in your area is about to change dramatically","You are an overly optimistic person who needs to be more realistic"},
        {"sun","The sun rises and floods everything with warm golden energy. What does it symbolise?","Positivity and clarity are returning to your life and your energy is being restored","You need more Vitamin D and should spend more time outdoors in sunlight","Summer is your favourite season and it is coming around again"},
        {"flower","A field of beautiful flowers blooms all around you in every colour. What does this mean?","Personal growth and happiness are blossoming beautifully in your life right now","You should take up gardening as a relaxing new hobby","Someone you know will send you a gift of flowers very soon"},
        {"garden","You walk through a lush perfect garden filled with abundance and colour. What does it mean?","Peace, harmony and abundance are growing steadily in your inner and outer life","You need to spend more time outdoors tending to living things","Your home needs more greenery and decorative plants to feel complete"},
        {"cloud","You float gently on a soft warm cloud high above the world below. What does it mean?","Your imagination is rich and you are in a state of deep comfort and creative relaxation","You are avoiding your responsibilities by daydreaming too much","Rain is coming soon and you should carry an umbrella with you"},
        {"castle","You stand inside a magnificent castle that feels like it was built just for you. What does it mean?","Your ambitions are grand and you have the inner strength to achieve great things","You romanticise the past too much and need to focus on the present","You will travel to Europe and visit historical buildings very soon"},
        {"river","You follow a clear sparkling river through a peaceful valley. What does it represent?","Your life is moving forward with purpose and each moment leads naturally to the next","You need to drink more water and stay better hydrated every day","A journey near water is coming and it will bring unexpected surprises"},
        {"horse","A magnificent white horse runs freely beside you across an open plain. What does it mean?","You have great inner strength and a powerful desire for freedom in your life","You have a natural talent with animals that you have not yet discovered","You will go horse riding soon and discover a new passion for it"},
        {"diamond","You hold a perfect glowing diamond in your open palm. What does it truly represent?","Your inner strength and true value are precious and cannot be taken from you","Financial success and material wealth are on their way to you very soon","You desire luxury and expensive things more than is healthy for you"},
        {"pearl","You discover a single perfect pearl inside an oyster at the bottom of a calm sea. What does it mean?","Wisdom and hidden beauty have grown inside you through patience and quiet struggle","You will receive a piece of expensive jewellery as a meaningful gift","You spend too much time searching for perfection in yourself and others"},
        {"music","Beautiful music fills the air around you and moves you to happy tears. What does it symbolise?","Your creative spirit and emotional world are alive and asking to be expressed","You should learn a musical instrument as it would bring you great satisfaction","Someone important in your life wants to communicate something meaningful to you"},
        {"friend","A dear friend appears in your dream and sits quietly beside you without words. What does it mean?","You deeply value trust and companionship and your bonds with others give you strength","You have been neglecting your friendships and need to reach out to someone","A new friendship is forming that will become very important to your life"},
        {"cat","A gentle cat curls up in your lap and purrs softly in your dream. What does it represent?","Your curiosity and independence are your greatest strengths — trust your instincts","You are a natural animal lover and should consider getting a pet","Luck and good fortune are coming your way in the near future"},
        {"dog","A loyal dog walks faithfully beside you no matter where you go. What does it mean?","Deep loyalty and unconditional love surround you and your relationships are your true wealth","You are missing a pet from your past and your heart is calling for that connection","You need to be more protective and watchful of the people around you"},
        {"bird","A beautiful bird lands on your shoulder and sings only for you. What does it symbolise?","Hope and freedom are alive in you and your spirit is ready to soar beyond all limits","Something in your physical health needs gentle attention and care","Good news is travelling toward you and will arrive very soon"},
        {"lion","A powerful lion walks gently beside you and protects you from all harm. What does it mean?","Courage and quiet confidence live inside you — you are stronger than you currently believe","You have a naturally dominant personality that others find both inspiring and intimidating","You will travel to a wild and exotic place that changes your perspective on life"},
        {"angel","A glowing angel watches over you silently as you sleep peacefully. What does it represent?","You are protected and guided and peace is surrounding you during a time of uncertainty","You have done something kind and the universe is rewarding you with its blessing","Your spiritual beliefs are growing stronger and calling you toward deeper reflection"},
        {"key","A golden key appears in your hand and suddenly all doors around you open. What does it mean?","You already hold the solution to your problems — the answer has been inside you all along","Someone is about to offer you an exciting and unexpected opportunity","You will move to a new home or begin a new chapter in a completely new place"},
        {"door","A beautiful door glowing with warm light stands open just for you. What does it symbolise?","A powerful new beginning is waiting for you and all you need to do is walk through it","You are curious about what lies ahead but fear is holding you back from moving forward","Someone in your life is keeping an important secret that will soon be revealed"},
        {"bridge","You cross a beautiful stone bridge over a calm river with ease. What does it represent?","You are successfully moving through a major transition and the other side holds great things","You are about to form a deep and meaningful new connection with someone","A journey involving crossing water is coming and it will bring great reward"},
        {"mirror","You look in a mirror and your reflection smiles back with warmth and pride. What does it mean?","You are growing into who you truly are and your self image is becoming clearer and more loving","Vanity is something you need to be more mindful of in your daily interactions","Someone close to you sees you more clearly and more kindly than you see yourself"},
        {"treasure","You dig up a chest and inside you find a perfect portrait of your own face. What does it mean?","The greatest treasure you will ever find is the hidden talents and gifts that already live in you","Financial success and material wealth are finally on their way to reward your hard work","You have been too focused on external success and forgetting your own inner value"},
        {"crown","A crown is placed gently on your head and it fits perfectly without any weight. What does it mean?","You are stepping into your own leadership and recognising your worth with quiet confidence","You are about to receive an award or public recognition for something you have worked hard for","Others see you as a natural leader even when you do not yet see that quality in yourself"},
        {"car","You are driving a car smoothly and confidently down an open sunlit road. What does it represent?","You are in full control of your life's direction and moving forward with clarity and purpose","You should have your real car serviced as a practical and necessary precaution","A road trip or long journey is coming that will bring adventure and new perspective"},
        {"money","Golden coins rain down gently and fill your hands with warmth. What does money represent?","You are beginning to recognise your own worth and abundance is entering your mindset","Financial improvement is genuinely on its way and your situation will soon change","You are becoming more generous and your relationship with value is healthily shifting"},
    };

    // ─── Use SymbolEncyclopedia for meanings ──────
    // Fix 2 — no hardcoded meanings
    private final SymbolEncyclopedia enc =
        new SymbolEncyclopedia();

    // ─── State ───────────────────────────────────
    private String[][] questions;
    private int qIdx     = 0;
    private int score    = 0;
    private int correct  = 0;
    private static final int    POINTS_EACH = 10;
    private static final int    TOTAL_Q     = 10;
    private static final double PASS_PCT    = 70.0;

    // ─── UI ──────────────────────────────────────
    private JPanel    centerHolder;
    private Game      game;
    private UserProfile prof;

    // ─── Constructor ─────────────────────────────
    public QuizScreen(Game game, UserProfile prof) {
        this.game = game;
        this.prof = prof;
        setLayout(new BorderLayout());

        // Pick 10 random questions
        ArrayList<String[]> pool =
            new ArrayList<>(Arrays.asList(ALL_Q));
        Collections.shuffle(pool);
        questions = pool.subList(0, TOTAL_Q)
                        .toArray(new String[0][]);

        // Top bar
        JPanel topBar = new JPanel(
            new FlowLayout(FlowLayout.LEFT, 20, 14));
        topBar.setOpaque(false);

        PurpleButton backBtn =
            new PurpleButton("← Back", true);
        backBtn.addActionListener(e ->
            game.showMainMenu(prof));

        JLabel titleLbl = new JLabel("Dream Quiz");
        titleLbl.setFont(Theme.FONT_TITLE2);
        titleLbl.setForeground(Theme.PURPLE_DARK);

        topBar.add(backBtn);
        topBar.add(titleLbl);
        add(topBar, BorderLayout.NORTH);

        centerHolder = new JPanel(
            new BorderLayout());
        centerHolder.setOpaque(false);
        centerHolder.setBorder(
            BorderFactory.createEmptyBorder(
                0, 50, 30, 50));
        add(centerHolder, BorderLayout.CENTER);

        showQuestion();
    }

    // ─── Show question — Quiz.java format ────────
    private void showQuestion() {
        centerHolder.removeAll();

        if (qIdx >= questions.length) {
            showResults();
            return;
        }

        String[] q     = questions[qIdx];
        String sym     = q[0];
        String qText   = q[1];
        String correctAnswer = q[2];
        String wrong1  = q[3];
        String wrong2  = q[4];

        // Shuffle options like Quiz.java
        ArrayList<String> opts = new ArrayList<>(
            Arrays.asList(correctAnswer, wrong1, wrong2));
        Collections.shuffle(opts);
        int correctIdx = opts.indexOf(correctAnswer);

        GlassPanel card = new GlassPanel(20);
        card.setLayout(new BorderLayout(0, 16));
        card.setBorder(BorderFactory
            .createEmptyBorder(24, 28, 24, 28));

        // ── Progress row ──────────────────────────
        JPanel progressRow = new JPanel(
            new BorderLayout(10, 0));
        progressRow.setOpaque(false);

        JProgressBar bar = new JProgressBar(
            0, questions.length);
        bar.setValue(qIdx);
        bar.setStringPainted(false);
        bar.setForeground(Theme.PURPLE);
        bar.setBackground(
            new Color(200, 150, 230, 60));
        bar.setBorderPainted(false);
        bar.setPreferredSize(new Dimension(0, 7));

        // Fix 1 — Quiz.java format: "Question X of Y"
        JLabel counter = new JLabel(
            "Question " + (qIdx + 1)
            + " of " + questions.length
            + "   •   +" + score + " pts");
        counter.setFont(Theme.FONT_SMALL);
        counter.setForeground(Theme.TEXT_LIGHT);

        progressRow.add(bar,     BorderLayout.CENTER);
        progressRow.add(counter, BorderLayout.EAST);

        // ── Question text ─────────────────────────
        JTextArea qArea = new JTextArea(qText);
        qArea.setFont(new Font(
            "Segoe UI", Font.BOLD, 16));
        qArea.setForeground(Theme.TEXT);
        qArea.setOpaque(false);
        qArea.setEditable(false);
        qArea.setLineWrap(true);
        qArea.setWrapStyleWord(true);
        qArea.setFocusable(false);
        qArea.setBorder(BorderFactory
            .createEmptyBorder(10, 0, 10, 0));

        // ── Options ───────────────────────────────
        JPanel optPanel = new JPanel();
        optPanel.setOpaque(false);
        optPanel.setLayout(new BoxLayout(
            optPanel, BoxLayout.Y_AXIS));

        // ── Feedback panel ────────────────────────
        JPanel feedbackPanel = new JPanel();
        feedbackPanel.setOpaque(false);
        feedbackPanel.setLayout(new BoxLayout(
            feedbackPanel, BoxLayout.Y_AXIS));
        feedbackPanel.setPreferredSize(new Dimension(Integer.MAX_VALUE, 130));
feedbackPanel.setMinimumSize(new Dimension(0, 130));
feedbackPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 130));

        // ── Next button ───────────────────────────
        PurpleButton nextBtn = new PurpleButton(
            qIdx + 1 >= questions.length
                ? "See Results →"
                : "Next Question →");
        nextBtn.setVisible(false);
        nextBtn.setAlignmentX(
            Component.RIGHT_ALIGNMENT);
        nextBtn.addActionListener(e -> {
            qIdx++;
            showQuestion();
        });

       
        char[] letters   = {'A', 'B', 'C'};
        JPanel[] optBtns = new JPanel[3];

        for (int i = 0; i < 3; i++) {
            final int idx = i;
            JPanel optBtn = optionRow(
                letters[i], opts.get(i));
            optBtns[i] = optBtn;

            optBtn.addMouseListener(
              new java.awt.event.MouseAdapter() {
                public void mouseClicked(
                    java.awt.event.MouseEvent e) {

                    // Disable all
                    for (JPanel ob : optBtns)
                        ob.removeMouseListener(
                          ob.getMouseListeners()[0]);

                    boolean isCorrect =
                        (idx == correctIdx);

                   if (isCorrect) {
    score += POINTS_EACH;
    prof.getPlayer().addScore(POINTS_EACH); // ← ADD
    QuizScreen.this.correct++;
    colorOption(optBtn, true, false);
    feedbackPanel.removeAll();
    feedbackPanel.add(
        feedbackCard(true, correctAnswer, sym));
} else {
    colorOption(optBtn, false, true);
    colorOption(optBtns[correctIdx], true, false);
    feedbackPanel.removeAll();
    feedbackPanel.add(
        feedbackCard(false, correctAnswer, sym));
}

                    feedbackPanel.revalidate();
                    feedbackPanel.repaint();
                    nextBtn.setVisible(true);
                    card.revalidate();
                    card.repaint();
                }
              });

            optPanel.add(optBtn);
            optPanel.add(
                Box.createVerticalStrut(10));
        }

        // ── Assemble ──────────────────────────────
        JPanel top = new JPanel(
            new BorderLayout(0, 8));
        top.setOpaque(false);
        top.add(progressRow, BorderLayout.NORTH);
        top.add(qArea,       BorderLayout.CENTER);

        JPanel bottom = new JPanel();
        bottom.setOpaque(false);
        bottom.setLayout(new BoxLayout(
            bottom, BoxLayout.Y_AXIS));
        bottom.add(optPanel);
        bottom.add(Box.createVerticalStrut(8));
        bottom.add(feedbackPanel);
        bottom.add(Box.createVerticalStrut(10));
        bottom.add(nextBtn);

        card.add(top,    BorderLayout.NORTH);
        card.add(bottom, BorderLayout.CENTER);

        centerHolder.add(card,
            BorderLayout.CENTER);
        centerHolder.revalidate();
        centerHolder.repaint();
    }

 
   private JPanel optionRow(char letter, String text) {
    
    // Solid base color — no alpha
    Color normalBg = new Color(240, 228, 255);
    Color hoverBg  = new Color(220, 195, 255);
    Color normalBadge = Theme.PURPLE;
    Color hoverBadge  = Theme.PURPLE_DARK;

    JPanel p = new JPanel(new BorderLayout(0, 0));
    p.setOpaque(true);
    p.setBackground(normalBg); 
    p.setBorder(BorderFactory.createCompoundBorder(
        new RoundBorder(
            new Color(180, 130, 220), 14),
        BorderFactory.createEmptyBorder(
            0, 0, 0, 14)));
    p.setCursor(Cursor.getPredefinedCursor(
        Cursor.HAND_CURSOR));
    p.setMaximumSize(
        new Dimension(Integer.MAX_VALUE, 55));

    // Letter badge
    JLabel badge = new JLabel(
        String.valueOf(letter),
        SwingConstants.CENTER);
    badge.setFont(new Font( "Segoe UI", Font.BOLD, 16));
    badge.setForeground(Color.WHITE);
    badge.setOpaque(true);
    badge.setBackground(normalBadge);
    badge.setPreferredSize(new Dimension(48, 55));

    // Answer text
    JLabel txt = new JLabel(text);
    txt.setFont(new Font(
        "Segoe UI", Font.PLAIN, 14));
    txt.setForeground(Theme.TEXT);
    txt.setOpaque(false); 
    txt.setBorder(BorderFactory
        .createEmptyBorder(0, 14, 0, 0));

    p.add(badge, BorderLayout.WEST);
    p.add(txt,   BorderLayout.CENTER);

   
    p.addMouseListener(
        new java.awt.event.MouseAdapter() {
        public void mouseEntered(
                java.awt.event.MouseEvent e) {
            p.setBackground(hoverBg);
            badge.setBackground(hoverBadge);
            
        }
        public void mouseExited(
                java.awt.event.MouseEvent e) {
            p.setBackground(normalBg);
            badge.setBackground(normalBadge);
        }
    });

    return p;
}
  
    private void colorOption(JPanel p,
            boolean isCorrect, boolean isWrong) {
        JLabel badge = (JLabel) p.getComponent(0);
        JLabel txt   = (JLabel) p.getComponent(1);

        if (isCorrect) {
            p.setBackground(Theme.CORRECT_BG);
            p.setBorder(BorderFactory
                .createCompoundBorder(
                    new RoundBorder(
                        Theme.CORRECT_BORDER, 14),
                    BorderFactory.createEmptyBorder(
                        0, 0, 0, 14)));
            badge.setBackground(
                Theme.CORRECT_BORDER);
            badge.setForeground(Color.WHITE);
            txt.setForeground(Theme.CORRECT_TEXT);
        } else if (isWrong) {
            p.setBackground(Theme.WRONG_BG);
            p.setBorder(BorderFactory
                .createCompoundBorder(
                    new RoundBorder(
                        Theme.WRONG_BORDER, 14),
                    BorderFactory.createEmptyBorder(
                        0, 0, 0, 14)));
            badge.setBackground(Theme.WRONG_BORDER);
            badge.setForeground(Color.WHITE);
            txt.setForeground(Theme.WRONG_TEXT);
        }
        p.repaint();
    }

 
    private GlassPanel feedbackCard(
            boolean isCorrect,
            String correctAnswer,
            String sym) {

        GlassPanel card = new GlassPanel(14);
        card.setLayout(new BoxLayout(
            card, BoxLayout.Y_AXIS));
        
        card.setBorder(BorderFactory
            .createEmptyBorder(12, 16, 12, 16));
        card.setAlignmentX(
            Component.LEFT_ALIGNMENT);

        // Get meaning from SymbolEncyclopedia
        String meaning = enc.getMeaning(sym);

        if (isCorrect) {
            card.setBackground(
                new Color(100, 200, 120, 40));

            JLabel tick = new JLabel(
                "  Correct!  +" + POINTS_EACH
                + " pts");
            tick.setFont(Theme.FONT_BOLD);
            tick.setForeground(Theme.CORRECT_TEXT);
            tick.setAlignmentX(
                Component.LEFT_ALIGNMENT);

            JLabel placeholder = new JLabel(" "); 
             placeholder.setFont(Theme.FONT_SMALL);
    placeholder.setAlignmentX(Component.LEFT_ALIGNMENT);

            
            JLabel meaningLbl = new JLabel(
                 meaning);
            meaningLbl.setFont(Theme.FONT_SMALL);
            meaningLbl.setForeground(
                new Color(40, 100, 50));
            meaningLbl.setAlignmentX(
                Component.LEFT_ALIGNMENT);

            card.add(tick);
            card.add(placeholder);
            card.add(Box.createVerticalStrut(6));
            card.add(meaningLbl);

        } else {
            card.setBackground(
                new Color(220, 80, 80, 20));

            JLabel cross = new JLabel(
                "  Wrong!");
            cross.setFont(Theme.FONT_BOLD);
            cross.setForeground(Theme.WRONG_TEXT);
            cross.setAlignmentX(
                Component.LEFT_ALIGNMENT);

            JLabel corrLbl = new JLabel(
                "Correct answer:");
            corrLbl.setFont(Theme.FONT_SMALL);
            corrLbl.setForeground(Theme.TEXT_LIGHT);
            corrLbl.setAlignmentX(
                Component.LEFT_ALIGNMENT);

            JTextArea corrText =
                new JTextArea(correctAnswer);
            corrText.setFont(new Font(
                "Segoe UI", Font.BOLD, 13));
            corrText.setForeground(
                Theme.PURPLE_DARK);
            corrText.setOpaque(false);
            corrText.setEditable(false);
            corrText.setLineWrap(true);
            corrText.setWrapStyleWord(true);
            corrText.setFocusable(false);
            corrText.setAlignmentX(
                Component.LEFT_ALIGNMENT);

            // Meaning from encyclopedia
            JLabel meaningLbl = new JLabel(
                 meaning);
            meaningLbl.setFont(Theme.FONT_SMALL);
            meaningLbl.setForeground(
                Theme.TEXT_LIGHT);
            meaningLbl.setAlignmentX(
                Component.LEFT_ALIGNMENT);

            card.add(cross);
            card.add(Box.createVerticalStrut(4));
            card.add(corrLbl);
            card.add(corrText);
            card.add(Box.createVerticalStrut(6));
            card.add(meaningLbl);
        }
        return card;
    }

    // ─── Results screen ───────────────────────────
    private void showResults() {
        centerHolder.removeAll();

        double percent = (correct * 100.0)
            / questions.length;
      
        String grade = percent >= 80
            ? "A  —  Master Interpreter"
            : percent >= 60 ? "B  —  Skilled Dreamer"
            :percent >= 40 ? "C  —  Curious Explorer"
            :             "D  —  Keep Practicing";

        GlassPanel card = new GlassPanel(22);
        card.setLayout(new GridBagLayout());
        card.setBorder(BorderFactory
            .createEmptyBorder(30, 40, 30, 40));

        GridBagConstraints g =
            new GridBagConstraints();
        g.gridx = 0;
        g.fill  = GridBagConstraints.HORIZONTAL;
        g.insets = new Insets(8, 0, 8, 0);

        JLabel done = new JLabel(
            "Quiz Complete!",
            SwingConstants.CENTER);
        done.setFont(Theme.FONT_TITLE);
        done.setForeground(Theme.PURPLE_DARK);
        g.gridy = 1;
        card.add(done, g);

        JLabel scoreLbl = new JLabel(
            "+" + score + " pts",
            SwingConstants.CENTER);
        scoreLbl.setFont(new Font(
            "Segoe UI", Font.BOLD, 34));
        scoreLbl.setForeground(Theme.PURPLE);
        g.gridy = 2;
        card.add(scoreLbl, g);

        // Quiz.java format results
        JLabel stats = new JLabel(
            "Correct :  " + correct
            + " / " + questions.length
            + "   •   " + grade,
            SwingConstants.CENTER);
        stats.setFont(Theme.FONT_PLAIN);
        stats.setForeground(Theme.TEXT_LIGHT);
        g.gridy = 3;
        card.add(stats, g);

       PurpleButton retBtn = new PurpleButton(
    "Return to Menu");
retBtn.setPreferredSize(new Dimension(200, 44));
retBtn.addActionListener(e -> {  // ← THIS WAS MISSING
    UserProfile.savePlayer();
    game.showMainMenu(prof);
});
g.gridy  = 5;
g.insets = new Insets(20, 0, 0, 0);
card.add(retBtn, g);

        centerHolder.add(card,
            BorderLayout.CENTER);
        centerHolder.revalidate();
        centerHolder.repaint();
    }

    // ─── Round border helper ──────────────────────
    static class RoundBorder
            extends javax.swing.border
                           .AbstractBorder {
        private Color color;
        private int   radius;

        RoundBorder(Color c, int r) {
            color = c; radius = r;
        }

        public void paintBorder(Component c,
                Graphics g, int x, int y,
                int w, int h) {
            Graphics2D g2 =
                (Graphics2D) g.create();
            g2.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(color);
            g2.setStroke(new BasicStroke(1.5f));
            g2.drawRoundRect(x, y,
                w-1, h-1, radius, radius);
            g2.dispose();
        }

        public Insets getBorderInsets(
                Component c) {
            return new Insets(
                radius/2, radius/2,
                radius/2, radius/2);
        }
    }
}