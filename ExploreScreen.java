import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;



public class ExploreScreen extends JPanel {

  
    private static final String[][][] STORIES = {
  { // Story 1
        {"The Sunlit Garden","🌸",
         "You wake up in a sunlit garden you have never seen before.\n\nRoses, jasmine and lavender fill the air with sweetness.\nThe light here is golden and soft, like the last hour before dusk.\n\nA small wooden gate stands ahead of you.\nA winding path disappears to the left.",
         "Open the wooden gate","🚪",
         "Follow the winding path","🌿"},
        {"You open the gate and step into a vast meadow.\n\nHundreds of butterflies rise from the grass around you\nlike a living cloud of colour and light.\n\nOne drifts down and lands on your finger.\nIt folds its wings slowly, perfectly still.",
         "🦋",
         "Stay still. Let it rest.","✋",
         "The butterfly stays with you for a long peaceful moment.\nYou feel something quietly shifting inside you.\nWhen it finally flies away, you feel lighter than before.",
         "butterfly",
         "Release it gently back to the sky","🌬️",
         "It rises and joins the others in a swirling colourful cloud.\nYou watch them dance freely in the golden afternoon light.\nA deep sense of joy and freedom fills your chest.",
         "flying"},
        {"The path winds between rows of perfectly kept flower beds.\n\nYou find a stone bench beside a small trickling fountain.\nThe sound of the water is the only sound in the world.\n\nA gardener nearby looks up and smiles at you\nas if she has been expecting you all along.",
         "🌺",
         "Sit by the fountain and rest","💧",
         "The sound of water soothes every anxious thought.\nYou breathe deeply and feel perfectly at peace.\nThe garden feels like it was made only for you.",
         "garden",
         "Walk over and speak with the gardener","🌱",
         "She tells you every flower here has a hidden meaning.\nShe points to one — it blooms only for those ready to grow.\nYou reach out and it opens fully in your hand.",
         "flower"}
      },
      { // Story 2
        {"The Rooftop at Sunrise","🌅",
         "You are standing on the roof of a tall building at sunrise.\n\nThe city stretches endlessly below you in golden morning light.\nYou can see for miles in every direction.\n\nA warm wind rises from somewhere far below\nand lifts your hair gently upward.",
         "Spread your arms and lean into the wind","🌬️",
         "Sit at the edge and watch the sunrise","☀️"},
        {"You lean forward and the wind catches you completely.\n\nYour feet leave the rooftop and you rise slowly into the sky.\nThe city shrinks below you like a toy.\n\nYou are soaring now. Really soaring.\nThe sky is enormous and impossibly blue.",
         "🦅",
         "Fly toward the mountains on the horizon","⛰️",
         "You soar above snowcapped peaks and feel invincible.\nEagles fly beside you without fear.\nYou understand that no obstacle is too high to rise above.",
         "flying",
         "Glide down over the river far below","🏙️",
         "You glide low over the shimmering river.\nThe water reflects the sky and you cannot tell where one ends.\nYou feel completely at peace with your life.",
         "river"},
        {"You sit on the edge and watch the sun climb the sky.\n\nThe city slowly wakes below you —\nlights flicker on one by one like small answers.\n\nYou feel grateful for this quiet moment\nabove everything and everyone.",
         "🌤️",
         "Close your eyes and breathe it all in","🌬️",
         "The warmth of the sun fills you completely from the inside.\nEvery worry dissolves like morning mist burning away.\nYou carry this warmth with you as the dream slowly fades.",
         "sun",
         "Watch the clouds drift past at eye level","☁️",
         "The clouds form shapes — faces, animals, whole landscapes.\nYou see a horse galloping, a ship sailing, a bird in perfect flight.\nYour imagination feels boundless and full of wonder.",
         "cloud"}
      },
      { // Story 3
        {"The Ancient Library","📚",
         "You find yourself inside a vast and ancient library.\n\nShelves stretch upward to a ceiling lost in soft golden mist.\nThe air smells of old paper and candlewax and something else —\nsomething like memory.\n\nEvery book on every shelf seems to glow faintly from within.",
         "Take a glowing book from the shelf","📖",
         "Follow the spiralling staircase upward","🌀"},
        {"The book falls open to a page with your name at the top.\n\nBelow your name is a map of everywhere you have ever been.\nAnd below that, a path marked clearly\nto everywhere you are going.\n\nThe ink is still fresh.",
         "🗺️",
         "Read the path carefully to the very end","👁️",
         "Every page holds a lesson you have already lived through.\nThe final page simply says — you already know what to do.\nYou close it feeling wise, certain and deeply understood.",
         "book",
         "Close the book and keep it close","🔑",
         "You tuck the book under your arm and it feels weightless.\nSomehow you know it will always be there when you need it.\nYou feel prepared for whatever comes next.",
         "key"},
        {"The staircase winds up through floors of ancient knowledge.\n\nAt the very top is a small round room.\nOne desk. One candle. Perfect silence.\n\nOn the desk sits a sealed letter\naddressed to you in handwriting you almost recognise.",
         "✉️",
         "Open the letter and read it slowly","🕯️",
         "The letter contains answers to questions you never asked aloud.\nIt is written in your own handwriting from a future version of you.\nIt ends with the words — you are going to be alright.",
         "stars",
         "Leave it sealed. Sit in the candlelight.","🌙",
         "You sit in the warm candlelight and breathe deeply.\nThe silence here feels ancient and full of quiet wisdom.\nYou leave feeling more patient and more at peace.",
         "pearl"}
      },
      { // Story 4
        {"The Golden Shore","🌊",
         "You are standing barefoot on a warm sandy beach at dawn.\n\nThe ocean stretches before you in shades of turquoise and gold.\nThe waves are gentle and the air smells of salt and open space.\n\nEverything here is unhurried.\nEverything here is yours.",
         "Walk into the water up to your knees","🌊",
         "Sit on the sand and watch the waves","🐚"},
        {"The water is perfectly warm and crystal clear around your feet.\n\nYou can see colourful fish darting between your toes.\nA wave rises gently beneath you\nand lifts you completely off the ground.\n\nFor a moment you are weightless.",
         "🐬",
         "Let the wave carry you out to open water","🌊",
         "The ocean cradles you like you belong there completely.\nDolphins appear and swim slow circles around you.\nYou feel held, free and deeply connected to the world.",
         "ocean",
         "Dive down toward the glowing sea floor","🌊",
         "You dive and the ocean floor glows with soft blue light.\nA single perfect pearl rests in an open oyster before you.\nYou take it gently and it fills your hand with warmth.",
         "pearl"},
        {"You sit and let the waves wash over your feet rhythmically.\n\nThe sun rises higher and paints the sky\nin shades of pink and gold you have no names for.\n\nA white horse appears on the shore\nand walks slowly, steadily toward you.",
         "🐴",
         "Stay still. Let the horse come to you.","🤲",
         "The horse presses its face gently into your open hand.\nIts warmth and calm strength pass through you completely.\nYou feel brave and grounded in a way you rarely do.",
         "horse",
         "Rise and walk beside it along the shore","🌅",
         "You walk together along the shoreline in perfect silence.\nThe horse matches your pace exactly without being asked.\nYou feel a deep partnership — like you were always meant to meet.",
         "friend"}
      },
      { // Story 5
        {"The Castle at Sunset","🏰",
         "You arrive at the gates of a magnificent castle at sunset.\n\nIts towers glow amber and rose against the darkening sky.\nThe gates stand open and soft warm light pours out from within\nlike an invitation that has been waiting a very long time.",
         "Walk through the gates into the castle","🏰",
         "Explore the castle gardens first","🌹"},
        {"Inside, a grand hall stretches before you lit by chandeliers.\n\nLong tables are set with a beautiful feast for hundreds.\nEvery person there turns and smiles as you enter —\nas if they have been waiting only for you.",
         "👑",
         "Take your seat at the head of the table","✨",
         "A crown is placed gently on your head — it fits perfectly.\nEveryone raises their glass and the hall fills with warmth.\nYou feel recognised, celebrated and completely at home.",
         "crown",
         "Explore the rooms beyond the great hall","🗝️",
         "You find a treasury room filled with golden light.\nAt its centre sits a chest with your name carved on the lid.\nInside are not jewels but a mirror showing your very best self.",
         "treasure"},
        {"The gardens are filled with roses climbing ancient stone walls.\n\nA fountain at the centre plays music as water falls.\nYou find a hidden door in the wall\ncovered entirely in climbing vines.",
         "🌿",
         "Push open the hidden door","🌳",
         "Beyond the door is a moonlit courtyard with a single tree.\nIts branches hold hundreds of lanterns glowing softly.\nYou sit beneath it and feel completely sheltered and known.",
         "tree",
         "Sit by the fountain and listen","🎵",
         "The music from the fountain tells a story without words.\nIt plays the melody of every happy memory you have ever had.\nYou close your eyes and let it fill every part of you.",
         "music"}
      },
      { // Story 6
        {"The Mountain Trail","⛰️",
         "You are climbing a gentle mountain trail on a clear morning.\n\nPine trees line the path and birds sing from every branch.\nThe air is fresh and crisp —\nit feels like the very first breath of spring.\n\nAhead the path splits in two.",
         "Keep climbing toward the summit","🏔️",
         "Rest beside the clear mountain stream","💧"},
        {"You reach the summit and the whole world opens below you.\n\nThe sky is impossibly blue and perfectly clear\nin every direction as far as you can see.\n\nYou feel a deep sense of achievement rising through you\nlike warmth from the earth itself.",
         "🌄",
         "Stand with your arms wide and breathe it in","💎",
         "The wind wraps around you like a warm embrace.\nEvery fear and doubt drops away from you in this moment.\nYou understand that you are capable of far more than you knew.",
         "diamond",
         "Look for the path leading down the other side","🌉",
         "The path descends through wildflower meadows and streams.\nEach step down feels like walking into a new version of your life.\nYou arrive at the bottom feeling ready for everything ahead.",
         "bridge"},
        {"You sit beside the stream and let your feet rest in cool water.\n\nThe water carries small flowers downstream past your feet.\nA deer walks quietly from the trees\nand drinks right beside you without any fear at all.",
         "🦌",
         "Sit very still. Let the deer stay.","🌿",
         "The deer rests beside you for a long peaceful while.\nYou feel completely trusted and at one with the world.\nWhen it leaves you feel a quiet gratitude you cannot name.",
         "garden",
         "Follow the stream to see where it leads","🌈",
         "The stream winds through trees and opens into a small valley.\nA rainbow stretches perfectly from one hill to the other.\nYou stand at the centre of it and everything glows.",
         "rainbow"}
      },
      { // Story 7
        {"The Summer Night Sky","🌙",
         "You are lying in a field of soft grass on a warm summer night.\n\nThe sky above you is alive with more stars\nthan you have ever seen in your life.\n\nA meteor streaks across the darkness\nand leaves a trail of gold that lingers.",
         "Make a wish on the shooting star","⭐",
         "Wait and watch for what comes next","🌌"},
        {"The moment you make your wish the sky seems to answer.\n\nThree more meteors streak across in a perfect arc above you.\nThe universe feels close and listening.\n\nYou feel heard in a way you rarely do\nin the waking world.",
         "✨",
         "Close your eyes and hold the feeling","🌟",
         "The feeling is warm and certain and fills your whole body.\nYou know without doubt that what you hope for is coming.\nYou drift deeper into the dream with complete faith.",
         "stars",
         "Sit up and search for the constellations","🌙",
         "The constellations slowly begin to move and rearrange.\nThey form a map pointing somewhere you have always wanted to go.\nYou memorise every detail before the sky returns to stillness.",
         "moon"},
        {"You wait and the whole sky begins to shimmer\nlike it is slowly breathing.\n\nA gentle auroral glow appears —\ncurtains of green and violet swaying in silence.\n\nMusic seems to come from somewhere deep inside the light.",
         "🎆",
         "Walk toward the glowing auroral lights","🎵",
         "The lights swirl around you in waves of colour and sound.\nYou feel as though you are inside the most beautiful music ever made.\nEverything in your heart feels expressed and understood.",
         "music",
         "Lie back and let them wash over you","💜",
         "The colours wash over you like the gentlest rain.\nEvery worry lifts and is replaced with wonder.\nYou wake from this dream feeling more rested than you ever have.",
         "light"}
      },
      { // Story 8
        {"The River Journey","🚣",
         "You are sitting in a small wooden boat\non a calm, winding river.\n\nWeeping willows trail their fingers in the water beside you.\nThe current is gentle and carries you slowly forward\nthrough a world that feels ancient and perfectly still.",
         "Let the river carry you wherever it goes","🌊",
         "Pick up the oar and steer to the right bank","🌿"},
        {"The river curves slowly and opens into a wide sunlit lake.\n\nA group of people wave from the far shore.\nYou recognise every single face.\nThey are your people —\nevery one of them smiling just for you.",
         "👥",
         "Row to shore and join them","🤗",
         "They pull your boat to shore and embrace you all at once.\nLaughter and conversation fill the warm afternoon air.\nYou feel completely surrounded by love and belonging.",
         "friend",
         "Wave back and keep drifting peacefully","⛵",
         "The lake widens into a glittering sea. The sun sets behind you.\nA large beautiful ship appears on the horizon and sails toward you.\nYou climb aboard and feel the grand adventure beginning.",
         "ship"},
        {"You steer to the bank and pull the boat up onto soft grass.\n\nJust beyond the trees a market is alive with colour and noise.\nThe smell of spices, flowers and fresh bread\nreaches you on the warm air.",
         "🏪",
         "Walk into the market and explore freely","💎",
         "A vendor hands you a small box tied with golden ribbon.\nInside is a diamond that catches every colour of the market light.\nYou hold it up and it scatters rainbows across everything.",
         "diamond",
         "Find a quiet tree and watch it all","🌳",
         "From beneath the tree the whole scene feels like a painting.\nYou realise how much beauty exists when you slow down to truly see it.\nThe river flows on behind you and you feel ready to flow with it.",
         "river"}
      },
      { // Story 9
        {"The Cosy Home","🏠",
         "You find yourself in the cosiest home\nyou have ever imagined.\n\nWarm light fills every corner.\nSoft music plays from somewhere you cannot quite place.\n\nThe smell of something delicious\ndrifts through from the kitchen.",
         "Follow the smell to the kitchen","🍲",
         "Curl up on the sofa by the window","🌧️"},
        {"The kitchen is bright and warm\nand someone is cooking just for you.\n\nThey turn around and it is someone\nwho has always made you feel completely safe.\n\nThey hand you a warm bowl\nand sit down quietly across from you.",
         "🫂",
         "Eat together and talk for a long time","💬",
         "The conversation flows easily and covers everything that matters.\nYou say things you have always meant to say and they understand.\nYou leave the table feeling whole and deeply connected.",
         "friend",
         "Sit together in warm, easy silence","🕯️",
         "The silence between you is warm and completely comfortable.\nYou realise this is what peace actually feels like.\nYou carry this feeling with you when you wake.",
         "light"},
        {"You sink into the sofa and pull a heavy blanket over yourself.\n\nRain begins to fall softly outside the window.\nThe whole world outside looks beautiful through the glass —\nwet and golden and very far away.",
         "🌧️",
         "Watch the rain and let your mind wander","💧",
         "Your mind drifts to every beautiful thing in your life.\nThe rain taps a gentle rhythm against the glass.\nYou feel grateful in a way that has no words.",
         "water",
         "Pick up the book on the side table","📖",
         "The book falls open to a story that feels written about you.\nEvery page holds a truth you have been quietly searching for.\nYou read until the rain stops and the sun comes back out.",
         "book"}
      },
      { // Story 10
        {"The Ancient Forest","🌲",
         "You are walking through a quiet ancient forest at golden hour.\n\nThe trees are enormous —\ntheir roots rise from the earth like reaching arms.\n\nA single beam of warm light\nfalls between the branches ahead of you.",
         "Walk toward the beam of light","✨",
         "Go deeper into the forest","🍄"},
        {"The light leads you to the largest tree you have ever seen.\n\nIts trunk is so wide it would take twenty people to embrace it.\nAt its base, a hollow opens\njust wide enough for you to step inside.",
         "🌳",
         "Step inside the hollow of the great tree","🌿",
         "Inside the hollow it is warm and perfectly quiet.\nThe wood seems to breathe slowly around you.\nYou feel held by something ancient and completely safe.",
         "tree",
         "Press both hands against the bark","💎",
         "The bark pulses gently beneath your hands like a slow heartbeat.\nImages flow through you — roots, seasons, storms, new growth.\nYou understand that everything difficult has made you stronger.",
         "diamond"},
        {"The forest grows darker and more beautiful the deeper you go.\n\nBioluminescent mushrooms light the path\nin soft blue and green.\n\nFrom somewhere ahead you hear it —\nsomeone playing an instrument in the dark.",
         "🍄",
         "Follow the music toward its source","🎵",
         "You find a woman playing a stringed instrument by a stream.\nShe nods as if she expected you and keeps playing.\nThe music fills the forest and rearranges something deep inside you.",
         "music",
         "Sit among the glowing mushrooms and listen","🌿",
         "The music reaches you perfectly through the trees.\nThe glowing lights pulse gently in time with the melody.\nYou sit for what feels like hours in total wonder and peace.",
         "garden"}
      }
    };

