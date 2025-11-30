package com.moneyfarm.sections.certificates.buy.report;

import android.graphics.Bitmap;
import androidx.compose.runtime.ProduceStateScope;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.IConstantsKt;
import com.moneyfarm.core.utils.BitmapUtils;
import defpackage.isNotAttached;
import java.io.File;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ProductReportFragment.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/runtime/ProduceStateScope;", "Landroid/graphics/Bitmap;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.certificates.buy.report.ProductReportFragmentKt$ReportScreen$bitmapFile$2$1", f = "ProductReportFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class ProductReportFragmentKt$ReportScreen$bitmapFile$2$1 extends SuspendLambda implements Function2<ProduceStateScope<Bitmap>, Continuation<? super Unit>, Object> {
    final /* synthetic */ File $pdfFile;
    final /* synthetic */ File $tempFile;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProductReportFragmentKt$ReportScreen$bitmapFile$2$1(File file, File file2, Continuation<? super ProductReportFragmentKt$ReportScreen$bitmapFile$2$1> continuation) {
        super(2, continuation);
        this.$pdfFile = file;
        this.$tempFile = file2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ProductReportFragmentKt$ReportScreen$bitmapFile$2$1 productReportFragmentKt$ReportScreen$bitmapFile$2$1 = new ProductReportFragmentKt$ReportScreen$bitmapFile$2$1(this.$pdfFile, this.$tempFile, continuation);
        productReportFragmentKt$ReportScreen$bitmapFile$2$1.L$0 = obj;
        return productReportFragmentKt$ReportScreen$bitmapFile$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ProduceStateScope<Bitmap> produceStateScope, Continuation<? super Unit> continuation) {
        return ((ProductReportFragmentKt$ReportScreen$bitmapFile$2$1) create(produceStateScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProduceStateScope produceStateScope = (ProduceStateScope) this.L$0;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        File file = this.$pdfFile;
        if (file != null) {
            produceStateScope.setValue(BitmapUtils.INSTANCE.loadImage(isNotAttached.renderPdf(file, this.$tempFile), IConstantsKt.PREVIEW_IMAGE_MAX_SIZE));
        }
        return Unit.INSTANCE;
    }
}
