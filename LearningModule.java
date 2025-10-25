//created by Hannah
//tested by Wong Shan Yan, Jason, Danial

// ========================================
// LEARNING MODULE WITH MULTIMEDIA SUPPORT
// ========================================
// This Java Swing application creates an interactive learning module
// about social awareness with audio/video support and modern UI design

// Required imports for GUI, audio, and file handling
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.sound.sampled.*;
import java.io.File;
import java.io.IOException;

// ========================================
// POLYMORPHIC DESIGN PATTERN INTERFACES
// ========================================

/**
 * MediaPlayer Interface
 * Defines common behavior for all media players (audio/video)
 * This allows different media types to be handled uniformly
 */
interface MediaPlayer {
    void play();              // Start playing media
    void stop();              // Stop and reset media
    void pause();             // Pause media playback
    boolean isPlaying();      // Check if media is currently playing
    String getStatusText();   // Get current status description
}

/**
 * ContentPage Abstract Class
 * Base class for all learning content pages
 * Uses template method pattern - defines structure, subclasses implement details
 */
abstract class ContentPage {
    // Common properties for all content pages
    protected String title;        // Page title
    protected String description;  // Page content text
    protected String imagePath;    // Path to associated image
    
    // Constructor to initialize common properties
    public ContentPage(String title, String description, String imagePath) {
        this.title = title;
        this.description = description;
        this.imagePath = imagePath;
    }
    
    // Abstract methods - must be implemented by subclasses
    public abstract JPanel createPagePanel();  // Create the visual representation
    public abstract String getPageType();      // Return page type description
    
    // Getter methods for accessing properties
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getImagePath() { return imagePath; }
}

// ========================================
// CONCRETE CONTENT PAGE IMPLEMENTATION
// ========================================

/**
 * StandardLearningPage Class
 * Concrete implementation of ContentPage for standard learning content
 * Creates visually appealing pages with images, text, and gradient backgrounds
 */
class StandardLearningPage extends ContentPage {
    // UI Color scheme - consistent across all pages
    private static final Color PRIMARY_COLOR = new Color(74, 144, 226);     // Main blue
    private static final Color CARD_BACKGROUND = new Color(255, 255, 255);  // White cards
    private static final Color DARK_COLOR = new Color(52, 73, 94);          // Dark text
    private static final Color LIGHT_GRAY = new Color(236, 240, 241);       // Light background
    private static final Color GRADIENT_START = new Color(116, 185, 255);   // Gradient top
    private static final Color GRADIENT_END = new Color(52, 152, 219);      // Gradient bottom
    
    // Constructor - calls parent constructor
    public StandardLearningPage(String title, String description, String imagePath) {
        super(title, description, imagePath);
    }
    
    /**
     * Creates the visual panel for this page
     * Uses custom painting for gradients and rounded corners
     */
    @Override
    public JPanel createPagePanel() {
        // Main panel with gradient background
        JPanel panel = new JPanel(new BorderLayout(15, 15)) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                // Enable anti-aliasing for smooth graphics
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                // Create and paint gradient background
                GradientPaint gradient = new GradientPaint(0, 0, GRADIENT_START, 0, getHeight(), GRADIENT_END);
                g2.setPaint(gradient);
                g2.fillRect(0, 0, getWidth(), getHeight());
                
                g2.dispose(); // Clean up graphics context
            }
        };

        // Create content card with shadow effect
        JPanel contentCard = new JPanel(new BorderLayout(10, 10)) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                // Draw shadow effect (offset by 5 pixels)
                g2.setColor(new Color(0, 0, 0, 20)); // Semi-transparent black
                g2.fillRoundRect(5, 5, getWidth()-5, getHeight()-5, 20, 20);
                
                // Draw main card background
                g2.setColor(CARD_BACKGROUND);
                g2.fillRoundRect(0, 0, getWidth()-5, getHeight()-5, 20, 20);
                
                g2.dispose();
            }
        };
        contentCard.setBorder(BorderFactory.createEmptyBorder(25, 25, 25, 25));

        // Create and style the title label
        JLabel titleLabel = new JLabel(title, SwingConstants.CENTER) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                // Anti-aliasing for smooth text rendering
                g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
                super.paintComponent(g);
                g2.dispose();
            }
        };
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 26));
        titleLabel.setForeground(PRIMARY_COLOR);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));

        // Center panel to hold image and text
        JPanel centerPanel = new JPanel(new BorderLayout(15, 15));
        centerPanel.setBackground(CARD_BACKGROUND);

        // Create image display panel with rounded border
        JPanel imagePanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                // Light gray background for image area
                g2.setColor(LIGHT_GRAY);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 15, 15);
                
                // Blue border around image
                g2.setColor(PRIMARY_COLOR);
                g2.setStroke(new BasicStroke(2f));
                g2.drawRoundRect(1, 1, getWidth()-2, getHeight()-2, 15, 15);
                
                g2.dispose();
            }
        };
        imagePanel.setLayout(new BorderLayout());
        imagePanel.setPreferredSize(new Dimension(280, 180));

        // Load and display the image
        JLabel imageLabel = new JLabel();
        ImageIcon icon = new ImageIcon(imagePath);
        
        // Check if image loaded successfully
        if (icon.getIconWidth() > 0 && icon.getIconHeight() > 0) {
            // Scale image to fit nicely in the panel
            Image scaledImage = icon.getImage().getScaledInstance(250, 150, Image.SCALE_SMOOTH);
            icon = new ImageIcon(scaledImage);
        } else {
            // Show fallback content if image not found
            imageLabel.setText("<html><div style='text-align: center;'>" +
                             "<div style='font-size: 48px; color: #4A90E2;'>🎓</div>" +
                             "<div style='font-size: 14px; color: #666;'>Learning Content</div>" +
                             "</div></html>");
            imageLabel.setHorizontalAlignment(SwingConstants.CENTER);
        }
        imageLabel.setIcon(icon);
        imageLabel.setHorizontalAlignment(SwingConstants.CENTER);
        imagePanel.add(imageLabel, BorderLayout.CENTER);

        centerPanel.add(imagePanel, BorderLayout.NORTH);

        // Create scrollable text area for description
        JTextArea descriptionArea = new JTextArea(description);
        descriptionArea.setLineWrap(true);        // Wrap long lines
        descriptionArea.setWrapStyleWord(true);   // Wrap at word boundaries
        descriptionArea.setEditable(false);       // Read-only
        descriptionArea.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        descriptionArea.setBackground(CARD_BACKGROUND);
        descriptionArea.setForeground(DARK_COLOR);
        descriptionArea.setBorder(BorderFactory.createEmptyBorder(15, 0, 0, 0));
        
        // Add scroll pane for long text
        JScrollPane scrollPane = new JScrollPane(descriptionArea);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scrollPane.setBorder(null);
        scrollPane.setBackground(CARD_BACKGROUND);
        centerPanel.add(scrollPane, BorderLayout.CENTER);

        // Assemble the complete page
        contentCard.add(titleLabel, BorderLayout.NORTH);
        contentCard.add(centerPanel, BorderLayout.CENTER);
        panel.add(contentCard, BorderLayout.CENTER);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        return panel;
    }
    
    @Override
    public String getPageType() {
        return "Standard Learning Page";
    }
}