    private static final SymbolEncyclopedia ENC = 
    new SymbolEncyclopedia();

    // ── State ─────────────────────────────────────────────────────────────────
    private final Game        game;
    private final UserProfile prof;
    private final String[][]  story;

   
    private int chosenBranch = -1;   // 1 or 2
    private int chosenLeaf   = -1;   // 1(A) or 2(B)

    // ── Panels ────────────────────────────────────────────────────────────────
    private ScenePanel  scenePanel;
    private ChoicePanel choicePanel;

  

    public ExploreScreen(Game game, UserProfile prof) {
        this.game  = game;
        this.prof  = prof;
        this.story = STORIES[new Random().nextInt(STORIES.length)];

        setLayout(new BorderLayout());
setOpaque(false);

// ── Top bar ──────────────────────────────
JPanel topBar = new JPanel(new BorderLayout());
topBar.setOpaque(false);
topBar.setBorder(BorderFactory.createEmptyBorder(
    12, 16, 12, 16));

// Back button
ReturnButton backBtn = new ReturnButton("← Back");
backBtn.setPreferredSize(new Dimension(110, 32));
backBtn.addMouseListener(new MouseAdapter() {
    public void mouseReleased(MouseEvent e) {
       
        game.showMainMenu(prof);
    }
});

// Title
JLabel titleLbl = new JLabel(" Explore your dream");
        titleLbl.setFont(Theme.FONT_TITLE2);
        titleLbl.setForeground(Theme.PURPLE_DARK);


topBar.add(backBtn,  BorderLayout.WEST);
topBar.add(titleLbl, BorderLayout.CENTER);

add(topBar, BorderLayout.NORTH);

scenePanel  = new ScenePanel();
choicePanel = new ChoicePanel();

        JSplitPane split = new JSplitPane(JSplitPane.VERTICAL_SPLIT, scenePanel, choicePanel);
        split.setDividerSize(0);
        split.setEnabled(false);
        split.setOpaque(false);
        split.setBorder(null);
        split.setResizeWeight(0.30);
        add(split, BorderLayout.CENTER);

        

        // Begin the story
        showOpening();
    }

