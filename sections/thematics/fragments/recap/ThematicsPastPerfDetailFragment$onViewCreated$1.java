package com.moneyfarm.sections.thematics.fragments.recap;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.RepeatOnLifecycleKt;
import arrow.core.Either;
import arrow.core.EitherKt;
import arrow.core.NonFatalOrThrowKt;
import arrow.core.None;
import arrow.core.Option;
import arrow.core.OptionKt;
import arrow.core.Some;
import arrow.core.raise.DefaultRaise;
import arrow.core.raise.Raise;
import arrow.core.raise.RaiseCancellationException;
import arrow.core.raise.RaiseKt;
import com.moneyfarm.R;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.portfolio.ModelPortfolioEntity;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.thematics.flow.ThematicState;
import com.moneyfarm.sections.thematics.flow.ThematicsFlowViewModel;
import com.moneyfarm.sections.thematics.fragments.recap.interactors.GetPastPerformanceDataUseCase;
import com.moneyfarm.ui.HeaderSimple;
import com.moneyfarm.ui.portfolio.PortfolioDetailedPastPerformanceView;
import com.moneyfarm.ui.portfolio.uimodels.PerformanceHistory;
import com.salesforce.marketingcloud.push.g;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: ThematicsPastPerfDetailFragment.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.thematics.fragments.recap.ThematicsPastPerfDetailFragment$onViewCreated$1", f = "ThematicsPastPerfDetailFragment.kt", i = {}, l = {46}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
final class ThematicsPastPerfDetailFragment$onViewCreated$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ ThematicsPastPerfDetailFragment this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThematicsPastPerfDetailFragment$onViewCreated$1(ThematicsPastPerfDetailFragment thematicsPastPerfDetailFragment, Continuation<? super ThematicsPastPerfDetailFragment$onViewCreated$1> continuation) {
        super(2, continuation);
        this.this$0 = thematicsPastPerfDetailFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ThematicsPastPerfDetailFragment$onViewCreated$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ThematicsPastPerfDetailFragment$onViewCreated$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ThematicsPastPerfDetailFragment.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @DebugMetadata(c = "com.moneyfarm.sections.thematics.fragments.recap.ThematicsPastPerfDetailFragment$onViewCreated$1$1", f = "ThematicsPastPerfDetailFragment.kt", i = {}, l = {47}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.moneyfarm.sections.thematics.fragments.recap.ThematicsPastPerfDetailFragment$onViewCreated$1$1, reason: invalid class name */
    /* loaded from: classes11.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ ThematicsPastPerfDetailFragment this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(ThematicsPastPerfDetailFragment thematicsPastPerfDetailFragment, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = thematicsPastPerfDetailFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: ThematicsPastPerfDetailFragment.kt */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "state", "Lcom/moneyfarm/sections/thematics/flow/ThematicState;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        @DebugMetadata(c = "com.moneyfarm.sections.thematics.fragments.recap.ThematicsPastPerfDetailFragment$onViewCreated$1$1$1", f = "ThematicsPastPerfDetailFragment.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {56}, m = "invokeSuspend", n = {"state", "raise$iv$iv$iv", "$this$invokeSuspend_u24lambda_u242", "$this$flatMap$iv", g.h, "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-ThematicsPastPerfDetailFragment$onViewCreated$1$1$1$1", "$i$f$flatMap", "$i$a$-flatMap-ThematicsPastPerfDetailFragment$onViewCreated$1$1$1$1$2"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5"})
        /* renamed from: com.moneyfarm.sections.thematics.fragments.recap.ThematicsPastPerfDetailFragment$onViewCreated$1$1$1, reason: invalid class name and collision with other inner class name */
        /* loaded from: classes11.dex */
        public static final class C03171 extends SuspendLambda implements Function2<ThematicState, Continuation<? super Unit>, Object> {
            int I$0;
            int I$1;
            int I$2;
            int I$3;
            int I$4;
            int I$5;
            /* synthetic */ Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            Object L$5;
            int label;
            final /* synthetic */ ThematicsPastPerfDetailFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C03171(ThematicsPastPerfDetailFragment thematicsPastPerfDetailFragment, Continuation<? super C03171> continuation) {
                super(2, continuation);
                this.this$0 = thematicsPastPerfDetailFragment;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C03171 c03171 = new C03171(this.this$0, continuation);
                c03171.L$0 = obj;
                return c03171;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(ThematicState thematicState, Continuation<? super Unit> continuation) {
                return ((C03171) create(thematicState, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:12:0x013f  */
            /* JADX WARN: Removed duplicated region for block: B:16:0x0235  */
            /* JADX WARN: Type inference failed for: r0v33, types: [arrow.core.raise.Raise] */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) {
                DefaultRaise defaultRaise;
                DefaultRaise defaultRaise2;
                Either right;
                GetPastPerformanceDataUseCase getPastPerformanceDataUseCase;
                Object execute2;
                Either left;
                ThematicsFlowViewModel thematicFlowViewModel;
                ThematicState thematicState = (ThematicState) this.L$0;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    HeaderSimple.setSubtitle$default(this.this$0.getBinding().pastPerfDetailsTitle, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17413getThematicsPagePortfolioRecapPerformancePastTitleJxLJQgU(), new MfSParam[0]), 0, 2, null);
                    this.this$0.getBinding().pastPerfDetailsTitle.setPaddingRes(Boxing.boxInt(R.dimen.CommonMargin16), Boxing.boxInt(R.dimen.CommonMargin16), Boxing.boxInt(R.dimen.CommonMargin16), Boxing.boxInt(R.dimen.CommonMargin16));
                    ThematicsPastPerfDetailFragment thematicsPastPerfDetailFragment = this.this$0;
                    DefaultRaise defaultRaise3 = new DefaultRaise(false);
                    try {
                        defaultRaise2 = defaultRaise3;
                        Option option = OptionKt.toOption(thematicState.getPortfolioModel());
                        if (option instanceof None) {
                            right = EitherKt.left(new Either.Left(MfErrorEntity.EmptyError.INSTANCE));
                        } else if (option instanceof Some) {
                            right = EitherKt.right(((Some) option).getValue());
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                    } catch (RaiseCancellationException e) {
                        e = e;
                        defaultRaise = defaultRaise3;
                        defaultRaise.complete();
                        left = new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise));
                        ThematicsPastPerfDetailFragment thematicsPastPerfDetailFragment2 = this.this$0;
                        if (!(left instanceof Either.Right)) {
                        }
                        return Unit.INSTANCE;
                    } catch (Throwable th) {
                        th = th;
                        defaultRaise = defaultRaise3;
                        defaultRaise.complete();
                        throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                    }
                    if (right instanceof Either.Right) {
                        ModelPortfolioEntity modelPortfolioEntity = (ModelPortfolioEntity) ((Either.Right) right).getValue();
                        getPastPerformanceDataUseCase = thematicsPastPerfDetailFragment.getGetPastPerformanceDataUseCase();
                        List<ModelPortfolioEntity.HistoricalPerformance> historicalPerformance = modelPortfolioEntity.getHistoricalPerformance();
                        this.L$0 = SpillingKt.nullOutSpilledVariable(thematicState);
                        this.L$1 = defaultRaise3;
                        this.L$2 = SpillingKt.nullOutSpilledVariable(defaultRaise2);
                        this.L$3 = SpillingKt.nullOutSpilledVariable(right);
                        this.L$4 = SpillingKt.nullOutSpilledVariable(modelPortfolioEntity);
                        this.L$5 = defaultRaise2;
                        this.I$0 = 0;
                        this.I$1 = 0;
                        this.I$2 = 0;
                        this.I$3 = 0;
                        this.I$4 = 0;
                        this.I$5 = 0;
                        this.label = 1;
                        execute2 = getPastPerformanceDataUseCase.execute2(historicalPerformance, (Continuation<? super Either<? extends MfErrorEntity, GetPastPerformanceDataUseCase.Result>>) this);
                        if (execute2 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        defaultRaise = defaultRaise3;
                    } else {
                        if (right instanceof Either.Left) {
                            defaultRaise = defaultRaise3;
                            GetPastPerformanceDataUseCase.Result result = (GetPastPerformanceDataUseCase.Result) defaultRaise2.bind(right);
                            defaultRaise.complete();
                            left = new Either.Right(result);
                            ThematicsPastPerfDetailFragment thematicsPastPerfDetailFragment22 = this.this$0;
                            if (!(left instanceof Either.Right)) {
                                GetPastPerformanceDataUseCase.Result result2 = (GetPastPerformanceDataUseCase.Result) ((Either.Right) left).getValue();
                                PortfolioDetailedPastPerformanceView portfolioDetailedPastPerformanceView = thematicsPastPerfDetailFragment22.getBinding().pastPerfDetails;
                                List<PerformanceHistory> history = result2.getHistory();
                                String m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17403x35eabe68(), new MfSParam[0]);
                                String m12700smithersCeaDx_A2 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17409x30593bcc(), new MfSParam[0]);
                                String m12700smithersCeaDx_A3 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17404xa79ab2c1(), new MfSParam((MfSParam.Key) MfSParam.Key.Year.INSTANCE, result2.getBestYearPerformance().getFirst().intValue()));
                                double doubleValue = result2.getBestYearPerformance().getSecond().doubleValue();
                                String m12700smithersCeaDx_A4 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17411x5f93a564(), new MfSParam((MfSParam.Key) MfSParam.Key.Year.INSTANCE, result2.getWorstYearPerformance().getFirst().intValue()));
                                double doubleValue2 = result2.getWorstYearPerformance().getSecond().doubleValue();
                                String m12700smithersCeaDx_A5 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17405x59554088(), new MfSParam[0]);
                                String m12700smithersCeaDx_A6 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17406x6e9a7f9b(), new MfSParam[0]);
                                String m12700smithersCeaDx_A7 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17407x25348e09(), new MfSParam[0]);
                                String m12700smithersCeaDx_A8 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17408xee3a074f(), new MfSParam[0]);
                                FragmentManager childFragmentManager = thematicsPastPerfDetailFragment22.getChildFragmentManager();
                                Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
                                portfolioDetailedPastPerformanceView.setup(history, m12700smithersCeaDx_A3, Boxing.boxDouble(doubleValue), m12700smithersCeaDx_A4, Boxing.boxDouble(doubleValue2), m12700smithersCeaDx_A2, m12700smithersCeaDx_A, m12700smithersCeaDx_A5, m12700smithersCeaDx_A7, m12700smithersCeaDx_A8, m12700smithersCeaDx_A6, childFragmentManager);
                            } else if (left instanceof Either.Left) {
                                ((Either.Left) left).getValue();
                                thematicFlowViewModel = thematicsPastPerfDetailFragment22.getThematicFlowViewModel();
                                thematicFlowViewModel.goBack();
                            } else {
                                throw new NoWhenBranchMatchedException();
                            }
                            return Unit.INSTANCE;
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ?? r0 = (Raise) this.L$5;
                    defaultRaise = (DefaultRaise) this.L$1;
                    try {
                        ResultKt.throwOnFailure(obj);
                        defaultRaise2 = r0;
                        execute2 = obj;
                    } catch (RaiseCancellationException e2) {
                        e = e2;
                        defaultRaise.complete();
                        left = new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise));
                        ThematicsPastPerfDetailFragment thematicsPastPerfDetailFragment222 = this.this$0;
                        if (!(left instanceof Either.Right)) {
                        }
                        return Unit.INSTANCE;
                    } catch (Throwable th2) {
                        th = th2;
                        defaultRaise.complete();
                        throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                    }
                }
                right = (Either) execute2;
                GetPastPerformanceDataUseCase.Result result3 = (GetPastPerformanceDataUseCase.Result) defaultRaise2.bind(right);
                defaultRaise.complete();
                left = new Either.Right(result3);
                ThematicsPastPerfDetailFragment thematicsPastPerfDetailFragment2222 = this.this$0;
                if (!(left instanceof Either.Right)) {
                }
                return Unit.INSTANCE;
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ThematicsFlowViewModel thematicFlowViewModel;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                thematicFlowViewModel = this.this$0.getThematicFlowViewModel();
                this.label = 1;
                if (FlowKt.collectLatest(thematicFlowViewModel.getFlowState(), new C03171(this.this$0, null), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (RepeatOnLifecycleKt.repeatOnLifecycle(this.this$0, Lifecycle.State.CREATED, new AnonymousClass1(this.this$0, null), this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