// ========================================
// MEDIA PLAYER IMPLEMENTATIONS
// ========================================

/**
 * AudioMediaPlayer Class
 * Handles audio file playback using Java's built-in audio system
 * Supports common audio formats (WAV, AIFF, AU)
 */
class AudioMediaPlayer implements MediaPlayer {
    private Clip audioClip;        // Java audio clip object
    private String audioFile;      // Path to audio file
    private boolean isPlaying = false;  // Current playback state
    
    public AudioMediaPlayer(String audioFile) {
        this.audioFile = audioFile;
    }
    
    @Override
    public void play() {
        stop(); // Stop any currently playing audio first
        
        try {
            File file = new File(audioFile);
            
            // Check if audio file exists
            if (!file.exists()) {
                JOptionPane.showMessageDialog(null,
                    "Audio file not found: " + audioFile + "\nPlease ensure audio files are in the 'audio' folder.",
                    "Audio Not Available",
                    JOptionPane.INFORMATION_MESSAGE);
                return;
            }
            
            // Load and play audio file
            AudioInputStream audioStream = AudioSystem.getAudioInputStream(file);
            audioClip = AudioSystem.getClip();
            audioClip.open(audioStream);
            audioClip.start();
            isPlaying = true;
            
            // Listen for when audio finishes playing
            audioClip.addLineListener(event -> {
                if (event.getType() == LineEvent.Type.STOP) {
                    SwingUtilities.invokeLater(() -> {
                        isPlaying = false;
                    });
                }
            });
            
        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
            // Show error message if audio cannot be played
            JOptionPane.showMessageDialog(null,
                "Error playing audio: " + e.getMessage() +
                "\nSupported formats: WAV, AIFF, AU",
                "Audio Error",
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    @Override
    public void pause() {
        if (audioClip != null && audioClip.isRunning()) {
            audioClip.stop();
            isPlaying = false;
        }
    }
    
    @Override
    public void stop() {
        if (audioClip != null) {
            audioClip.stop();
            audioClip.close();  // Release system resources
            audioClip = null;
        }
        isPlaying = false;
    }
    
    @Override
    public boolean isPlaying() {
        return isPlaying && audioClip != null && audioClip.isRunning();
    }
    
    @Override
    public String getStatusText() {
        return isPlaying() ? "Playing Audio..." : "Audio Ready";
    }
}

/**
 * VideoMediaPlayer Class
 * Handles video file playback by launching the system's default video player
 * Uses Desktop API to open video files with external applications
 */
class VideoMediaPlayer implements MediaPlayer {
    private String videoFile;           // Path to video file
    private boolean isPlaying = false;  // Current playback state
    private JFrame videoPlayerFrame;    // Reference to video player window
    
    public VideoMediaPlayer(String videoFile) {
        this.videoFile = videoFile;
    }
    
    @Override
    public void play() {
        File file = new File(videoFile);
        
        // Check if video file exists
        if (!file.exists()) {
            JOptionPane.showMessageDialog(null,
                "Video file not found: " + videoFile + "\nPlease ensure video files are in the 'videos' folder.",
                "Video Not Available",
                JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        
        try {
            // Use system's default video player
            if (Desktop.isDesktopSupported()) {
                Desktop desktop = Desktop.getDesktop();
                desktop.open(file);
                isPlaying = true;
            } else {
                // Fallback message if Desktop API not supported
                JOptionPane.showMessageDialog(null,
                    "Cannot open video player on this system.\nPlease open the video file manually: " + videoFile,
                    "Video Player Not Available",
                    JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null,
                "Error opening video: " + e.getMessage() +
                "\nPlease ensure you have a video player installed that supports MP4 files.",
                "Video Error",
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    @Override
    public void pause() {
        // Note: Pause is handled by the external video player
        isPlaying = false;
    }
    
    @Override
    public void stop() {
        isPlaying = false;
        if (videoPlayerFrame != null) {
            videoPlayerFrame.setVisible(false);
        }
    }
    
    @Override
    public boolean isPlaying() {
        return isPlaying;
    }
    
    @Override
    public String getStatusText() {
        return isPlaying() ? "Playing Video..." : "Video Ready";
    }
}

// ========================================
// MAIN LEARNING MODULE CLASS
// ========================================

/**
 * LearningModule Class
 * Main class that creates the interactive learning interface
 * Manages navigation, media playback, and content display
 */
public class LearningModule extends JPanel {
    // ========================================
    // COMPONENT DECLARATIONS
    // ========================================
    
    // Layout and navigation components
    private CardLayout cardLayout;          // Manages switching between pages
    private JPanel contentPanel;            // Container for all content pages
    private int currentPage;                // Index of currently displayed page
    
    // Navigation buttons
    private JButton nextButton;             // Go to next page
    private JButton backButton;             // Go to previous page
    private JButton backToMenuButton;       // Return to main menu
    
    // Audio control buttons
    private JButton playAudioButton;        // Play audio for current page
    private JButton pauseAudioButton;       // Pause audio playback
    private JButton stopAudioButton;        // Stop audio playback
    
    // Video control buttons
    private JButton playVideoButton;        // Play video for current page
    private JButton stopVideoButton;        // Stop video playback
    
    // Media player references
    private MediaPlayer currentAudioPlayer; // Currently active audio player
    private MediaPlayer currentVideoPlayer; // Currently active video player
    private MediaPlayer[] audioPlayers;     // Array of audio players (one per page)
    private MediaPlayer[] videoPlayers;     // Array of video players (one per page)
    
    // Content management
    private ContentPage[] contentPages;     // Array of content page objects
    
    // ========================================
    // UI COLOR SCHEME
    // ========================================
    
    // Consistent color palette for the entire application
    private static final Color PRIMARY_COLOR = new Color(74, 144, 226);    // Main blue
    private static final Color SECONDARY_COLOR = new Color(155, 89, 182);  // Purple accent
    private static final Color SUCCESS_COLOR = new Color(46, 204, 113);    // Green for success/play
    private static final Color WARNING_COLOR = new Color(241, 196, 15);    // Yellow for warnings/pause
    private static final Color DANGER_COLOR = new Color(231, 76, 60);      // Red for danger/stop
    private static final Color DARK_COLOR = new Color(52, 73, 94);         // Dark text
    private static final Color LIGHT_GRAY = new Color(236, 240, 241);      // Light backgrounds
    private static final Color CARD_BACKGROUND = new Color(255, 255, 255); // White cards
    
    // ========================================
    // MEDIA FILE PATHS
    // ========================================
    
    // Audio files for each page (must be in 'audio' folder)
    private String[] audioFiles = {
        "audio/introduction.wav",
        "audio/empathy.wav",
        "audio/social_issues.wav",
        "audio/volunteering.wav",
        "audio/active_listening.wav",
        "audio/inclusivity.wav",
        "audio/respecting_diversity.wav",
        "audio/building_connections.wav",
        "audio/social_responsibility.wav",
        "audio/conclusion.wav"
    };
    
    // Video files for each page (must be in 'videos' folder)
    private String[] videoFiles = {
        "videos/introduction.mp4",
        "videos/empathy.mp4",
        "videos/social_issues.mp4",
        "videos/volunteering.mp4",
        "videos/active_listening.mp4",
        "videos/inclusivity.mp4",
        "videos/respecting_diversity.mp4",
        "videos/building_connections.mp4",
        "videos/social_responsibility.mp4",
        "videos/conclusion.mp4"
    };

    // ========================================
    // CONSTRUCTOR
    // ========================================
    
    /**
     * Constructor - initializes the complete learning module interface
     */
    public LearningModule() {
        // Set up main panel layout
        setLayout(new BorderLayout());
        setBackground(LIGHT_GRAY);

        // Initialize card layout for page switching
        cardLayout = new CardLayout();
        contentPanel = new JPanel(cardLayout);
        contentPanel.setBackground(LIGHT_GRAY);

        // Initialize all components using polymorphic design
        initializeMediaPlayers();    // Create audio and video players
        initializeContentPages();    // Create content page objects
        createPagesFromContentObjects(); // Generate UI panels from content objects

        // ========================================
        // BUTTON CREATION
        // ========================================
        
        // Navigation buttons with custom styling
        nextButton = createStyledButton("Next →", PRIMARY_COLOR, Color.WHITE);
        backButton = createStyledButton("← Back", SECONDARY_COLOR, Color.WHITE);
        backToMenuButton = createStyledButton("🏠 Main Menu", DARK_COLOR, Color.WHITE);
        
        // Audio control buttons
        playAudioButton = createMediaButton("🔊 Play Audio", SUCCESS_COLOR);
        pauseAudioButton = createMediaButton("⏸️ Pause", WARNING_COLOR);
        stopAudioButton = createMediaButton("⏹️ Stop", DANGER_COLOR);
        
        // Video control buttons
        playVideoButton = createMediaButton("🎬 Play Video", new Color(155, 89, 182));
        stopVideoButton = createMediaButton("⏹️ Stop Video", new Color(192, 57, 43));

        // ========================================
        // EVENT LISTENERS
        // ========================================
        
        // Next button - advance to next page
        nextButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                stopAllMedia(); // Stop any playing media before switching
                if (currentPage < 9) {
                    currentPage++;
                    cardLayout.show(contentPanel, "Page" + currentPage);
                }
                updateButtonVisibility(); // Update button states
            }
        });

        // Back button - go to previous page
        backButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                stopAllMedia(); // Stop any playing media before switching
                if (currentPage > 0) {
                    currentPage--;
                    cardLayout.show(contentPanel, "Page" + currentPage);
                }
                updateButtonVisibility(); // Update button states
            }
        });

        // Main menu button - return to application main menu
        backToMenuButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                stopAllMedia(); // Clean up before leaving
                MainApp.launchMainMenu("fromLearningModule");
            }
        });
        
        // Media control button listeners (using lambda expressions for conciseness)
        playAudioButton.addActionListener(_ -> playCurrentMedia("audio"));
        pauseAudioButton.addActionListener(_ -> pauseCurrentMedia("audio"));
        stopAudioButton.addActionListener(_ -> stopCurrentMedia("audio"));
        
        playVideoButton.addActionListener(_ -> playCurrentMedia("video"));
        stopVideoButton.addActionListener(_ -> stopCurrentMedia("video"));

        // ========================================
        // FINAL ASSEMBLY
        // ========================================
        
        // Create and add navigation panel
        JPanel navigationPanel = createNavigationPanel();
        
        // Add components to main panel
        add(contentPanel, BorderLayout.CENTER);    // Content in center
        add(navigationPanel, BorderLayout.SOUTH);  // Controls at bottom

        // Initialize to first page
        currentPage = 0;
        updateButtonVisibility();
    }
    