    // ══════════════════════════════════════════════════════════════════════════
    // STORY FLOW
    // ══════════════════════════════════════════════════════════════════════════

    private void showOpening() {
        
        String title   = story[0][0];
        String art     = story[0][1];
        String text    = story[0][2];
        String c1label = story[0][3];
        String c1emoji = story[0][4];
        String c2label = story[0][5];
        String c2emoji = story[0][6];

        scenePanel.setScene(title, art, text);
        choicePanel.setChoices(c1emoji, c1label, c2emoji, c2label, () -> {
            chosenBranch = 1; showMid();
        }, () -> {
            chosenBranch = 2; showMid();
        });
        choicePanel.hideChoices();
        scenePanel.typeText(text, () -> choicePanel.revealChoices());
    }

    private void showMid() {
        
        // branch data: index 1 = branch1, index 2 = branch2
        String[] branch = story[chosenBranch];
        // branch layout: midText, art, cALabel, cAEmoji, cAEnd, cASymbol, cBLabel, cBEmoji, cBEnd, cBSymbol
        String midText  = branch[0];
        String art      = branch[1];
        String cALabel  = branch[2];
        String cAEmoji  = branch[3];
        String cBLabel  = branch[6];
        String cBEmoji  = branch[7];

        scenePanel.setScene(story[0][0], art, "");
        choicePanel.hideChoices();
        scenePanel.typeText(midText, () -> {
            choicePanel.setChoices(cAEmoji, cALabel, cBEmoji, cBLabel, () -> {
                chosenLeaf = 1; showEnding();
            }, () -> {
                chosenLeaf = 2; showEnding();
            });
            choicePanel.revealChoices();
        });
    }

