package com.moneyfarm.core.utils;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.exifinterface.media.ExifInterface;
import com.moneyfarm.IConstantsKt;
import com.salesforce.marketingcloud.config.a;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BitmapUtils.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/moneyfarm/core/utils/BitmapUtils;", "", "<init>", "()V", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class BitmapUtils {
    public static final int $stable = 0;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* compiled from: BitmapUtils.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tJ\u0018\u0010\n\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\rJ\u0018\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\rH\u0002J \u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0015\u001a\u00020\tJ\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u000b\u001a\u00020\u0005H\u0002¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/core/utils/BitmapUtils$Companion;", "", "<init>", "()V", "saveBitmap", "Ljava/io/File;", "bitmap", "Landroid/graphics/Bitmap;", a.j, "", "loadImage", "file", "maxSize", "", "rotateBitmap", "exifOrientation", "scaleToMaxWidthOrHeight", "recycle", "", "bitmapToByteArray", "", "filePath", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x0026 -> B:11:0x004e). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x004b -> B:11:0x004e). Please report as a decompilation issue!!! */
        public final File saveBitmap(Bitmap bitmap, String path) {
            FileOutputStream fileOutputStream;
            Intrinsics.checkNotNullParameter(path, "path");
            FileOutputStream fileOutputStream2 = null;
            if (bitmap == null) {
                return null;
            }
            File file = new File(path);
            try {
                try {
                    try {
                        try {
                            fileOutputStream = new FileOutputStream(path);
                        } catch (Throwable th) {
                            th = th;
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                } catch (Exception e2) {
                    e = e2;
                }
            } catch (IOException e3) {
                e3.printStackTrace();
            }
            try {
                fileOutputStream2 = fileOutputStream;
                Boolean.valueOf(bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream2));
                fileOutputStream.close();
            } catch (Exception e4) {
                e = e4;
                fileOutputStream2 = fileOutputStream;
                e.printStackTrace();
                Unit unit = Unit.INSTANCE;
                if (fileOutputStream2 != null) {
                    fileOutputStream2.close();
                }
                return file;
            } catch (Throwable th2) {
                th = th2;
                fileOutputStream2 = fileOutputStream;
                if (fileOutputStream2 != null) {
                    try {
                        fileOutputStream2.close();
                    } catch (IOException e5) {
                        e5.printStackTrace();
                    }
                }
                throw th;
            }
            return file;
        }

        public final Bitmap loadImage(File file, int maxSize) {
            Intrinsics.checkNotNullParameter(file, "file");
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(file.getAbsolutePath(), options);
            options.inJustDecodeBounds = false;
            options.inSampleSize = 1;
            while (true) {
                int i = maxSize * 2;
                if (options.outHeight / options.inSampleSize <= i && options.outWidth / options.inSampleSize <= i) {
                    break;
                }
                options.inSampleSize *= 2;
            }
            Bitmap decodeFile = BitmapFactory.decodeFile(file.getAbsolutePath(), options);
            if (decodeFile == null) {
                return null;
            }
            Bitmap scaleToMaxWidthOrHeight = scaleToMaxWidthOrHeight(decodeFile, maxSize, false);
            try {
                return rotateBitmap(scaleToMaxWidthOrHeight, new ExifInterface(file.getAbsolutePath()).getAttributeInt(ExifInterface.TAG_ORIENTATION, 0));
            } catch (IOException e) {
                e.printStackTrace();
                return scaleToMaxWidthOrHeight;
            }
        }

        private final Bitmap rotateBitmap(Bitmap bitmap, int exifOrientation) {
            Bitmap bitmap2;
            Matrix matrix = new Matrix();
            switch (exifOrientation) {
                case 2:
                    matrix.setScale(-1.0f, 1.0f);
                    break;
                case 3:
                    matrix.setRotate(180.0f);
                    break;
                case 4:
                    matrix.setRotate(180.0f);
                    matrix.postScale(-1.0f, 1.0f);
                    break;
                case 5:
                    matrix.setRotate(90.0f);
                    matrix.postScale(-1.0f, 1.0f);
                    break;
                case 6:
                    matrix.setRotate(90.0f);
                    break;
                case 7:
                    matrix.setRotate(-90.0f);
                    matrix.postScale(-1.0f, 1.0f);
                    break;
                case 8:
                    matrix.setRotate(-90.0f);
                    break;
                default:
                    return bitmap;
            }
            try {
                bitmap2 = bitmap;
                try {
                    Bitmap createBitmap = Bitmap.createBitmap(bitmap2, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
                    Intrinsics.checkNotNullExpressionValue(createBitmap, "createBitmap(...)");
                    bitmap2.recycle();
                    return createBitmap;
                } catch (OutOfMemoryError e) {
                    e = e;
                    e.printStackTrace();
                    return bitmap2;
                }
            } catch (OutOfMemoryError e2) {
                e = e2;
                bitmap2 = bitmap;
            }
        }

        private final Bitmap scaleToMaxWidthOrHeight(Bitmap bitmap, int maxSize, boolean recycle) {
            if (bitmap.getWidth() > bitmap.getHeight()) {
                if (bitmap.getWidth() > maxSize) {
                    Bitmap createScaledBitmap = Bitmap.createScaledBitmap(bitmap, maxSize, (bitmap.getHeight() * maxSize) / bitmap.getWidth(), true);
                    Intrinsics.checkNotNullExpressionValue(createScaledBitmap, "createScaledBitmap(...)");
                    if (recycle) {
                        bitmap.recycle();
                    }
                    return createScaledBitmap;
                }
            } else if (bitmap.getHeight() > maxSize) {
                Bitmap createScaledBitmap2 = Bitmap.createScaledBitmap(bitmap, (bitmap.getWidth() * maxSize) / bitmap.getHeight(), maxSize, true);
                Intrinsics.checkNotNullExpressionValue(createScaledBitmap2, "createScaledBitmap(...)");
                if (recycle) {
                    bitmap.recycle();
                }
                return createScaledBitmap2;
            }
            return bitmap;
        }

        public final byte[] bitmapToByteArray(String filePath) {
            Intrinsics.checkNotNullParameter(filePath, "filePath");
            return bitmapToByteArray(new File(filePath));
        }

        private final byte[] bitmapToByteArray(File file) {
            Bitmap loadImage = loadImage(file, IConstantsKt.UPLOAD_IMAGE_MAX_SIZE);
            if (loadImage == null) {
                return null;
            }
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            loadImage.compress(Bitmap.CompressFormat.JPEG, 80, byteArrayOutputStream);
            loadImage.recycle();
            return byteArrayOutputStream.toByteArray();
        }
    }
}