    // ========================================
    // INITIALIZATION METHODS
    // ========================================
    
    /**
     * Initialize media players for all pages
     * Creates one audio and one video player for each page
     */
    private void initializeMediaPlayers() {
        // Create arrays to hold media players
        audioPlayers = new MediaPlayer[audioFiles.length];
        videoPlayers = new MediaPlayer[videoFiles.length];
        
        // Create audio players for each page
        for (int i = 0; i < audioFiles.length; i++) {
            audioPlayers[i] = new AudioMediaPlayer(audioFiles[i]);
        }
        
        // Create video players for each page
        for (int i = 0; i < videoFiles.length; i++) {
            videoPlayers[i] = new VideoMediaPlayer(videoFiles[i]);
        }
    }
    
    /**
     * Initialize content pages with learning material
     * Each page contains title, description, and image path
     */
    private void initializeContentPages() {
        contentPages = new ContentPage[10]; // 10 pages total
        
        // Page 0: Introduction to Social Awareness
        contentPages[0] = new StandardLearningPage("Social Awareness",
            "Social awareness is the ability to understand and respond to the needs of others around us. " +
            "It involves developing empathy, showing compassion, and gaining a deeper understanding of various social issues that affect our communities. " +
            "When we are socially aware, we become more conscious of how our actions impact others and how we can contribute positively to society. " +
            "This foundational skill helps us build stronger relationships, create inclusive environments, and work together to address challenges in our world.",
            "images/introduction.jpg");

        // Page 1: Understanding Empathy
        contentPages[1] = new StandardLearningPage("Empathy",
            "Empathy is the remarkable ability to understand and share the feelings of another person. " +
            "It goes beyond simply knowing that someone is sad or happy - it means truly feeling with them and seeing the world from their perspective. " +
            "Empathy is a crucial component of social awareness because it allows us to connect with others on a deeper level. " +
            "When we practice empathy, we listen carefully, observe body language, and try to understand what others are experiencing. " +
            "This skill helps us respond appropriately to different situations and build meaningful relationships with people from all walks of life.",
            "images/empathy.jpg");

        // Page 2: Recognizing Social Issues
        contentPages[2] = new StandardLearningPage("Social Issues",
            "Understanding social issues is essential for creating positive change in our society. " +
            "Social issues are problems that affect many people in our community, such as poverty, inequality, discrimination, and environmental concerns. " +
            "By learning about these challenges, we can better understand why some people face difficulties and how we can help. " +
            "It's important to recognize that different communities may face different issues, and what affects one group might not affect another in the same way. " +
            "When we understand social issues, we become better equipped to take action, support those in need, and work toward solutions that benefit everyone.",
            "images/social_issues.jpg");

        // Page 3: The Power of Volunteering
        contentPages[3] = new StandardLearningPage("Volunteering",
            "Volunteering is a powerful way to make a positive difference in your community while developing social awareness. " +
            "When you volunteer, you give your time and energy to help others without expecting anything in return. " +
            "This experience helps you connect directly with people who may have different life experiences than your own. " +
            "Through volunteering, you can see firsthand how social issues affect real people and understand the challenges they face. " +
            "It also fosters a sense of responsibility and empathy, as you work alongside others to address community needs. " +
            "Whether it's helping at a food bank, reading to children, or cleaning up a park, volunteering opens your eyes to both problems and solutions in your community.",
            "images/volunteering.jpg");

        // Page 4: Active Listening Skills
        contentPages[4] = new StandardLearningPage("Active Listening",
            "Active listening is a fundamental skill that shows respect and builds understanding between people. " +
            "It involves fully concentrating on what someone is saying, understanding their message, responding thoughtfully, and remembering the important points. " +
            "Active listening goes far beyond just hearing words - it means paying attention to tone of voice, body language, and emotions. " +
            "When you practice active listening, you avoid interrupting, ask clarifying questions, and show that you value what the other person is sharing. " +
            "This skill is essential for social awareness because it helps you truly understand others' perspectives, feelings, and needs. " +
            "Good listeners make others feel heard and respected, which strengthens relationships and builds trust in communities.",
            "images/active_listening.jpg");

        // Page 5: Promoting Inclusivity
        contentPages[5] = new StandardLearningPage("Inclusivity",
            "Inclusivity means creating environments where everyone has a voice, feels welcome, and is treated with respect and dignity. " +
            "It involves actively working to include people who might otherwise be left out or marginalized. " +
            "Promoting inclusivity requires us to recognize and value the differences among people, including their backgrounds, abilities, beliefs, and experiences. " +
            "When we practice inclusivity, we make sure everyone has equal opportunities to participate, contribute, and succeed. " +
            "This might mean adapting activities so everyone can join in, speaking up when someone is being excluded, or learning about different cultures and perspectives. " +
            "Inclusive communities are stronger because they benefit from the diverse talents, ideas, and experiences that all members bring.",
            "images/inclusivity.jpg");

        // Page 6: Respecting Diversity
        contentPages[6] = new StandardLearningPage("Diversity",
            "Respecting diversity involves recognizing and valuing the many differences that exist among people in our communities. " +
            "These differences include race, ethnicity, religion, gender, age, abilities, socioeconomic status, and many other characteristics that make each person unique. " +
            "Diversity enriches our communities by bringing together different perspectives, traditions, skills, and ways of thinking. " +
            "When we respect diversity, we learn from others who have different life experiences and viewpoints than our own. " +
            "This respect means treating everyone fairly, avoiding stereotypes and prejudices, and appreciating what each person contributes. " +
            "Celebrating diversity helps create a world where everyone feels valued and can thrive while being their authentic selves.",
            "images/respecting_diversity.jpg");

        // Page 7: Building Connections
        contentPages[7] = new StandardLearningPage("Connections",
            "Building connections with others is essential for fostering a sense of community and belonging in our world. " +
            "Strong connections are built on mutual respect, understanding, and genuine care for one another's wellbeing. " +
            "Creating these bonds requires openness to meeting new people, willingness to share experiences, and commitment to maintaining relationships over time. " +
            "When we build connections across different groups and communities, we break down barriers and reduce misunderstandings. " +
            "These relationships help us learn about different perspectives, find common ground, and work together on shared goals. " +
            "Strong community connections make everyone feel supported and create networks of people who can help each other through both challenges and celebrations.",
            "images/building_connections.jpg");

        // Page 8: Social Responsibility
        contentPages[8] = new StandardLearningPage("Responsibility",
            "Social responsibility is the understanding that individuals and organizations have a duty to act for the benefit of society as a whole. " +
            "It means recognizing that our choices and actions affect not just ourselves, but also our communities and the world around us. " +
            "Being socially responsible involves making decisions that consider the wellbeing of others and the environment. " +
            "This might include volunteering in your community, choosing to buy from ethical companies, reducing waste, or speaking up against injustice. " +
            "Social responsibility also means being informed about issues that affect society and taking action when possible to address them. " +
            "When we all embrace social responsibility, we create a culture where everyone works together to solve problems and build a better future for all.",
            "images/social_responsibility.jpg");

        // Page 9: Conclusion and Moving Forward
        contentPages[9] = new StandardLearningPage("Conclusion",
            "Social awareness is not a destination but a lifelong journey of learning, growing, and connecting with others. " +
            "Throughout this module, you've explored key concepts like empathy, inclusivity, diversity, and social responsibility. " +
            "These skills and attitudes will serve you well as you navigate relationships, face challenges, and work to make positive changes in your community. " +
            "Remember that developing social awareness takes practice and patience - both with yourself and others. " +
            "Every day presents new opportunities to listen actively, show empathy, promote inclusivity, and act responsibly. " +
            "By understanding and responding to the needs of others with compassion and respect, you have the power to create a more connected, understanding, and caring world for everyone.",
            "images/conclusion.jpg");
    }
    
