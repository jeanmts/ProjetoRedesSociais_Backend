package serratec.info4.redes_socias.dto;

public class FileDownloadResponseDTO {

	private final String fileName;
	private final String contentType;
	private final long size;
	private final byte[] fileData;

	public FileDownloadResponseDTO(String fileName, String contentType, long size, byte[] fileData) {
		this.fileName = fileName;
		this.contentType = contentType;
		this.size = size;
		this.fileData = fileData;
	}

	public String getFileName() {
		return fileName;
	}

	public String getContentType() {
		return contentType;
	}

	public long getSize() {
		return size;
	}

	public byte[] getFileData() {
		return fileData;
	}
}
