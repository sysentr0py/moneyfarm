package com.moneyfarm.sections.certificates.buy.report;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import arrow.core.NonFatalOrThrowKt;
import arrow.core.raise.DefaultRaise;
import arrow.core.raise.Raise;
import arrow.core.raise.RaiseCancellationException;
import arrow.core.raise.RaiseKt;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.report.ExAnteReportEntity;
import com.moneyfarm.domain.repository.ReportRepository;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.certificates.buy.report.models.ProductReportState;
import defpackage.isNotAttached;
import java.io.File;
import java.io.InputStream;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ProductReportViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.certificates.buy.report.ProductReportViewModel$generatePdf$2", f = "ProductReportViewModel.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2}, l = {ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE, 49, 57}, m = "invokeSuspend", n = {"$this$launch", "raise$iv$iv$iv", "$this$invokeSuspend_u24lambda_u240", "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-ProductReportViewModel$generatePdf$2$1", "$this$launch", "raise$iv$iv$iv", "$this$invokeSuspend_u24lambda_u240", "generatedPdf", "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-ProductReportViewModel$generatePdf$2$1", "$this$launch", "raise$iv$iv$iv", "$this$invokeSuspend_u24lambda_u240", "generatedPdf", "byteStream", "fileName", "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-ProductReportViewModel$generatePdf$2$1"}, s = {"L$0", "L$2", "L$3", "I$0", "I$1", "I$2", "I$3", "L$0", "L$2", "L$3", "L$5", "I$0", "I$1", "I$2", "I$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "I$1", "I$2", "I$3"})
/* loaded from: classes10.dex */
public final class ProductReportViewModel$generatePdf$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    final /* synthetic */ ProductReportViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProductReportViewModel$generatePdf$2(ProductReportViewModel productReportViewModel, Continuation<? super ProductReportViewModel$generatePdf$2> continuation) {
        super(2, continuation);
        this.this$0 = productReportViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ProductReportViewModel$generatePdf$2 productReportViewModel$generatePdf$2 = new ProductReportViewModel$generatePdf$2(this.this$0, continuation);
        productReportViewModel$generatePdf$2.L$0 = obj;
        return productReportViewModel$generatePdf$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ProductReportViewModel$generatePdf$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0172  */
    /* JADX WARN: Type inference failed for: r10v12, types: [arrow.core.raise.Raise] */
    /* JADX WARN: Type inference failed for: r10v9, types: [arrow.core.raise.Raise] */
    /* JADX WARN: Type inference failed for: r11v10, types: [arrow.core.raise.Raise] */
    /* JADX WARN: Type inference failed for: r3v0, types: [int] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [arrow.core.raise.DefaultRaise] */
    /* JADX WARN: Type inference failed for: r3v4, types: [arrow.core.raise.DefaultRaise] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Either left;
        MutableStateFlow mutableStateFlow;
        ProductReportState copy$default;
        MutableStateFlow mutableStateFlow2;
        Object value;
        MutableStateFlow mutableStateFlow3;
        ReportRepository reportRepository;
        ProductReportState state;
        Object createExAnteReport;
        ProductReportViewModel productReportViewModel;
        int i;
        int i2;
        DefaultRaise defaultRaise;
        DefaultRaise defaultRaise2;
        DefaultRaise defaultRaise3;
        int i3;
        int i4;
        ReportRepository reportRepository2;
        Object downloadFileByUrl;
        DefaultRaise defaultRaise4;
        ExAnteReportEntity exAnteReportEntity;
        DefaultRaise defaultRaise5;
        ProductReportViewModel productReportViewModel2;
        int i5;
        int i6;
        Raise raise;
        int i7;
        int i8;
        Raise raise2;
        Deferred async$default;
        Object await;
        DefaultRaise defaultRaise6;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ?? r3 = this.label;
        try {
            try {
            } catch (RaiseCancellationException e) {
                e = e;
                r3 = defaultRaise4;
            } catch (Throwable th) {
                th = th;
                r3 = defaultRaise4;
            }
        } catch (RaiseCancellationException e2) {
            e = e2;
        } catch (Throwable th2) {
            th = th2;
        }
        if (r3 == 0) {
            ResultKt.throwOnFailure(obj);
            ProductReportViewModel productReportViewModel3 = this.this$0;
            DefaultRaise defaultRaise7 = new DefaultRaise(false);
            try {
                DefaultRaise defaultRaise8 = defaultRaise7;
                reportRepository = productReportViewModel3.reportRepository;
                state = productReportViewModel3.getState();
                String orderId = state.getOrderId();
                this.L$0 = coroutineScope;
                this.L$1 = productReportViewModel3;
                this.L$2 = defaultRaise7;
                this.L$3 = defaultRaise8;
                this.L$4 = defaultRaise8;
                this.I$0 = 0;
                this.I$1 = 0;
                this.I$2 = 0;
                this.I$3 = 0;
                this.label = 1;
                createExAnteReport = reportRepository.createExAnteReport(orderId, this);
                if (createExAnteReport != coroutine_suspended) {
                    productReportViewModel = productReportViewModel3;
                    i = 0;
                    i2 = 0;
                    defaultRaise = defaultRaise7;
                    defaultRaise2 = defaultRaise8;
                    defaultRaise3 = defaultRaise2;
                    i3 = 0;
                    i4 = 0;
                }
                return coroutine_suspended;
            } catch (RaiseCancellationException e3) {
                e = e3;
                r3 = defaultRaise7;
                r3.complete();
                left = new Either.Left(RaiseKt.raisedOrRethrow(e, r3));
                final ProductReportViewModel productReportViewModel4 = this.this$0;
                if (left instanceof Either.Right) {
                }
                mutableStateFlow2 = this.this$0._productReportStateFlow;
                do {
                    value = mutableStateFlow2.getValue();
                } while (!mutableStateFlow2.compareAndSet(value, copy$default));
                return Unit.INSTANCE;
            } catch (Throwable th3) {
                th = th3;
                r3 = defaultRaise7;
                r3.complete();
                throw NonFatalOrThrowKt.nonFatalOrThrow(th);
            }
        }
        if (r3 != 1) {
            if (r3 != 2) {
                if (r3 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                raise2 = (Raise) this.L$2;
                defaultRaise6 = (DefaultRaise) this.L$1;
                try {
                    ResultKt.throwOnFailure(obj);
                    raise = raise2;
                    await = obj;
                    try {
                        Pair pair = (Pair) await;
                        defaultRaise6.complete();
                        left = new Either.Right(pair);
                        final ProductReportViewModel productReportViewModel42 = this.this$0;
                        if (left instanceof Either.Right) {
                            Pair pair2 = (Pair) ((Either.Right) left).getValue();
                            File file = (File) pair2.component1();
                            String str = (String) pair2.component2();
                            mutableStateFlow3 = productReportViewModel42._productReportStateFlow;
                            copy$default = ProductReportState.copy$default((ProductReportState) mutableStateFlow3.getValue(), null, null, ProductReportState.PdfState.Ready.INSTANCE, file, str, false, 35, null);
                        } else if (left instanceof Either.Left) {
                            mutableStateFlow = productReportViewModel42._productReportStateFlow;
                            copy$default = ProductReportState.copy$default((ProductReportState) mutableStateFlow.getValue(), null, null, new ProductReportState.PdfState.Failed(new Function0() { // from class: com.moneyfarm.sections.certificates.buy.report.ProductReportViewModel$generatePdf$2$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    Unit invokeSuspend$lambda$2$lambda$1;
                                    invokeSuspend$lambda$2$lambda$1 = ProductReportViewModel$generatePdf$2.invokeSuspend$lambda$2$lambda$1(ProductReportViewModel.this);
                                    return invokeSuspend$lambda$2$lambda$1;
                                }
                            }), null, null, false, 59, null);
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                        mutableStateFlow2 = this.this$0._productReportStateFlow;
                        do {
                            value = mutableStateFlow2.getValue();
                        } while (!mutableStateFlow2.compareAndSet(value, copy$default));
                        return Unit.INSTANCE;
                    } catch (Exception e4) {
                        e = e4;
                        raise2 = raise;
                        raise2.raise(new MfErrorEntity.Undefined(e));
                        throw new KotlinNothingValueException();
                    }
                } catch (Exception e5) {
                    e = e5;
                    raise2.raise(new MfErrorEntity.Undefined(e));
                    throw new KotlinNothingValueException();
                }
            }
            int i9 = this.I$3;
            int i10 = this.I$2;
            int i11 = this.I$1;
            int i12 = this.I$0;
            ExAnteReportEntity exAnteReportEntity2 = (ExAnteReportEntity) this.L$5;
            ?? r10 = (Raise) this.L$4;
            raise = (Raise) this.L$3;
            defaultRaise4 = (DefaultRaise) this.L$2;
            ProductReportViewModel productReportViewModel5 = (ProductReportViewModel) this.L$1;
            ResultKt.throwOnFailure(obj);
            i6 = i12;
            exAnteReportEntity = exAnteReportEntity2;
            productReportViewModel2 = productReportViewModel5;
            i8 = i9;
            i5 = i11;
            defaultRaise5 = r10;
            i7 = i10;
            downloadFileByUrl = obj;
            InputStream inputStream = (InputStream) defaultRaise5.bind((Either) downloadFileByUrl);
            try {
                String m4toTextrcJrKQc = isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m13165getCertificateBuyPageExAnteFileNameJxLJQgU(), new MfSParam[0]);
                async$default = BuildersKt__Builders_commonKt.async$default(coroutineScope, Dispatchers.getIO(), null, new ProductReportViewModel$generatePdf$2$1$1(productReportViewModel2, m4toTextrcJrKQc, exAnteReportEntity, inputStream, null), 2, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                this.L$1 = defaultRaise4;
                this.L$2 = raise;
                this.L$3 = SpillingKt.nullOutSpilledVariable(exAnteReportEntity);
                this.L$4 = SpillingKt.nullOutSpilledVariable(inputStream);
                this.L$5 = SpillingKt.nullOutSpilledVariable(m4toTextrcJrKQc);
                this.I$0 = i6;
                this.I$1 = i5;
                this.I$2 = i7;
                this.I$3 = i8;
                this.label = 3;
                await = async$default.await(this);
                if (await != coroutine_suspended) {
                    defaultRaise6 = defaultRaise4;
                    Pair pair3 = (Pair) await;
                    defaultRaise6.complete();
                    left = new Either.Right(pair3);
                    final ProductReportViewModel productReportViewModel422 = this.this$0;
                    if (left instanceof Either.Right) {
                    }
                    mutableStateFlow2 = this.this$0._productReportStateFlow;
                    do {
                        value = mutableStateFlow2.getValue();
                    } while (!mutableStateFlow2.compareAndSet(value, copy$default));
                    return Unit.INSTANCE;
                }
                return coroutine_suspended;
            } catch (Exception e6) {
                e = e6;
                raise2 = raise;
                raise2.raise(new MfErrorEntity.Undefined(e));
                throw new KotlinNothingValueException();
            }
        }
        int i13 = this.I$3;
        int i14 = this.I$2;
        int i15 = this.I$1;
        int i16 = this.I$0;
        ?? r102 = (Raise) this.L$4;
        ?? r11 = (Raise) this.L$3;
        DefaultRaise defaultRaise9 = (DefaultRaise) this.L$2;
        ProductReportViewModel productReportViewModel6 = (ProductReportViewModel) this.L$1;
        ResultKt.throwOnFailure(obj);
        i3 = i13;
        defaultRaise = defaultRaise9;
        defaultRaise2 = r102;
        i4 = i15;
        productReportViewModel = productReportViewModel6;
        defaultRaise3 = r11;
        i2 = i16;
        i = i14;
        createExAnteReport = obj;
        ExAnteReportEntity exAnteReportEntity3 = (ExAnteReportEntity) defaultRaise2.bind((Either) createExAnteReport);
        reportRepository2 = productReportViewModel.reportRepository;
        String pdfUrl = exAnteReportEntity3.getPdfUrl();
        this.L$0 = coroutineScope;
        this.L$1 = productReportViewModel;
        this.L$2 = defaultRaise;
        this.L$3 = defaultRaise3;
        this.L$4 = defaultRaise3;
        this.L$5 = exAnteReportEntity3;
        this.I$0 = i2;
        this.I$1 = i4;
        this.I$2 = i;
        this.I$3 = i3;
        this.label = 2;
        downloadFileByUrl = reportRepository2.downloadFileByUrl(pdfUrl, this);
        if (downloadFileByUrl != coroutine_suspended) {
            defaultRaise4 = defaultRaise;
            exAnteReportEntity = exAnteReportEntity3;
            defaultRaise5 = defaultRaise3;
            productReportViewModel2 = productReportViewModel;
            i5 = i4;
            i6 = i2;
            raise = defaultRaise5;
            i7 = i;
            i8 = i3;
            InputStream inputStream2 = (InputStream) defaultRaise5.bind((Either) downloadFileByUrl);
            String m4toTextrcJrKQc2 = isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m13165getCertificateBuyPageExAnteFileNameJxLJQgU(), new MfSParam[0]);
            async$default = BuildersKt__Builders_commonKt.async$default(coroutineScope, Dispatchers.getIO(), null, new ProductReportViewModel$generatePdf$2$1$1(productReportViewModel2, m4toTextrcJrKQc2, exAnteReportEntity, inputStream2, null), 2, null);
            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
            this.L$1 = defaultRaise4;
            this.L$2 = raise;
            this.L$3 = SpillingKt.nullOutSpilledVariable(exAnteReportEntity);
            this.L$4 = SpillingKt.nullOutSpilledVariable(inputStream2);
            this.L$5 = SpillingKt.nullOutSpilledVariable(m4toTextrcJrKQc2);
            this.I$0 = i6;
            this.I$1 = i5;
            this.I$2 = i7;
            this.I$3 = i8;
            this.label = 3;
            await = async$default.await(this);
            if (await != coroutine_suspended) {
            }
        }
        return coroutine_suspended;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$2$lambda$1(ProductReportViewModel productReportViewModel) {
        productReportViewModel.generatePdf();
        return Unit.INSTANCE;
    }
}