    /**
 * Multimedia Presentation Application - Enhanced with Clear Comments
 * This code handles media playback controls and UI components for a slideshow application
 */

/**
 * Creates pages from content objects and adds them to the main content panel
 * This method replaces the original createPages() method with a more object-oriented approach
 * Each page is created from a content object and added to a CardLayout panel
 */
private void createPagesFromContentObjects() {
    // Loop through all available content pages
    for (int i = 0; i < contentPages.length; i++) {
        // Create a panel for each page using the content object's method
        // Add it to the CardLayout with a unique identifier
        contentPanel.add(contentPages[i].createPagePanel(), "Page" + i);
    }
}

// ========================================================================================
// POLYMORPHIC MEDIA CONTROL METHODS
// ========================================================================================

/**
 * Plays media based on the specified type (audio or video)
 * Uses polymorphism to handle different media types with a single method
 * 
 * @param mediaType String indicating "audio" or "video"
 */
private void playCurrentMedia(String mediaType) {
    if (mediaType.equals("audio")) {
        // Set the current audio player to the one for the current page
        currentAudioPlayer = audioPlayers[currentPage];
        // Start playing the audio
        currentAudioPlayer.play();
        // Update button states to reflect the playing status
        updateAudioButtons();
    } else if (mediaType.equals("video")) {
        // Set the current video player to the one for the current page
        currentVideoPlayer = videoPlayers[currentPage];
        // Start playing the video
        currentVideoPlayer.play();
        // Update button states to reflect the playing status
        updateVideoButtons();
    }
}

/**
 * Pauses media playback based on the specified type
 * Only pauses if there's an active player of the specified type
 * 
 * @param mediaType String indicating "audio" or "video"
 */
private void pauseCurrentMedia(String mediaType) {
    if (mediaType.equals("audio") && currentAudioPlayer != null) {
        // Pause the currently playing audio
        currentAudioPlayer.pause();
        // Update button states to reflect the paused status
        updateAudioButtons();
    } else if (mediaType.equals("video") && currentVideoPlayer != null) {
        // Pause the currently playing video
        currentVideoPlayer.pause();
        // Update button states to reflect the paused status
        updateVideoButtons();
    }
}

/**
 * Stops media playback completely and resets the player reference
 * This is different from pause as it completely stops and clears the player
 * 
 * @param mediaType String indicating "audio" or "video"
 */
private void stopCurrentMedia(String mediaType) {
    if (mediaType.equals("audio") && currentAudioPlayer != null) {
        // Stop the audio playback completely
        currentAudioPlayer.stop();
        // Clear the reference to indicate no active player
        currentAudioPlayer = null;
        // Update button states to reflect the stopped status
        updateAudioButtons();
    } else if (mediaType.equals("video") && currentVideoPlayer != null) {
        // Stop the video playback completely
        currentVideoPlayer.stop();
        // Clear the reference to indicate no active player
        currentVideoPlayer = null;
        // Update button states to reflect the stopped status
        updateVideoButtons();
    }
}

/**
 * Convenience method to stop all media playback at once
 * Useful when switching pages or closing the application
 */
private void stopAllMedia() {
    // Stop any currently playing audio
    stopCurrentMedia("audio");
    // Stop any currently playing video
    stopCurrentMedia("video");
}

// ========================================================================================
// BUTTON STATE MANAGEMENT
// ========================================================================================

/**
 * Updates the audio control buttons based on the current playback state
 * Changes button text, enabled/disabled state, and visual feedback
 * REPLACED: Enhanced version of the original audio button update method
 */
private void updateAudioButtons() {
    // Check if audio is currently playing
    if (currentAudioPlayer != null && currentAudioPlayer.isPlaying()) {
        // Update play button to show playing state
        playAudioButton.setText("🔊 Playing...");
        playAudioButton.setEnabled(false);  // Disable since already playing
        
        // Enable pause and stop buttons since audio is playing
        pauseAudioButton.setEnabled(true);
        stopAudioButton.setEnabled(true);
    } else {
        // Audio is not playing - restore default state
        playAudioButton.setText("🔊 Play Audio");
        playAudioButton.setEnabled(true);   // Enable play button
        
        // Keep pause enabled for user convenience
        pauseAudioButton.setEnabled(true);
        // CHANGED: Keep stop button enabled for consistency
        stopAudioButton.setEnabled(false);
    }
}

/**
 * Updates the video control buttons based on the current playback state
 * Similar to audio buttons but for video controls
 */
private void updateVideoButtons() {
    // Check if video is currently playing
    if (currentVideoPlayer != null && currentVideoPlayer.isPlaying()) {
        // Update play button to show playing state
        playVideoButton.setText("🎬 Playing...");
        playVideoButton.setEnabled(false);  // Disable since already playing
        
        // Enable stop button since video is playing
        stopVideoButton.setEnabled(true);
    } else {
        // Video is not playing - restore default state
        playVideoButton.setText("🎬 Play Video");
        playVideoButton.setEnabled(true);   // Enable play button
        
        // Disable stop button since nothing is playing
        stopVideoButton.setEnabled(false);
    }
}

// ========================================================================================
// CUSTOM STYLED BUTTON CREATION
// ========================================================================================

/**
 * Creates a custom styled button with gradient background and rounded corners
 * Used for main navigation and action buttons throughout the application
 * 
 * @param text The text to display on the button
 * @param bgColor The background color for the button
 * @param textColor The text color for the button
 * @return A fully styled JButton with custom appearance
 */
private JButton createStyledButton(String text, Color bgColor, Color textColor) {
    // Create a custom JButton with overridden paint method
    JButton button = new JButton(text) {
        @Override
        protected void paintComponent(Graphics g) {
            // Enable anti-aliasing for smooth graphics
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
           
            // Create a gradient background from lighter to darker shade
            GradientPaint gradient = new GradientPaint(0, 0, bgColor.brighter(), 0, getHeight(), bgColor.darker());
            g2.setPaint(gradient);
            // Draw rounded rectangle for the background
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), 15, 15);
           
            // Add a subtle border around the button
            g2.setColor(bgColor.darker());
            g2.setStroke(new BasicStroke(1.5f));
            g2.drawRoundRect(0, 0, getWidth()-1, getHeight()-1, 15, 15);
           
            // Clean up graphics resources
            g2.dispose();
            // Call parent paint method for text rendering
            super.paintComponent(g);
        }
    };
   
    // Set button appearance properties
    button.setForeground(textColor);                           // Text color
    button.setFont(new Font("Segoe UI", Font.BOLD, 14));      // Font style
    button.setPreferredSize(new Dimension(140, 45));          // Button size
    button.setFocusPainted(false);                             // Remove focus border
    button.setBorderPainted(false);                            // Remove default border
    button.setContentAreaFilled(false);                        // Remove default background
    button.setCursor(new Cursor(Cursor.HAND_CURSOR));          // Change cursor on hover
   
    // Add interactive hover effects
    button.addMouseListener(new java.awt.event.MouseAdapter() {
        public void mouseEntered(java.awt.event.MouseEvent evt) {
            // Brighten background when mouse enters
            button.setBackground(bgColor.brighter());
        }
        public void mouseExited(java.awt.event.MouseEvent evt) {
            // Restore original background when mouse exits
            button.setBackground(bgColor);
        }
    });
   
    return button;
}

