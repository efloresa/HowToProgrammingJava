package cap25.jdbc.oracle;

import javax.swing.text.AttributeSet;
import javax.swing.text.BadLocationException;
import javax.swing.text.PlainDocument;

public class UpperCasePlainDocument extends PlainDocument {

	/**
	 * 
	 */
	private static final long serialVersionUID = 7228922528931554734L;
	
	@Override
    public void insertString(int offs, String str, AttributeSet a) throws BadLocationException {
        super.insertString(offs, str.toUpperCase(), a);
    }

}
