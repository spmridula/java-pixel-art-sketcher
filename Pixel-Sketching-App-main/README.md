# Pixel-Sketching-App
A simple Java-based tool for creating and saving pixel art using a grid-based drawing interface.

# Explanation of the Project
The Pixel Sketching App is an interactive desktop application developed using Java Swing. It enables users to create pixel-based sketches on a 32x32 canvas using various brushes, colors, and opacity levels. The app includes essential tools like an eraser, undo functionality, and the ability to export the artwork as a PNG image.
This project serves as a creative outlet and also demonstrates the practical use of core Java programming concepts, including event-driven GUI development, image processing, and state management.

# Features of the Application
The application provides a robust set of features for digital sketching:
•	A pixel grid canvas supporting per-pixel color application.
•	Brush options including square, circle, and spray types for varied artistic styles.
•	Opacity adjustment and custom color selection via sliders and color pickers.
•	Eraser tool for removing specific pixels and undo functionality using stack-based logic.
•	Clear All feature to reset the entire canvas.
•	PNG export to preserve the user's design with pixel-perfect accuracy.

# Advantages
This project offers several technical and functional advantages:
•	Enhances understanding of graphical programming and event handling in Java.
•	Offers a clean and interactive UI using standard Swing components.
•	Encourages creative thinking through digital art creation.
•	Demonstrates file handling and real-time drawing mechanisms.
•	Cross-platform compatibility makes it accessible to a wide user base.

 
# Applications and Use Cases
The Pixel Sketching App can be applied in numerous scenarios:
•	As a beginner-friendly platform for creating pixel art.
•	As an educational resource to teach Java Swing, event listeners, and image I/O.
•	For experimentation with custom brushes, canvas rendering, and image export.
•	As a foundation for developing more complex art or game design tools.

# Java Classes and Methods Used
The core implementation relies on two main Java classes:
•	PixelPanel.java – Responsible for rendering the drawing canvas, handling brush logic, and image saving.
•	PixelSketchApp.java – Manages the main application window and integrates the canvas with the user interface.
Significant Java methods and constructs include:
•	mousePressed() and mouseDragged() for drawing interaction.
•	ActionListener and ChangeListener for UI element responsiveness.
•	BufferedImage and ImageIO.write() for image handling.
•	Stack for implementing the undo feature.
•	JColorChooser and JSlider for color and opacity customization.
•	JComboBox for brush selection.

# Conclusion
The Pixel Sketching App exemplifies how core Java concepts can be combined to create a functional and engaging desktop application. It integrates user interface design, real-time drawing functionality, and image processing into a cohesive tool for artistic expression and educational exploration. This project demonstrates practical software development using Java and serves as a foundation for future enhancements such as animation, multi-layer drawing, or collaborative sketching.

 
# Analyzed Software Details
1. Programming Language:
•	Java SE (Standard Edition)
2. Java Libraries and APIs:
•	javax.swing: GUI components like JFrame, JPanel, JButton, JColorChooser
•	java.awt: Event handling with MouseListener, MouseMotionListener, Graphics, Color
•	javax.imageio.ImageIO: Saving pixel art as PNG
•	java.util.Stack: For undo functionality
•	Optional: JFileChooser for selecting save location
3. Development Tools (Inferred):
•	IDE: IntelliJ IDEA / Eclipse / NetBeans
•	Java Development Kit (JDK): Version 8 or higher
4. Execution Environment:
•	Java Runtime Environment (JRE) required
•	Cross-platform: Works on Windows, Linux, and macOS
5. System Requirements (Recommended):
•	RAM: Minimum 2 GB (4 GB preferred)
•	Disk Space: Approximately 150 MB free
•	Processor: Intel/AMD 1.5 GHz or higher
6. Additional (Inferred from Features):
•	Java I/O (ImageIO, optional FileWriter) for PNG export
•	Real-time drawing using MouseMotionListener
•	Undo functionality implemented via Stack
•	Support for multiple brush types (circle, square, spray)
•	Long-press and drag support via mouse event handling
•	Custom color selection and opacity handling using alpha components in Color
•	Potential for threading in future versions for animations or enhanced responsiveness
 
# Outputs (Screenshots):
 ![output](images/output-img.png)
 ![sketch-demo](images/sketch-demo.png)
# Faculty :

Dr. Lakshmi Manikyamba I
Associate Professor

Ms. Renuka A
Assistant Professor 

# Team Members:

Mohammed Afifa Anjum 	- 23011A6645
Geethika Mungara 		- 23011A6649
S P Mridula 			- 23011A6655
M. Ruthvika 			- 23011A6623