/**
 * Creates a media control button with simpler styling than main buttons
 * Used specifically for audio and video playback controls
 * 
 * @param text The text to display on the button
 * @param bgColor The background color for the button
 * @return A styled JButton optimized for media controls
 */
private JButton createMediaButton(String text, Color bgColor) {
    // Create a custom JButton with simpler gradient styling
    JButton button = new JButton(text) {
        @Override
        protected void paintComponent(Graphics g) {
            // Enable anti-aliasing for smooth graphics
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
           
            // Create a subtle gradient background
            GradientPaint gradient = new GradientPaint(0, 0, bgColor.brighter(), 0, getHeight(), bgColor);
            g2.setPaint(gradient);
            // Draw rounded rectangle with smaller radius than main buttons
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), 12, 12);
           
            // Clean up graphics resources
            g2.dispose();
            // Call parent paint method for text rendering
            super.paintComponent(g);
        }
    };
   
    // Set media button specific properties
    button.setForeground(Color.WHITE);                         // White text for contrast
    button.setFont(new Font("Segoe UI", Font.BOLD, 12));       // Slightly smaller font
    button.setPreferredSize(new Dimension(130, 38));           // Smaller size than main buttons
    button.setFocusPainted(false);                             // Remove focus border
    button.setBorderPainted(false);                            // Remove default border
    button.setContentAreaFilled(false);                        // Remove default background
    button.setCursor(new Cursor(Cursor.HAND_CURSOR));          // Change cursor on hover
   
    return button;
}

