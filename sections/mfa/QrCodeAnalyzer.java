package com.moneyfarm.sections.mfa;

import android.media.Image;
import androidx.camera.core.ImageAnalysis;
import androidx.camera.core.ImageProxy;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.mlkit.vision.barcode.BarcodeScanner;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.google.mlkit.vision.common.InputImage;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: QrCodeAnalyzer.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B2\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012!\u0010\u0004\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0005¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u000fH\u0017R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R)\u0010\u0004\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/moneyfarm/sections/mfa/QrCodeAnalyzer;", "Landroidx/camera/core/ImageAnalysis$Analyzer;", "barcodeScanner", "Lcom/google/mlkit/vision/barcode/BarcodeScanner;", "onQrCodesDetected", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "qrCode", "", "<init>", "(Lcom/google/mlkit/vision/barcode/BarcodeScanner;Lkotlin/jvm/functions/Function1;)V", "analyze", "imageProxy", "Landroidx/camera/core/ImageProxy;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class QrCodeAnalyzer implements ImageAnalysis.Analyzer {
    public static final int $stable = 8;
    private final BarcodeScanner barcodeScanner;
    private final Function1<String, Unit> onQrCodesDetected;

    /* JADX WARN: Multi-variable type inference failed */
    public QrCodeAnalyzer(BarcodeScanner barcodeScanner, Function1<? super String, Unit> onQrCodesDetected) {
        Intrinsics.checkNotNullParameter(barcodeScanner, "barcodeScanner");
        Intrinsics.checkNotNullParameter(onQrCodesDetected, "onQrCodesDetected");
        this.barcodeScanner = barcodeScanner;
        this.onQrCodesDetected = onQrCodesDetected;
    }

    @Override // androidx.camera.core.ImageAnalysis.Analyzer
    public void analyze(final ImageProxy imageProxy) {
        Intrinsics.checkNotNullParameter(imageProxy, "imageProxy");
        Image image = imageProxy.getImage();
        if (image != null) {
            InputImage fromMediaImage = InputImage.fromMediaImage(image, imageProxy.getImageInfo().getRotationDegrees());
            Intrinsics.checkNotNullExpressionValue(fromMediaImage, "fromMediaImage(...)");
            Task<List<Barcode>> process = this.barcodeScanner.process(fromMediaImage);
            final Function1 function1 = new Function1() { // from class: com.moneyfarm.sections.mfa.QrCodeAnalyzer$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit analyze$lambda$4$lambda$1;
                    analyze$lambda$4$lambda$1 = QrCodeAnalyzer.analyze$lambda$4$lambda$1(ImageProxy.this, this, (List) obj);
                    return analyze$lambda$4$lambda$1;
                }
            };
            if (process.addOnSuccessListener(new OnSuccessListener() { // from class: com.moneyfarm.sections.mfa.QrCodeAnalyzer$$ExternalSyntheticLambda1
                @Override // com.google.android.gms.tasks.OnSuccessListener
                public final void onSuccess(Object obj) {
                    Function1.this.invoke(obj);
                }
            }).addOnFailureListener(new OnFailureListener() { // from class: com.moneyfarm.sections.mfa.QrCodeAnalyzer$$ExternalSyntheticLambda2
                @Override // com.google.android.gms.tasks.OnFailureListener
                public final void onFailure(Exception exc) {
                    QrCodeAnalyzer.analyze$lambda$4$lambda$3(ImageProxy.this, exc);
                }
            }) != null) {
                return;
            }
        }
        imageProxy.close();
        Unit unit = Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit analyze$lambda$4$lambda$1(ImageProxy imageProxy, QrCodeAnalyzer qrCodeAnalyzer, List list) {
        String rawValue;
        Intrinsics.checkNotNull(list);
        Barcode barcode = (Barcode) CollectionsKt.firstOrNull(list);
        if (barcode != null && (rawValue = barcode.getRawValue()) != null) {
            qrCodeAnalyzer.onQrCodesDetected.invoke(rawValue);
        }
        imageProxy.close();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void analyze$lambda$4$lambda$3(ImageProxy imageProxy, Exception it) {
        Intrinsics.checkNotNullParameter(it, "it");
        imageProxy.close();
    }
}