    private void showEnding() {
   
        String[] branch  = story[chosenBranch];
        String endText, symbol;
        if (chosenLeaf == 1) {
            endText = branch[4];
            symbol  = branch[5];
        } else {
            endText = branch[8];
            symbol  = branch[9];
        }

        scenePanel.setScene(story[0][0], "✨", "");
        choicePanel.hideChoices();
        scenePanel.typeText(endText, () -> {
            SwingUtilities.invokeLater(() -> {
                choicePanel.showSymbolReveal(symbol, () -> {
                    prof.getPlayer().addSymbol(symbol);
                    UserProfile.savePlayer();                 
                    game.showMainMenu(prof);
                });
            });
        });
    }

   
  

   

    // ══════════════════════════════════════════════════════════════════════════
    // SCENE PANEL  — dark atmospheric area with art + typewriter text
    // ══════════════════════════════════════════════════════════════════════════

    class ScenePanel extends JPanel {

       

        // Story text state
        private String  fullText     = "";
        private String  displayText  = "";
        private String  artEmoji     = "🌙";
        private String  sceneTitle   = "";
        private Thread  typeThread;
        private volatile boolean typing = false;
        private Runnable onTypeDone;

        // Typewriter cursor blink
        private boolean cursorVisible = true;
        private Timer   cursorTimer;

