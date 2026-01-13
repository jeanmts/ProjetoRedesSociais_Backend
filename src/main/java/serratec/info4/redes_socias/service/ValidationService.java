package serratec.info4.redes_socias.service;

import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.regex.Pattern;

@Service
public class ValidationService {

	private final DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");
	private final Pattern drivePattern = Pattern.compile("https?://(drive.google.com|docs.google.com).*",
			Pattern.CASE_INSENSITIVE);

	public LocalDate parseDate(String dateStr) {
		try {
			return LocalDate.parse(dateStr, fmt);
		} catch (DateTimeParseException ex) {
			throw new IllegalArgumentException("Datas devem estar no formato DD/MM/AAAA");
		}
	}

	public void validateDateOrder(LocalDate start, LocalDate end) {
		if (end.isBefore(start))
			throw new IllegalArgumentException("Data de término não pode ser anterior à data de início");
	}

	public boolean isValidDriveLink(String link) {
		if (link == null || link.isBlank())
			return false;

		return link.matches("^https:\\/\\/(drive|docs)\\.google\\.com\\/.*$");
	}

	public boolean allowedExtension(String filename) {
		if (filename == null)
			return false;
		String ext = filename.contains(".") ? filename.substring(filename.lastIndexOf('.') + 1).toLowerCase() : "";
		return ext.equals("ppt") || ext.equals("pptx") || ext.equals("doc") || ext.equals("docx") || ext.equals("pdf")
				|| ext.equals("png") || ext.equals("jpeg") || ext.equals("jpg");
	}

	public boolean isValidUrl(String url) {
		if (url == null || url.isBlank()) {
			return false;
		}

		try {
			java.net.URL u = new java.net.URL(url);
			String protocol = u.getProtocol().toLowerCase();

			return protocol.equals("http") || protocol.equals("https");
		} catch (Exception e) {
			return false; // URL malformada
		}
	}

}