// ========================================================================================
// NAVIGATION AND UI LAYOUT
// ========================================================================================

/**
 * Updates the visibility of navigation buttons based on current page
 * Hides back button on first page, next button on last page
 * Always shows the back to menu button for easy navigation
 */
private void updateButtonVisibility() {
    // Show back button only if not on the first page (page 0)
    backButton.setVisible(currentPage > 0);
    
    // Show next button only if not on the last page (page 9)
    nextButton.setVisible(currentPage < 9);
    
    // Always show the back to menu button for easy navigation
    backToMenuButton.setVisible(true);
}

/**
 * Creates the main navigation panel containing media controls and page navigation
 * This panel is displayed at the bottom of the application window
 * 
 * @return A JPanel containing all navigation and media control elements
 */
private JPanel createNavigationPanel() {
    // Create main navigation panel with BorderLayout
    JPanel navigationPanel = new JPanel(new BorderLayout());
    navigationPanel.setBackground(CARD_BACKGROUND);
    
    // Add decorative border with primary color accent
    navigationPanel.setBorder(BorderFactory.createCompoundBorder(
        BorderFactory.createMatteBorder(2, 0, 0, 0, PRIMARY_COLOR),  // Top border
        BorderFactory.createEmptyBorder(15, 20, 15, 20)              // Padding
    ));
  
    // ---- MEDIA CONTROLS SECTION ----
    // Create panel to hold both audio and video controls side by side
    JPanel mediaPanel = new JPanel(new GridLayout(1, 2, 20, 0));
    mediaPanel.setBackground(CARD_BACKGROUND);
  
    // ---- AUDIO CONTROLS PANEL ----
    // Create rounded panel for audio controls with success color accent
    JPanel audioPanel = createRoundedPanel("🎵 Audio Controls", SUCCESS_COLOR);
    
    // Create container for audio control buttons
    JPanel audioButtonsPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 5));
    audioButtonsPanel.setBackground(LIGHT_GRAY);
    
    // Add all audio control buttons to the panel
    audioButtonsPanel.add(playAudioButton);
    audioButtonsPanel.add(pauseAudioButton);
    audioButtonsPanel.add(stopAudioButton);
    
    // Wrap buttons in a scroll pane for overflow handling
    JScrollPane audioScrollPane = new JScrollPane(audioButtonsPanel);
    audioScrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
    audioScrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_NEVER);
    audioScrollPane.setBorder(null);                           // Remove scroll pane border
    audioScrollPane.setBackground(LIGHT_GRAY);
    audioScrollPane.setPreferredSize(new Dimension(0, 60));    // Set fixed height
    
    // Reconfigure audio panel layout to use BorderLayout
    audioPanel.removeAll();                                    // Remove FlowLayout from createRoundedPanel
    audioPanel.setLayout(new BorderLayout());
    audioPanel.add(audioScrollPane, BorderLayout.CENTER);

    // ---- VIDEO CONTROLS PANEL ----
    // Create rounded panel for video controls with purple color accent
    JPanel videoPanel = createRoundedPanel("🎬 Video Controls", new Color(155, 89, 182));
    
    // Create container for video control buttons
    JPanel videoButtonsPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 5));
    videoButtonsPanel.setBackground(LIGHT_GRAY);
    
    // Add video control buttons to the panel
    videoButtonsPanel.add(playVideoButton);
    videoButtonsPanel.add(stopVideoButton);
    
    // Wrap buttons in a scroll pane for consistency with audio panel
    JScrollPane videoScrollPane = new JScrollPane(videoButtonsPanel);
    videoScrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
    videoScrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_NEVER);
    videoScrollPane.setBorder(null);                           // Remove scroll pane border
    videoScrollPane.setBackground(LIGHT_GRAY);
    videoScrollPane.setPreferredSize(new Dimension(0, 60));    // Set fixed height
    
    // Reconfigure video panel layout to use BorderLayout
    videoPanel.removeAll();                                    // Remove FlowLayout from createRoundedPanel
    videoPanel.setLayout(new BorderLayout());
    videoPanel.add(videoScrollPane, BorderLayout.CENTER);
  
    // Add both media control panels to the media panel
    mediaPanel.add(audioPanel);
    mediaPanel.add(videoPanel);
  
    // ---- PAGE NAVIGATION CONTROLS ----
    // Create panel for page navigation buttons
    JPanel navPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
    navPanel.setBackground(CARD_BACKGROUND);
    
    // Add navigation buttons with proper spacing
    navPanel.add(backButton);
    navPanel.add(nextButton);
    navPanel.add(backToMenuButton);
  
    // Assemble the complete navigation panel
    navigationPanel.add(mediaPanel, BorderLayout.CENTER);     // Media controls in center
    navigationPanel.add(navPanel, BorderLayout.SOUTH);        // Navigation buttons at bottom
   
    return navigationPanel;
}