        ScenePanel() {
            setOpaque(false);
            setPreferredSize(new Dimension(900, 400));

            // Cursor blink timer on EDT
            cursorTimer = new Timer(500, e -> {
                cursorVisible = !cursorVisible;
                repaint();
            });
            cursorTimer.start();
        }

       

        void setScene(String title, String art, String text) {
            this.sceneTitle = title;
            this.artEmoji   = art;
            this.fullText   = text;
            this.displayText = "";
             
            repaint();
        }

        /** Spawn a typewriter Thread that writes text char by char */
        void typeText(String text, Runnable onDone) {
            // Stop previous type thread if running
            if (typeThread != null && typeThread.isAlive()) {
                typeThread.interrupt();
            }
            typing = true;
            cursorVisible = true;
            this.fullText    = text;
            this.displayText = "";
            this.onTypeDone  = onDone;

            typeThread = new Thread(() -> {
                for (int i = 0; i <= text.length(); i++) {
                    if (Thread.currentThread().isInterrupted()) return;
                    final String chunk = text.substring(0, i);
                    SwingUtilities.invokeLater(() -> {
                        displayText = chunk;
                        repaint();
                    });
                    // Pause longer at punctuation for dramatic effect
                    char c = i < text.length() ? text.charAt(i-1 < 0 ? 0 : i-1) : ' ';
                  int delay = 90;                  // normal characters — fast
if (c == '.' || c == '!')
    delay = 120;                 // end of sentence — long pause
else if (c == ',')
    delay = 150;                 // mid sentence — short pause
else if (c == '\n') 
    delay = 200;                 // new line — medium pause
                    try { Thread.sleep(delay); }
                    catch (InterruptedException e) { return; }
                }
                typing = false;
                SwingUtilities.invokeLater(() -> {
                    repaint();
                    if (onTypeDone != null) onTypeDone.run();
                });
            }, "TypewriterThread");
            typeThread.setDaemon(true);
            typeThread.start();
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,     RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
            int W = getWidth(), H = getHeight();

            // ── Deep dreamy gradient background ──────────────────────────────
            g2.setPaint(new GradientPaint(0,0, new Color(18,8,40),
                                          W,H, new Color(45,15,75)));
            g2.fillRect(0, 0, W, H);

            // Subtle radial glow in the center
            RadialGradientPaint glow = new RadialGradientPaint(
                W/2f, H/2f, Math.min(W,H)*0.55f,
                new float[]{0f, 1f},
                new Color[]{new Color(120,50,180,60), new Color(0,0,0,0)}
            );
            g2.setPaint(glow);
            g2.fillRect(0, 0, W, H);

           
            // ── Art emoji ─────────────────────────────────────────────────────
            g2.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 80));
            FontMetrics efm = g2.getFontMetrics();
            g2.setColor(new Color(255,255,255,200));
            g2.drawString(artEmoji, W/2f - efm.stringWidth(artEmoji)/2f, 100);

