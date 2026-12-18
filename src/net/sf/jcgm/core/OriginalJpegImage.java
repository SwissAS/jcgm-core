package net.sf.jcgm.core;

import java.awt.image.BufferedImage;

/**
 * Decoded JPEG pixels with their original compressed representation.
 * SVG image handlers can use {@code image.getJpegBytes()} without re-encoding.
 * The pixels must not be modified when using the original representation.
 *
 * @author DIAA
 * @since 16.Dec.2026
 */
public final class OriginalJpegImage extends BufferedImage {
	private final byte[] jpegBytes;

	/**
	 * Shares the decoded image's raster and retains a copy of its JPEG bytes.
	 *
	 * @param image decoded JPEG image
	 * @param jpegBytes original JPEG bitstream
	 */
	public OriginalJpegImage(BufferedImage image, byte[] jpegBytes) {
		super(image.getColorModel(), image.getRaster(), image.isAlphaPremultiplied(), null);
		this.jpegBytes = jpegBytes.clone();
	}

	/**
	 * Returns a defensive copy of the original JPEG bitstream.
	 *
	 * @return original encoded bytes
	 */
	public byte[] getJpegBytes() {
		return this.jpegBytes.clone();
	}
}
