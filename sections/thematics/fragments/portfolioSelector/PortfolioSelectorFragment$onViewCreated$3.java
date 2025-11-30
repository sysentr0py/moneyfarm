package com.moneyfarm.sections.thematics.fragments.portfolioSelector;

import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.RepeatOnLifecycleKt;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.sections.thematics.fragments.portfolioSelector.models.PortfolioSelectorModel;
import com.moneyfarm.ui.FullScreenErrorState;
import com.moneyfarm.ui.HeaderSimpleMarkdown;
import com.moneyfarm.ui.InfoSmallCard;
import com.salesforce.marketingcloud.push.g;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: PortfolioSelectorFragment.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.thematics.fragments.portfolioSelector.PortfolioSelectorFragment$onViewCreated$3", f = "PortfolioSelectorFragment.kt", i = {}, l = {102}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
final class PortfolioSelectorFragment$onViewCreated$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ PortfolioSelectorFragment this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PortfolioSelectorFragment$onViewCreated$3(PortfolioSelectorFragment portfolioSelectorFragment, Continuation<? super PortfolioSelectorFragment$onViewCreated$3> continuation) {
        super(2, continuation);
        this.this$0 = portfolioSelectorFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PortfolioSelectorFragment$onViewCreated$3(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PortfolioSelectorFragment$onViewCreated$3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PortfolioSelectorFragment.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @DebugMetadata(c = "com.moneyfarm.sections.thematics.fragments.portfolioSelector.PortfolioSelectorFragment$onViewCreated$3$1", f = "PortfolioSelectorFragment.kt", i = {}, l = {103}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.moneyfarm.sections.thematics.fragments.portfolioSelector.PortfolioSelectorFragment$onViewCreated$3$1, reason: invalid class name */
    /* loaded from: classes11.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ PortfolioSelectorFragment this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(PortfolioSelectorFragment portfolioSelectorFragment, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = portfolioSelectorFragment;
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
        /* compiled from: PortfolioSelectorFragment.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0012\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003H\n"}, d2 = {"<anonymous>", "", g.h, "Lcom/moneyfarm/domain/entities/LiveDataResult;", "", "Lcom/moneyfarm/sections/thematics/fragments/portfolioSelector/models/PortfolioSelectorModel;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        @DebugMetadata(c = "com.moneyfarm.sections.thematics.fragments.portfolioSelector.PortfolioSelectorFragment$onViewCreated$3$1$1", f = "PortfolioSelectorFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.moneyfarm.sections.thematics.fragments.portfolioSelector.PortfolioSelectorFragment$onViewCreated$3$1$1, reason: invalid class name and collision with other inner class name */
        /* loaded from: classes11.dex */
        public static final class C03141 extends SuspendLambda implements Function2<LiveDataResult<List<? extends PortfolioSelectorModel>>, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ PortfolioSelectorFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C03141(PortfolioSelectorFragment portfolioSelectorFragment, Continuation<? super C03141> continuation) {
                super(2, continuation);
                this.this$0 = portfolioSelectorFragment;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C03141 c03141 = new C03141(this.this$0, continuation);
                c03141.L$0 = obj;
                return c03141;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(LiveDataResult<List<PortfolioSelectorModel>> liveDataResult, Continuation<? super Unit> continuation) {
                return ((C03141) create(liveDataResult, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(LiveDataResult<List<? extends PortfolioSelectorModel>> liveDataResult, Continuation<? super Unit> continuation) {
                return invoke2((LiveDataResult<List<PortfolioSelectorModel>>) liveDataResult, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                PortfolioSelectorAdapter portfolioSelectorAdapter;
                LiveDataResult liveDataResult = (LiveDataResult) this.L$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                if (liveDataResult instanceof LiveDataResult.Success) {
                    this.this$0.showLoading(false);
                    ViewPager2 pager = this.this$0.getBinding().pager;
                    Intrinsics.checkNotNullExpressionValue(pager, "pager");
                    pager.setVisibility(0);
                    TabLayout pagerIndicator = this.this$0.getBinding().pagerIndicator;
                    Intrinsics.checkNotNullExpressionValue(pagerIndicator, "pagerIndicator");
                    LiveDataResult.Success success = (LiveDataResult.Success) liveDataResult;
                    pagerIndicator.setVisibility(((List) success.getData()).size() > 1 ? 0 : 8);
                    portfolioSelectorAdapter = this.this$0.portfolioSelectorAdapter;
                    portfolioSelectorAdapter.updatePortfolios((List) success.getData());
                    FullScreenErrorState errorState = this.this$0.getBinding().errorState;
                    Intrinsics.checkNotNullExpressionValue(errorState, "errorState");
                    errorState.setVisibility(8);
                    HeaderSimpleMarkdown header = this.this$0.getBinding().header;
                    Intrinsics.checkNotNullExpressionValue(header, "header");
                    header.setVisibility(0);
                    if (((List) success.getData()).isEmpty()) {
                        InfoSmallCard createAnotherPortfofolioCard = this.this$0.getBinding().createAnotherPortfofolioCard;
                        Intrinsics.checkNotNullExpressionValue(createAnotherPortfofolioCard, "createAnotherPortfofolioCard");
                        createAnotherPortfofolioCard.setVisibility(8);
                        CardView root = this.this$0.getBinding().createPortfolioCard.getRoot();
                        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
                        root.setVisibility(0);
                    } else {
                        InfoSmallCard createAnotherPortfofolioCard2 = this.this$0.getBinding().createAnotherPortfofolioCard;
                        Intrinsics.checkNotNullExpressionValue(createAnotherPortfofolioCard2, "createAnotherPortfofolioCard");
                        createAnotherPortfofolioCard2.setVisibility(0);
                        CardView root2 = this.this$0.getBinding().createPortfolioCard.getRoot();
                        Intrinsics.checkNotNullExpressionValue(root2, "getRoot(...)");
                        root2.setVisibility(8);
                    }
                } else if (liveDataResult instanceof LiveDataResult.Loading) {
                    ViewPager2 pager2 = this.this$0.getBinding().pager;
                    Intrinsics.checkNotNullExpressionValue(pager2, "pager");
                    pager2.setVisibility(8);
                    TabLayout pagerIndicator2 = this.this$0.getBinding().pagerIndicator;
                    Intrinsics.checkNotNullExpressionValue(pagerIndicator2, "pagerIndicator");
                    pagerIndicator2.setVisibility(8);
                    this.this$0.showLoading(((LiveDataResult.Loading) liveDataResult).getLoading());
                    FullScreenErrorState errorState2 = this.this$0.getBinding().errorState;
                    Intrinsics.checkNotNullExpressionValue(errorState2, "errorState");
                    errorState2.setVisibility(8);
                    HeaderSimpleMarkdown header2 = this.this$0.getBinding().header;
                    Intrinsics.checkNotNullExpressionValue(header2, "header");
                    header2.setVisibility(0);
                    InfoSmallCard createAnotherPortfofolioCard3 = this.this$0.getBinding().createAnotherPortfofolioCard;
                    Intrinsics.checkNotNullExpressionValue(createAnotherPortfofolioCard3, "createAnotherPortfofolioCard");
                    createAnotherPortfofolioCard3.setVisibility(8);
                    CardView root3 = this.this$0.getBinding().createPortfolioCard.getRoot();
                    Intrinsics.checkNotNullExpressionValue(root3, "getRoot(...)");
                    root3.setVisibility(8);
                } else {
                    if (!(liveDataResult instanceof LiveDataResult.Failure) && !(liveDataResult instanceof LiveDataResult.ErrorException)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    ViewPager2 pager3 = this.this$0.getBinding().pager;
                    Intrinsics.checkNotNullExpressionValue(pager3, "pager");
                    pager3.setVisibility(8);
                    TabLayout pagerIndicator3 = this.this$0.getBinding().pagerIndicator;
                    Intrinsics.checkNotNullExpressionValue(pagerIndicator3, "pagerIndicator");
                    pagerIndicator3.setVisibility(8);
                    this.this$0.showLoading(false);
                    HeaderSimpleMarkdown header3 = this.this$0.getBinding().header;
                    Intrinsics.checkNotNullExpressionValue(header3, "header");
                    header3.setVisibility(8);
                    FullScreenErrorState errorState3 = this.this$0.getBinding().errorState;
                    Intrinsics.checkNotNullExpressionValue(errorState3, "errorState");
                    errorState3.setVisibility(0);
                    InfoSmallCard createAnotherPortfofolioCard4 = this.this$0.getBinding().createAnotherPortfofolioCard;
                    Intrinsics.checkNotNullExpressionValue(createAnotherPortfofolioCard4, "createAnotherPortfofolioCard");
                    createAnotherPortfofolioCard4.setVisibility(8);
                    CardView root4 = this.this$0.getBinding().createPortfolioCard.getRoot();
                    Intrinsics.checkNotNullExpressionValue(root4, "getRoot(...)");
                    root4.setVisibility(8);
                }
                return Unit.INSTANCE;
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            PortfolioSelectorViewModel mViewModel;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                mViewModel = this.this$0.getMViewModel();
                this.label = 1;
                if (FlowKt.collectLatest(mViewModel.getPortfoliosFlow(), new C03141(this.this$0, null), this) == coroutine_suspended) {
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
            if (RepeatOnLifecycleKt.repeatOnLifecycle(this.this$0, Lifecycle.State.RESUMED, new AnonymousClass1(this.this$0, null), this) == coroutine_suspended) {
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