/**
 * Creates a rounded panel with custom styling and colored border
 * Used as a container for grouped controls like audio and video buttons
 * 
 * @param title The title to display at the top of the panel
 * @param accentColor The color to use for the border and title
 * @return A styled JPanel with rounded corners and custom border
 */
private JPanel createRoundedPanel(String title, Color accentColor) {
    // Create panel with custom paint method for rounded appearance
    JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 5)) {
        @Override
        protected void paintComponent(Graphics g) {
            // Enable anti-aliasing for smooth rounded corners
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
           
            // Draw rounded background
            g2.setColor(getBackground());
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), 15, 15);
           
            // Draw colored border around the panel
            g2.setColor(accentColor);
            g2.setStroke(new BasicStroke(2f));
            g2.drawRoundRect(1, 1, getWidth()-2, getHeight()-2, 15, 15);
           
            // Clean up graphics resources
            g2.dispose();
        }
    };
   
    // Set panel background color
    panel.setBackground(LIGHT_GRAY);
    
    // Create compound border with padding and titled border
    panel.setBorder(BorderFactory.createCompoundBorder(
        BorderFactory.createEmptyBorder(5, 5, 5, 5),           // Outer padding
        BorderFactory.createTitledBorder(
            BorderFactory.createEmptyBorder(),                  // No inner border
            title,                                              // Title text
            javax.swing.border.TitledBorder.CENTER,             // Center alignment
            javax.swing.border.TitledBorder.TOP,                // Position at top
            new Font("Segoe UI", Font.BOLD, 12),                // Title font
            accentColor                                         // Title color
        )
    ));
   
    return panel;
}

// End of class
}