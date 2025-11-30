package com.moneyfarm.sections.certificates.buy.report;

import android.app.Application;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.utils.CommonUtils;
import com.moneyfarm.domain.entities.report.ExAnteReportEntity;
import java.io.File;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: ProductReportViewModel.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u0004H\n"}, d2 = {"<anonymous>", "Lkotlin/Pair;", "Ljava/io/File;", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.certificates.buy.report.ProductReportViewModel$generatePdf$2$1$1", f = "ProductReportViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
final class ProductReportViewModel$generatePdf$2$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pair<? extends File, ? extends String>>, Object> {
    final /* synthetic */ InputStream $byteStream;
    final /* synthetic */ String $fileName;
    final /* synthetic */ ExAnteReportEntity $generatedPdf;
    int label;
    final /* synthetic */ ProductReportViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProductReportViewModel$generatePdf$2$1$1(ProductReportViewModel productReportViewModel, String str, ExAnteReportEntity exAnteReportEntity, InputStream inputStream, Continuation<? super ProductReportViewModel$generatePdf$2$1$1> continuation) {
        super(2, continuation);
        this.this$0 = productReportViewModel;
        this.$fileName = str;
        this.$generatedPdf = exAnteReportEntity;
        this.$byteStream = inputStream;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ProductReportViewModel$generatePdf$2$1$1(this.this$0, this.$fileName, this.$generatedPdf, this.$byteStream, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Pair<? extends File, ? extends String>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Pair<? extends File, String>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Pair<? extends File, String>> continuation) {
        return ((ProductReportViewModel$generatePdf$2$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Application application;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        CommonUtils.Companion companion = CommonUtils.INSTANCE;
        application = this.this$0.application;
        File publicDownloadsDirFile = companion.getPublicDownloadsDirFile(application, this.$fileName);
        CommonUtils.INSTANCE.writeFile(publicDownloadsDirFile, this.$byteStream);
        return TuplesKt.to(publicDownloadsDirFile, this.$generatedPdf.getReportId());
    }
}
