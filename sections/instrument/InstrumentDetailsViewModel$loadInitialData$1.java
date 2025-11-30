package com.moneyfarm.sections.instrument;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import arrow.core.NonFatalOrThrowKt;
import arrow.core.raise.DefaultRaise;
import arrow.core.raise.Raise;
import arrow.core.raise.RaiseCancellationException;
import arrow.core.raise.RaiseKt;
import com.moneyfarm.core.facilities.featureproviding.Feature;
import com.moneyfarm.core.facilities.featureproviding.FeatureProviders;
import com.moneyfarm.core.interactors.trading.InstrumentDetailsUseCase;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioDefinition;
import com.moneyfarm.sections.instrument.model.DetailsInstrumentUIModel;
import com.moneyfarm.sections.instrument.model.InstrumentDetailsPageArgs;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: InstrumentDetailsViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.instrument.InstrumentDetailsViewModel$loadInitialData$1", f = "InstrumentDetailsViewModel.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1}, l = {209, 210, 219}, m = "invokeSuspend", n = {"raise$iv$iv$iv", "$this$invokeSuspend_u24lambda_u240", "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-InstrumentDetailsViewModel$loadInitialData$1$1", "raise$iv$iv$iv", "$this$invokeSuspend_u24lambda_u240", "portfolioSpecs", "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-InstrumentDetailsViewModel$loadInitialData$1$1"}, s = {"L$1", "L$2", "I$0", "I$1", "I$2", "I$3", "L$0", "L$1", "L$3", "I$0", "I$1", "I$2", "I$3"})
/* loaded from: classes10.dex */
public final class InstrumentDetailsViewModel$loadInitialData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    final /* synthetic */ InstrumentDetailsViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstrumentDetailsViewModel$loadInitialData$1(InstrumentDetailsViewModel instrumentDetailsViewModel, Continuation<? super InstrumentDetailsViewModel$loadInitialData$1> continuation) {
        super(2, continuation);
        this.this$0 = instrumentDetailsViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InstrumentDetailsViewModel$loadInitialData$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((InstrumentDetailsViewModel$loadInitialData$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(7:1|(1:(1:(1:(3:6|7|8)(2:10|11))(6:12|13|14|15|16|17))(4:26|27|28|29))(5:43|44|45|(1:47)|19)|30|31|(3:33|16|17)|19|(2:(0)|(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0149, code lost:
    
        if (r0 == r2) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x010e, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x010f, code lost:
    
        r4 = r6;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v3, types: [arrow.core.raise.Raise] */
    /* JADX WARN: Type inference failed for: r5v10, types: [arrow.core.raise.Raise] */
    /* JADX WARN: Type inference failed for: r9v5, types: [arrow.core.raise.Raise] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        InstrumentDetailsViewModel instrumentDetailsViewModel;
        int i;
        DefaultRaise defaultRaise;
        InstrumentDetailsViewModel instrumentDetailsViewModel2;
        DefaultRaise defaultRaise2;
        Object portfolioSpecs;
        int i2;
        int i3;
        InstrumentDetailsViewModel instrumentDetailsViewModel3;
        DefaultRaise defaultRaise3;
        DefaultRaise defaultRaise4;
        int i4;
        Triple triple;
        InstrumentDetailsUseCase instrumentDetailsUseCase;
        InstrumentDetailsPageArgs instrumentDetailsPageArgs;
        Object execute2;
        Either.Left left;
        Object instrumentDetails;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i5 = this.label;
        if (i5 == 0) {
            ResultKt.throwOnFailure(obj);
            instrumentDetailsViewModel = this.this$0;
            i = 0;
            DefaultRaise defaultRaise5 = new DefaultRaise(false);
            try {
                defaultRaise2 = defaultRaise5;
                this.L$0 = instrumentDetailsViewModel;
                this.L$1 = defaultRaise5;
                this.L$2 = defaultRaise2;
                this.L$3 = defaultRaise2;
                this.L$4 = instrumentDetailsViewModel;
                this.I$0 = 0;
                this.I$1 = 0;
                this.I$2 = 0;
                this.I$3 = 0;
                this.label = 1;
                portfolioSpecs = instrumentDetailsViewModel.getPortfolioSpecs(this);
                if (portfolioSpecs != coroutine_suspended) {
                    i2 = 0;
                    i3 = 0;
                    instrumentDetailsViewModel3 = instrumentDetailsViewModel;
                    defaultRaise3 = defaultRaise5;
                    defaultRaise4 = defaultRaise2;
                    i4 = 0;
                }
            } catch (RaiseCancellationException e) {
                e = e;
                instrumentDetailsViewModel2 = instrumentDetailsViewModel;
                defaultRaise = defaultRaise5;
                defaultRaise.complete();
                left = new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise));
                instrumentDetailsViewModel2.portfolioAndInstrumentDetail = left;
                this.L$0 = null;
                this.L$1 = null;
                this.L$2 = null;
                this.L$3 = null;
                this.L$4 = null;
                this.label = 3;
                instrumentDetails = this.this$0.getInstrumentDetails(this);
            } catch (Throwable th) {
                th = th;
                defaultRaise = defaultRaise5;
                defaultRaise.complete();
                throw NonFatalOrThrowKt.nonFatalOrThrow(th);
            }
            return coroutine_suspended;
        }
        if (i5 == 1) {
            i = this.I$3;
            int i6 = this.I$2;
            int i7 = this.I$1;
            int i8 = this.I$0;
            InstrumentDetailsViewModel instrumentDetailsViewModel4 = (InstrumentDetailsViewModel) this.L$4;
            ?? r9 = (Raise) this.L$3;
            ?? r10 = (Raise) this.L$2;
            defaultRaise3 = (DefaultRaise) this.L$1;
            InstrumentDetailsViewModel instrumentDetailsViewModel5 = (InstrumentDetailsViewModel) this.L$0;
            try {
                try {
                    ResultKt.throwOnFailure(obj);
                    i2 = i7;
                    instrumentDetailsViewModel = instrumentDetailsViewModel4;
                    instrumentDetailsViewModel3 = instrumentDetailsViewModel5;
                    defaultRaise4 = r9;
                    defaultRaise2 = r10;
                    i3 = i8;
                    i4 = i6;
                    portfolioSpecs = obj;
                } catch (RaiseCancellationException e2) {
                    e = e2;
                    instrumentDetailsViewModel2 = instrumentDetailsViewModel4;
                    defaultRaise = defaultRaise3;
                    defaultRaise.complete();
                    left = new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise));
                    instrumentDetailsViewModel2.portfolioAndInstrumentDetail = left;
                    this.L$0 = null;
                    this.L$1 = null;
                    this.L$2 = null;
                    this.L$3 = null;
                    this.L$4 = null;
                    this.label = 3;
                    instrumentDetails = this.this$0.getInstrumentDetails(this);
                }
            } catch (Throwable th2) {
                th = th2;
                defaultRaise = defaultRaise3;
                defaultRaise.complete();
                throw NonFatalOrThrowKt.nonFatalOrThrow(th);
            }
        } else {
            if (i5 != 2) {
                if (i5 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            instrumentDetailsViewModel2 = (InstrumentDetailsViewModel) this.L$4;
            Triple triple2 = (Triple) this.L$3;
            ?? r5 = (Raise) this.L$2;
            defaultRaise = (DefaultRaise) this.L$0;
            try {
                ResultKt.throwOnFailure(obj);
                defaultRaise2 = r5;
                triple = triple2;
                execute2 = obj;
                Pair pair = TuplesKt.to(triple, (DetailsInstrumentUIModel) defaultRaise2.bind((Either) execute2));
                defaultRaise.complete();
                left = new Either.Right(pair);
            } catch (RaiseCancellationException e3) {
                e = e3;
                defaultRaise.complete();
                left = new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise));
                instrumentDetailsViewModel2.portfolioAndInstrumentDetail = left;
                this.L$0 = null;
                this.L$1 = null;
                this.L$2 = null;
                this.L$3 = null;
                this.L$4 = null;
                this.label = 3;
                instrumentDetails = this.this$0.getInstrumentDetails(this);
            } catch (Throwable th3) {
                th = th3;
                defaultRaise.complete();
                throw NonFatalOrThrowKt.nonFatalOrThrow(th);
            }
            instrumentDetailsViewModel2.portfolioAndInstrumentDetail = left;
            this.L$0 = null;
            this.L$1 = null;
            this.L$2 = null;
            this.L$3 = null;
            this.L$4 = null;
            this.label = 3;
            instrumentDetails = this.this$0.getInstrumentDetails(this);
        }
        triple = (Triple) defaultRaise4.bind((Either) portfolioSpecs);
        instrumentDetailsUseCase = instrumentDetailsViewModel3.instrumentDetailsUseCase;
        PortfolioDefinition portfolioDefinition = (PortfolioDefinition) triple.getFirst();
        instrumentDetailsPageArgs = instrumentDetailsViewModel3.args;
        InstrumentDetailsUseCase.Params params = new InstrumentDetailsUseCase.Params(portfolioDefinition, instrumentDetailsPageArgs.getInstrumentId(), FeatureProviders.INSTANCE.isEnabled(new Feature.RecurringPlan()));
        this.L$0 = defaultRaise3;
        this.L$1 = SpillingKt.nullOutSpilledVariable(defaultRaise2);
        this.L$2 = defaultRaise2;
        this.L$3 = triple;
        this.L$4 = instrumentDetailsViewModel;
        this.I$0 = i3;
        this.I$1 = i2;
        this.I$2 = i4;
        this.I$3 = i;
        this.label = 2;
        execute2 = instrumentDetailsUseCase.execute2(params, (Continuation<? super Either<? extends MfErrorEntity, DetailsInstrumentUIModel>>) this);
        if (execute2 != coroutine_suspended) {
            instrumentDetailsViewModel2 = instrumentDetailsViewModel;
            defaultRaise = defaultRaise3;
            Pair pair2 = TuplesKt.to(triple, (DetailsInstrumentUIModel) defaultRaise2.bind((Either) execute2));
            defaultRaise.complete();
            left = new Either.Right(pair2);
            instrumentDetailsViewModel2.portfolioAndInstrumentDetail = left;
            this.L$0 = null;
            this.L$1 = null;
            this.L$2 = null;
            this.L$3 = null;
            this.L$4 = null;
            this.label = 3;
            instrumentDetails = this.this$0.getInstrumentDetails(this);
        }
        return coroutine_suspended;
    }
}
