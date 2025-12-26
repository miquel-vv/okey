package com.miquelvv.rummikub.i18n;

import java.text.MessageFormat;
import java.util.Locale;
import java.util.ResourceBundle;
import com.miquelvv.rummikub.exceptions.WrongLanguage;

public class I18N {
	
	// Attributen
	static I18N i18n = new I18N(); 
	private ResourceBundle rb;
	private MessageFormat messageForm = new MessageFormat("");
	private Object[] messageArguments = {2, 4};
	
	// Constructor
	private I18N() {}
	
	// Methoden
	
	public static I18N getInstance() {
		return i18n; 
	}
	
	public void setResourceBundle(String taal) throws WrongLanguage {
		switch(taal) {
		case "nl": 
			rb = ResourceBundle.getBundle("properties/messages", new Locale("nl", "BE"));
			break;
		case "en":
			rb = ResourceBundle.getBundle("properties/messages", new Locale("en", "US"));
			break;
		default:
			throw new WrongLanguage(); 
		}
	}

	public String vertaler(String message) {
		messageForm.applyPattern(rb.getString(message));
		return messageForm.format(messageArguments);
	}

}