            // ── Scene title ───────────────────────────────────────────────────
            g2.setFont(new Font("Segoe Script", Font.BOLD, 25));
            FontMetrics tfm = g2.getFontMetrics();
            g2.setColor(new Color(210, 170, 255, 200));
            g2.drawString(sceneTitle, W/2f - tfm.stringWidth(sceneTitle)/2f, 135);

            // ── Typewriter text ───────────────────────────────────────────────
            int textX = 80, textY = 165, textW = W - 160;
            g2.setFont(new Font("Segoe UI", Font.BOLD, 15));
            g2.setColor(new Color(235, 215, 255, 230));
            drawWrappedText(g2, displayText + (typing && cursorVisible ? "▍" : ""), textX, textY, textW);

            // ── Soft vignette at the bottom ───────────────────────────────────
            GradientPaint vignette = new GradientPaint(0, H-60, new Color(0,0,0,0),
                                                        0, H,    new Color(25,10,50,200));
            g2.setPaint(vignette);
            g2.fillRect(0, H-60, W, 60);

            g2.dispose();
        }

        private void drawWrappedText(Graphics2D g2, String text, int x, int y, int maxW) {
            FontMetrics fm = g2.getFontMetrics();
            int lineH = fm.getHeight() + 4;
            String[] paragraphs = text.split("\n", -1);
            int curY = y;
            for (String para : paragraphs) {
                if (para.isEmpty()) { curY += lineH / 2; continue; }
                String[] words = para.split(" ", -1);
                StringBuilder line = new StringBuilder();
                for (String word : words) {
                    String test = line.length() == 0 ? word : line + " " + word;
                    if (fm.stringWidth(test) > maxW) {
                        if (curY < getHeight() - 20)
                            g2.drawString(line.toString(), x, curY);
                        curY += lineH;
                        line = new StringBuilder(word);
                    } else {
                        line = new StringBuilder(test);
                    }
                }
                if (line.length() > 0 && curY < getHeight() - 20)
                    g2.drawString(line.toString(), x, curY);
                curY += lineH;
            }
        }
    }

    // ══════════════════════════════════════════════════════════════════════════
    // CHOICE PANEL  — soft light area with atmospheric choice buttons
    // ══════════════════════════════════════════════════════════════════════════

    class ChoicePanel extends JPanel {

        private StoryChoiceButton btnA, btnB;
        private JPanel            buttonArea;
        private JPanel            symbolArea;

        // Fade-in animation state (driven by Timer on EDT)
        private float   fadeAlpha  = 0f;
        private Timer   fadeTimer;
        private boolean fading     = false;

        ChoicePanel() {
            setOpaque(false);
            setLayout(new BorderLayout());

            buttonArea = new JPanel(new GridLayout(1, 2, 20, 0));
            buttonArea.setOpaque(false);
            buttonArea.setBorder(BorderFactory.createEmptyBorder(18, 50, 18, 50));

            btnA = new StoryChoiceButton();
            btnB = new StoryChoiceButton();
            buttonArea.add(btnA);
            buttonArea.add(btnB);
            add(buttonArea, BorderLayout.CENTER);

            symbolArea = new JPanel(new GridBagLayout());
            symbolArea.setOpaque(false);
            symbolArea.setVisible(false);
            add(symbolArea, BorderLayout.SOUTH);
        }

        void setChoices(String emojA, String labelA, String emojB, String labelB,
                        Runnable onA, Runnable onB) {
            symbolArea.setVisible(false);
            buttonArea.setVisible(true);
            btnA.setup(emojA, labelA, onA);
            btnB.setup(emojB, labelB, onB);
            fadeAlpha = 0f;
            repaint();
        }

        void hideChoices() {
            buttonArea.setVisible(false);
            symbolArea.setVisible(false);
            if (fadeTimer != null) fadeTimer.stop();
            repaint();
        }

        /** Fade the choices in using a Timer on EDT */
        void revealChoices() {
            buttonArea.setVisible(true);
            fading   = true;
            fadeAlpha = 0f;
            if (fadeTimer != null) fadeTimer.stop();
            fadeTimer = new Timer(30, e -> {
                fadeAlpha = Math.min(1f, fadeAlpha + 0.06f);
                btnA.setAlpha(fadeAlpha);
                btnB.setAlpha(fadeAlpha);
                repaint();
                if (fadeAlpha >= 1f) {
                    fading = false;
                    ((Timer)e.getSource()).stop();
                }
            });
            fadeTimer.start();
        }

        /** Replace buttons with an atmospheric symbol reveal card */
        void showSymbolReveal(String symbol, Runnable onReturn) {
            buttonArea.setVisible(false);
            symbolArea.removeAll();
            symbolArea.setVisible(true);

           SymbolRevealCard card = new SymbolRevealCard(
    symbol, ENC.getMeaning(symbol), onReturn);
            symbolArea.add(card);
            symbolArea.revalidate();
            symbolArea.repaint();

            // Fade in the card using EDT Timer
            card.fadeIn();
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            // Soft upward gradient from deep purple to lavender
            g2.setPaint(new GradientPaint(0,0, new Color(35,12,60),
                                          0,getHeight(), new Color(60,20,100)));
            g2.fillRect(0,0,getWidth(),getHeight());

            // Subtle top separator glow
            g2.setPaint(new GradientPaint(0,0,new Color(180,100,255,120),
                                          getWidth(),0,new Color(100,160,255,60)));
            g2.fillRect(0,0,getWidth(),2);
            g2.dispose();
        }
    }

    // ══════════════════════════════════════════════════════════════════════════
    // STORY CHOICE BUTTON  — atmospheric prose button, nothing like a quiz
    // ══════════════════════════════════════════════════════════════════════════

    static class StoryChoiceButton extends JPanel {

        private String   emoji   = "";
        private String   label   = "";
        private Runnable action;
        private float    alpha   = 1f;
        private boolean  hovered = false;
        private boolean  pressed = false;
        private float    glowPulse = 0f;
        private Timer    pulseTimer;

        StoryChoiceButton() {
            setOpaque(false);
            setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            setPreferredSize(new Dimension(320, 90));

            addMouseListener(new MouseAdapter() {
                public void mouseEntered(MouseEvent e) {
                    hovered = true; startPulse(); repaint();
                }
                public void mouseExited(MouseEvent e) {
                    hovered = false; stopPulse(); repaint();
                }
                public void mousePressed(MouseEvent e) { pressed = true;  repaint(); }
                public void mouseReleased (MouseEvent e){
                    pressed = false;
                    repaint();
                    if (action != null) action.run();
                }
            });
        }

        void setup(String emoji, String label, Runnable action) {
            this.emoji  = emoji;
            this.label  = label;
            this.action = action;
            repaint();
        }

        void setAlpha(float a) { alpha = a; repaint(); }

        private void startPulse() {
            if (pulseTimer != null && pulseTimer.isRunning()) return;
            pulseTimer = new Timer(40, e -> {
                glowPulse = (glowPulse + 0.12f) % (2 * (float)Math.PI);
                repaint();
            });
            pulseTimer.start();
        }

        private void stopPulse() {
            if (pulseTimer != null) pulseTimer.stop();
            glowPulse = 0f;
            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,     RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

            int W = getWidth(), H = getHeight();
            g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, alpha));

            // Outer glow when hovered
            if (hovered) {
                float pulse = 0.35f + 0.15f * (float)Math.sin(glowPulse);
                g2.setColor(new Color(180, 100, 255, (int)(pulse * 120)));
                g2.fillRoundRect(-6, -6, W+12, H+12, 28, 28);
            }

            // Button background
            Color bg = pressed ? new Color(120, 50, 180, 180)
                     : hovered ? new Color(90,  35, 140, 200)
                               : new Color(55,  18,  95, 160);
            g2.setColor(bg);
            g2.fillRoundRect(0, 0, W, H, 20, 20);

            // Border
            float bAlpha = hovered ? 0.9f : 0.45f;
            g2.setColor(new Color(200, 140, 255, (int)(bAlpha * 255)));
            g2.setStroke(new BasicStroke(hovered ? 1.8f : 1.2f));
            g2.drawRoundRect(0, 0, W-1, H-1, 20, 20);

            // Emoji
            g2.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 28));
            FontMetrics efm = g2.getFontMetrics();
            int ew = efm.stringWidth(emoji);
            g2.setColor(new Color(255,255,255,230));
            g2.drawString(emoji, W/2 - ew/2, 34);

            // Label text — italic, prose-style
            g2.setFont(new Font("Georgia", Font.ITALIC, 13));
            FontMetrics lfm = g2.getFontMetrics();
            g2.setColor(hovered ? new Color(240,210,255,255)
                                : new Color(210,175,245,210));
            // Wrap text to fit
            drawCentered(g2, label, W, 55, H-10);

            g2.dispose();
        }

        private void drawCentered(Graphics2D g2, String text, int W, int topY, int botY) {
            FontMetrics fm = g2.getFontMetrics();
            int lineH = fm.getHeight();
            // Simple word-wrap
            java.util.List<String> lines = new java.util.ArrayList<>();
            String[] words = text.split(" ");
            StringBuilder cur = new StringBuilder();
            int maxW = W - 20;
            for (String w : words) {
                String test = cur.length()==0 ? w : cur+" "+w;
                if (fm.stringWidth(test) > maxW) {
                    lines.add(cur.toString()); cur = new StringBuilder(w);
                } else cur = new StringBuilder(test);
            }
            if (cur.length()>0) lines.add(cur.toString());
            int totalH = lines.size() * lineH;
            int startY = topY + (botY - topY - totalH) / 2 + fm.getAscent();
            for (String line : lines) {
                g2.drawString(line, W/2 - fm.stringWidth(line)/2, startY);
                startY += lineH;
            }
        }
    }

    // ══════════════════════════════════════════════════════════════════════════
    // SYMBOL REVEAL CARD — shown after the final choice
    // ══════════════════════════════════════════════════════════════════════════

    static class SymbolRevealCard extends JPanel {

        private final String   symbol;
        private final String   meaning;
        private final Runnable onReturn;
        private float  cardAlpha = 0f;
        private Timer  fadeTimer;

        SymbolRevealCard(String symbol, String meaning, Runnable onReturn) {
            this.symbol   = symbol;
            this.meaning  = meaning;
            this.onReturn = onReturn;
            setOpaque(false);
            setPreferredSize(new Dimension(700, 230));
            setLayout(new GridBagLayout());
        }

        void fadeIn() {
            if (fadeTimer != null) fadeTimer.stop();
            cardAlpha = 0f;
            fadeTimer = new Timer(30, e -> {
                cardAlpha = Math.min(1f, cardAlpha + 0.05f);
                repaint();
                if (cardAlpha >= 1f) {
                    ((Timer)e.getSource()).stop();
                    buildContent();
                }
            });
            fadeTimer.start();
        }

        private void buildContent() {
            removeAll();
            GridBagConstraints g = new GridBagConstraints();
            g.gridx=0; g.gridy=0; g.insets=new Insets(0,0,2,0);

            JLabel collected = new JLabel("  Dream symbol collected  ", SwingConstants.CENTER);
            collected.setFont(new Font("Segoe UI", Font.PLAIN, 12));
            collected.setForeground(new Color(200,160,255,200));
            add(collected, g);

            String cap = symbol.substring(0,1).toUpperCase()+symbol.substring(1);
            JLabel symLbl = new JLabel(cap, SwingConstants.CENTER);
            symLbl.setFont(new Font("Segoe Script", Font.BOLD, 26));
            symLbl.setForeground(new Color(230,200,255));
            g.gridy=1; add(symLbl, g);

            JLabel meanLbl = new JLabel(meaning, SwingConstants.CENTER);
            meanLbl.setFont(new Font("Georgia", Font.ITALIC, 13));
            meanLbl.setForeground(new Color(190,160,230,210));
            g.gridy=2; g.insets=new Insets(2,0,4,0);
            add(meanLbl, g);

            // Return button
            ReturnButton ret = new ReturnButton("Return to the waking world");
            ret.addMouseListener(new MouseAdapter(){
                public void mouseClicked(MouseEvent e){ 
                    onReturn.run(); }
            });
            g.gridy=3; g.insets=new Insets(0,0,0,0);
            add(ret, g);

            revalidate();
            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D)g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, cardAlpha));
            int W=getWidth(), H=getHeight();
            g2.setColor(new Color(80,30,130,160));
            g2.fillRoundRect(10,4,W-20,H-8,22,22);
            g2.setColor(new Color(180,120,255,120));
            g2.setStroke(new BasicStroke(1.4f));
            g2.drawRoundRect(10,4,W-21,H-9,22,22);
            g2.dispose();
            super.paintComponent(g);
        }
    }

    // ══════════════════════════════════════════════════════════════════════════
    // RETURN BUTTON
    // ══════════════════════════════════════════════════════════════════════════

    static class ReturnButton extends JPanel {
        private boolean hovered=false;
        private final String text;
        ReturnButton(String t){
            text=t; setOpaque(false);
            setPreferredSize(new Dimension(260,38));
            setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){hovered=true;repaint();}
                public void mouseExited (MouseEvent e){hovered=false;repaint();}
            });
        }
        @Override
        protected void paintComponent(Graphics g){
            Graphics2D g2=(Graphics2D)g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,RenderingHints.VALUE_ANTIALIAS_ON);
            int W=getWidth(),H=getHeight();
            g2.setColor(hovered?new Color(149,53,200,220):new Color(100,30,160,180));
            g2.fillRoundRect(0,0,W,H,H,H);
            g2.setColor(new Color(200,150,255,160));
            g2.setStroke(new BasicStroke(1.3f));
            g2.drawRoundRect(0,0,W-1,H-1,H,H);
            g2.setFont(new Font("Segoe UI",Font.BOLD,13));
            g2.setColor(new Color(235,210,255));
            FontMetrics fm=g2.getFontMetrics();
            g2.drawString(text,(W-fm.stringWidth(text))/2,(H+fm.getAscent()-fm.getDescent())/2);
            g2.dispose();
        }
    }

   
}