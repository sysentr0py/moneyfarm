package com.moneyfarm.sections.productintro.detail;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ViewModelKt;
import arrow.core.Either;
import com.adjust.sdk.Constants;
import com.moneyfarm.MfViewModel;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.core.interactors.thematics.ThematicThresholdUseCase;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.portfolio.PortfolioApplicationEntity;
import com.moneyfarm.domain.entities.product.ProductEntity;
import com.moneyfarm.ds.components.InfoBar;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.productintro.ProductIntroType;
import com.moneyfarm.ui.models.NotificationUiModel;
import io.sentry.protocol.Request;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: ProductIntroDetailViewModel.kt */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u001c2\u00020\u0001:\u0002\u001b\u001cB'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u000e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016J\b\u0010\u0017\u001a\u00020\u0018H\u0002J\u000e\u0010\u0019\u001a\u00020\u0018H\u0082@¢\u0006\u0002\u0010\u001aR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001d"}, d2 = {"Lcom/moneyfarm/sections/productintro/detail/ProductIntroDetailViewModel;", "Lcom/moneyfarm/MfViewModel;", "userDataSource", "Lcom/moneyfarm/domain/datasource/UserDataSource;", Constants.ADJUST_PREINSTALL_CONTENT_URI_PATH, "Lcom/moneyfarm/core/facilities/tracking/Trackers;", "appRouter", "Lcom/moneyfarm/ds/delegators/AppRouter;", "thematicThresholdUseCase", "Lcom/moneyfarm/core/interactors/thematics/ThematicThresholdUseCase;", "<init>", "(Lcom/moneyfarm/domain/datasource/UserDataSource;Lcom/moneyfarm/core/facilities/tracking/Trackers;Lcom/moneyfarm/ds/delegators/AppRouter;Lcom/moneyfarm/core/interactors/thematics/ThematicThresholdUseCase;)V", "mProductIntroFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/moneyfarm/sections/productintro/detail/ProductIntroDetailViewModel$ProductIntro;", "productIntroFlow", "Lkotlinx/coroutines/flow/StateFlow;", "getProductIntroFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "renderInfo", "", "productIntroType", "Lcom/moneyfarm/sections/productintro/ProductIntroType;", "getDiscoverGsCTA", "Lcom/moneyfarm/sections/productintro/detail/ProductIntroDetailViewModel$ProductIntro$Action;", "getCreateGsCTA", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ProductIntro", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ProductIntroDetailViewModel extends MfViewModel {
    public static final int THEMATIC_MIN_RISK_LEVEL = 3;
    private final AppRouter appRouter;
    private final MutableStateFlow<ProductIntro> mProductIntroFlow;
    private final StateFlow<ProductIntro> productIntroFlow;
    private final ThematicThresholdUseCase thematicThresholdUseCase;
    private final Trackers trackers;
    private final UserDataSource userDataSource;
    public static final int $stable = 8;

    public ProductIntroDetailViewModel(UserDataSource userDataSource, Trackers trackers, AppRouter appRouter, ThematicThresholdUseCase thematicThresholdUseCase) {
        Intrinsics.checkNotNullParameter(userDataSource, "userDataSource");
        Intrinsics.checkNotNullParameter(trackers, "trackers");
        Intrinsics.checkNotNullParameter(appRouter, "appRouter");
        Intrinsics.checkNotNullParameter(thematicThresholdUseCase, "thematicThresholdUseCase");
        this.userDataSource = userDataSource;
        this.trackers = trackers;
        this.appRouter = appRouter;
        this.thematicThresholdUseCase = thematicThresholdUseCase;
        MutableStateFlow<ProductIntro> MutableStateFlow = StateFlowKt.MutableStateFlow(null);
        this.mProductIntroFlow = MutableStateFlow;
        this.productIntroFlow = FlowKt.asStateFlow(MutableStateFlow);
    }

    public final StateFlow<ProductIntro> getProductIntroFlow() {
        return this.productIntroFlow;
    }

    public final void renderInfo(ProductIntroType productIntroType) {
        Intrinsics.checkNotNullParameter(productIntroType, "productIntroType");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new ProductIntroDetailViewModel$renderInfo$1(this, productIntroType, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ProductIntro.Action getDiscoverGsCTA() {
        return new ProductIntro.Action(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16259getProductIntroAdviceExecutionGoldmanIncomeCtaDiscoverJxLJQgU(), new MfSParam[0]), new View.OnClickListener() { // from class: com.moneyfarm.sections.productintro.detail.ProductIntroDetailViewModel$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ProductIntroDetailViewModel.getDiscoverGsCTA$lambda$0(ProductIntroDetailViewModel.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getDiscoverGsCTA$lambda$0(ProductIntroDetailViewModel productIntroDetailViewModel, View view) {
        AppRouter.navigateTo$default(productIntroDetailViewModel.appRouter, view.getContext(), new AppRoute.RouteToDiscoverGSProduct(null), false, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getCreateGsCTA(Continuation<? super ProductIntro.Action> continuation) {
        ProductIntroDetailViewModel$getCreateGsCTA$1 productIntroDetailViewModel$getCreateGsCTA$1;
        int i;
        List list;
        PortfolioApplicationEntity portfolioApplicationEntity;
        final String applicationId;
        if (continuation instanceof ProductIntroDetailViewModel$getCreateGsCTA$1) {
            productIntroDetailViewModel$getCreateGsCTA$1 = (ProductIntroDetailViewModel$getCreateGsCTA$1) continuation;
            if ((productIntroDetailViewModel$getCreateGsCTA$1.label & Integer.MIN_VALUE) != 0) {
                productIntroDetailViewModel$getCreateGsCTA$1.label -= Integer.MIN_VALUE;
                Object obj = productIntroDetailViewModel$getCreateGsCTA$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = productIntroDetailViewModel$getCreateGsCTA$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    UserDataSource userDataSource = this.userDataSource;
                    List<? extends ProductEntity> listOf = CollectionsKt.listOf(ProductEntity.GiaAdviceAndExecution);
                    productIntroDetailViewModel$getCreateGsCTA$1.label = 1;
                    obj = userDataSource.getActivePortfolioApplications(listOf, productIntroDetailViewModel$getCreateGsCTA$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                list = (List) ((Either) obj).getOrNull();
                if (list == null && (portfolioApplicationEntity = (PortfolioApplicationEntity) CollectionsKt.firstOrNull(list)) != null && (applicationId = portfolioApplicationEntity.getApplicationId()) != null) {
                    return new ProductIntro.Action(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16257x303578b5(), new MfSParam[0]), new View.OnClickListener() { // from class: com.moneyfarm.sections.productintro.detail.ProductIntroDetailViewModel$$ExternalSyntheticLambda0
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            ProductIntroDetailViewModel.getCreateGsCTA$lambda$2$lambda$1(ProductIntroDetailViewModel.this, applicationId, view);
                        }
                    });
                }
                return new ProductIntro.Action(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16258getProductIntroAdviceExecutionGoldmanIncomeCtaCreateJxLJQgU(), new MfSParam[0]), new View.OnClickListener() { // from class: com.moneyfarm.sections.productintro.detail.ProductIntroDetailViewModel$$ExternalSyntheticLambda1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ProductIntroDetailViewModel.getCreateGsCTA$lambda$3(ProductIntroDetailViewModel.this, view);
                    }
                });
            }
        }
        productIntroDetailViewModel$getCreateGsCTA$1 = new ProductIntroDetailViewModel$getCreateGsCTA$1(this, continuation);
        Object obj2 = productIntroDetailViewModel$getCreateGsCTA$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = productIntroDetailViewModel$getCreateGsCTA$1.label;
        if (i != 0) {
        }
        list = (List) ((Either) obj2).getOrNull();
        if (list == null) {
        }
        return new ProductIntro.Action(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16258getProductIntroAdviceExecutionGoldmanIncomeCtaCreateJxLJQgU(), new MfSParam[0]), new View.OnClickListener() { // from class: com.moneyfarm.sections.productintro.detail.ProductIntroDetailViewModel$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ProductIntroDetailViewModel.getCreateGsCTA$lambda$3(ProductIntroDetailViewModel.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getCreateGsCTA$lambda$2$lambda$1(ProductIntroDetailViewModel productIntroDetailViewModel, String str, View view) {
        AppRouter.navigateTo$default(productIntroDetailViewModel.appRouter, view.getContext(), new AppRoute.RouteToOnBoardingCallback("?applicationId=" + str), false, 4, null);
        productIntroDetailViewModel.getMActivityEventLiveEvent().postValue(MfViewModel.ActivityEvent.FinishActivity.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getCreateGsCTA$lambda$3(ProductIntroDetailViewModel productIntroDetailViewModel, View view) {
        AppRouter.navigateTo$default(productIntroDetailViewModel.appRouter, view.getContext(), new AppRoute.RouteToNewProductIntroPage(com.moneyfarm.sections.newproductintro.ProductIntroType.GIA_ADVICE_AND_EXECUTION, null, null, null, 14, null), false, 4, null);
    }

    /* compiled from: ProductIntroDetailViewModel.kt */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001:\u0003567Bg\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\tHÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eHÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0011HÆ\u0003J}\u0010/\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÆ\u0001J\u0013\u00100\u001a\u0002012\b\u00102\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00103\u001a\u00020\tHÖ\u0001J\t\u00104\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0016R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0016R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b$\u0010#¨\u00068"}, d2 = {"Lcom/moneyfarm/sections/productintro/detail/ProductIntroDetailViewModel$ProductIntro;", "", "toolbarTitle", "", "infoBar", "Lcom/moneyfarm/sections/productintro/detail/ProductIntroDetailViewModel$ProductIntro$InfoBarData;", "headingTitle", "headingMarkdown", "headingIcon", "", "headingEsgText", "headingNotification", "Lcom/moneyfarm/ui/models/NotificationUiModel;", "infoItems", "", "Lcom/moneyfarm/sections/productintro/detail/ProductIntroDetailViewModel$ProductIntro$InfoItem;", "actionPrimary", "Lcom/moneyfarm/sections/productintro/detail/ProductIntroDetailViewModel$ProductIntro$Action;", "actionSecondary", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/sections/productintro/detail/ProductIntroDetailViewModel$ProductIntro$InfoBarData;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Lcom/moneyfarm/ui/models/NotificationUiModel;Ljava/util/List;Lcom/moneyfarm/sections/productintro/detail/ProductIntroDetailViewModel$ProductIntro$Action;Lcom/moneyfarm/sections/productintro/detail/ProductIntroDetailViewModel$ProductIntro$Action;)V", "getToolbarTitle", "()Ljava/lang/String;", "getInfoBar", "()Lcom/moneyfarm/sections/productintro/detail/ProductIntroDetailViewModel$ProductIntro$InfoBarData;", "getHeadingTitle", "getHeadingMarkdown", "getHeadingIcon", "()I", "getHeadingEsgText", "getHeadingNotification", "()Lcom/moneyfarm/ui/models/NotificationUiModel;", "getInfoItems", "()Ljava/util/List;", "getActionPrimary", "()Lcom/moneyfarm/sections/productintro/detail/ProductIntroDetailViewModel$ProductIntro$Action;", "getActionSecondary", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "Action", "InfoBarData", "InfoItem", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class ProductIntro {
        public static final int $stable = 8;
        private final Action actionPrimary;
        private final Action actionSecondary;
        private final String headingEsgText;
        private final int headingIcon;
        private final String headingMarkdown;
        private final NotificationUiModel headingNotification;
        private final String headingTitle;
        private final InfoBarData infoBar;
        private final List<InfoItem> infoItems;
        private final String toolbarTitle;

        public static /* synthetic */ ProductIntro copy$default(ProductIntro productIntro, String str, InfoBarData infoBarData, String str2, String str3, int i, String str4, NotificationUiModel notificationUiModel, List list, Action action, Action action2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = productIntro.toolbarTitle;
            }
            if ((i2 & 2) != 0) {
                infoBarData = productIntro.infoBar;
            }
            if ((i2 & 4) != 0) {
                str2 = productIntro.headingTitle;
            }
            if ((i2 & 8) != 0) {
                str3 = productIntro.headingMarkdown;
            }
            if ((i2 & 16) != 0) {
                i = productIntro.headingIcon;
            }
            if ((i2 & 32) != 0) {
                str4 = productIntro.headingEsgText;
            }
            if ((i2 & 64) != 0) {
                notificationUiModel = productIntro.headingNotification;
            }
            if ((i2 & 128) != 0) {
                list = productIntro.infoItems;
            }
            if ((i2 & 256) != 0) {
                action = productIntro.actionPrimary;
            }
            if ((i2 & 512) != 0) {
                action2 = productIntro.actionSecondary;
            }
            Action action3 = action;
            Action action4 = action2;
            NotificationUiModel notificationUiModel2 = notificationUiModel;
            List list2 = list;
            int i3 = i;
            String str5 = str4;
            return productIntro.copy(str, infoBarData, str2, str3, i3, str5, notificationUiModel2, list2, action3, action4);
        }

        /* renamed from: component1, reason: from getter */
        public final String getToolbarTitle() {
            return this.toolbarTitle;
        }

        /* renamed from: component10, reason: from getter */
        public final Action getActionSecondary() {
            return this.actionSecondary;
        }

        /* renamed from: component2, reason: from getter */
        public final InfoBarData getInfoBar() {
            return this.infoBar;
        }

        /* renamed from: component3, reason: from getter */
        public final String getHeadingTitle() {
            return this.headingTitle;
        }

        /* renamed from: component4, reason: from getter */
        public final String getHeadingMarkdown() {
            return this.headingMarkdown;
        }

        /* renamed from: component5, reason: from getter */
        public final int getHeadingIcon() {
            return this.headingIcon;
        }

        /* renamed from: component6, reason: from getter */
        public final String getHeadingEsgText() {
            return this.headingEsgText;
        }

        /* renamed from: component7, reason: from getter */
        public final NotificationUiModel getHeadingNotification() {
            return this.headingNotification;
        }

        public final List<InfoItem> component8() {
            return this.infoItems;
        }

        /* renamed from: component9, reason: from getter */
        public final Action getActionPrimary() {
            return this.actionPrimary;
        }

        public final ProductIntro copy(String toolbarTitle, InfoBarData infoBar, String headingTitle, String headingMarkdown, int headingIcon, String headingEsgText, NotificationUiModel headingNotification, List<InfoItem> infoItems, Action actionPrimary, Action actionSecondary) {
            Intrinsics.checkNotNullParameter(toolbarTitle, "toolbarTitle");
            Intrinsics.checkNotNullParameter(headingTitle, "headingTitle");
            Intrinsics.checkNotNullParameter(headingMarkdown, "headingMarkdown");
            Intrinsics.checkNotNullParameter(infoItems, "infoItems");
            return new ProductIntro(toolbarTitle, infoBar, headingTitle, headingMarkdown, headingIcon, headingEsgText, headingNotification, infoItems, actionPrimary, actionSecondary);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ProductIntro)) {
                return false;
            }
            ProductIntro productIntro = (ProductIntro) other;
            return Intrinsics.areEqual(this.toolbarTitle, productIntro.toolbarTitle) && Intrinsics.areEqual(this.infoBar, productIntro.infoBar) && Intrinsics.areEqual(this.headingTitle, productIntro.headingTitle) && Intrinsics.areEqual(this.headingMarkdown, productIntro.headingMarkdown) && this.headingIcon == productIntro.headingIcon && Intrinsics.areEqual(this.headingEsgText, productIntro.headingEsgText) && Intrinsics.areEqual(this.headingNotification, productIntro.headingNotification) && Intrinsics.areEqual(this.infoItems, productIntro.infoItems) && Intrinsics.areEqual(this.actionPrimary, productIntro.actionPrimary) && Intrinsics.areEqual(this.actionSecondary, productIntro.actionSecondary);
        }

        public int hashCode() {
            int hashCode = this.toolbarTitle.hashCode() * 31;
            InfoBarData infoBarData = this.infoBar;
            int hashCode2 = (((((((hashCode + (infoBarData == null ? 0 : infoBarData.hashCode())) * 31) + this.headingTitle.hashCode()) * 31) + this.headingMarkdown.hashCode()) * 31) + Integer.hashCode(this.headingIcon)) * 31;
            String str = this.headingEsgText;
            int hashCode3 = (hashCode2 + (str == null ? 0 : str.hashCode())) * 31;
            NotificationUiModel notificationUiModel = this.headingNotification;
            int hashCode4 = (((hashCode3 + (notificationUiModel == null ? 0 : notificationUiModel.hashCode())) * 31) + this.infoItems.hashCode()) * 31;
            Action action = this.actionPrimary;
            int hashCode5 = (hashCode4 + (action == null ? 0 : action.hashCode())) * 31;
            Action action2 = this.actionSecondary;
            return hashCode5 + (action2 != null ? action2.hashCode() : 0);
        }

        public String toString() {
            return "ProductIntro(toolbarTitle=" + this.toolbarTitle + ", infoBar=" + this.infoBar + ", headingTitle=" + this.headingTitle + ", headingMarkdown=" + this.headingMarkdown + ", headingIcon=" + this.headingIcon + ", headingEsgText=" + this.headingEsgText + ", headingNotification=" + this.headingNotification + ", infoItems=" + this.infoItems + ", actionPrimary=" + this.actionPrimary + ", actionSecondary=" + this.actionSecondary + ")";
        }

        public ProductIntro(String toolbarTitle, InfoBarData infoBarData, String headingTitle, String headingMarkdown, int i, String str, NotificationUiModel notificationUiModel, List<InfoItem> infoItems, Action action, Action action2) {
            Intrinsics.checkNotNullParameter(toolbarTitle, "toolbarTitle");
            Intrinsics.checkNotNullParameter(headingTitle, "headingTitle");
            Intrinsics.checkNotNullParameter(headingMarkdown, "headingMarkdown");
            Intrinsics.checkNotNullParameter(infoItems, "infoItems");
            this.toolbarTitle = toolbarTitle;
            this.infoBar = infoBarData;
            this.headingTitle = headingTitle;
            this.headingMarkdown = headingMarkdown;
            this.headingIcon = i;
            this.headingEsgText = str;
            this.headingNotification = notificationUiModel;
            this.infoItems = infoItems;
            this.actionPrimary = action;
            this.actionSecondary = action2;
        }

        public final String getToolbarTitle() {
            return this.toolbarTitle;
        }

        public final InfoBarData getInfoBar() {
            return this.infoBar;
        }

        public final String getHeadingTitle() {
            return this.headingTitle;
        }

        public final String getHeadingMarkdown() {
            return this.headingMarkdown;
        }

        public final int getHeadingIcon() {
            return this.headingIcon;
        }

        public final String getHeadingEsgText() {
            return this.headingEsgText;
        }

        public final NotificationUiModel getHeadingNotification() {
            return this.headingNotification;
        }

        public final List<InfoItem> getInfoItems() {
            return this.infoItems;
        }

        public final Action getActionPrimary() {
            return this.actionPrimary;
        }

        public final Action getActionSecondary() {
            return this.actionSecondary;
        }

        /* compiled from: ProductIntroDetailViewModel.kt */
        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/moneyfarm/sections/productintro/detail/ProductIntroDetailViewModel$ProductIntro$Action;", "", "title", "", "onClickListener", "Landroid/view/View$OnClickListener;", "<init>", "(Ljava/lang/String;Landroid/view/View$OnClickListener;)V", "getTitle", "()Ljava/lang/String;", "getOnClickListener", "()Landroid/view/View$OnClickListener;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class Action {
            public static final int $stable = 8;
            private final View.OnClickListener onClickListener;
            private final String title;

            public static /* synthetic */ Action copy$default(Action action, String str, View.OnClickListener onClickListener, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = action.title;
                }
                if ((i & 2) != 0) {
                    onClickListener = action.onClickListener;
                }
                return action.copy(str, onClickListener);
            }

            /* renamed from: component1, reason: from getter */
            public final String getTitle() {
                return this.title;
            }

            /* renamed from: component2, reason: from getter */
            public final View.OnClickListener getOnClickListener() {
                return this.onClickListener;
            }

            public final Action copy(String title, View.OnClickListener onClickListener) {
                Intrinsics.checkNotNullParameter(title, "title");
                Intrinsics.checkNotNullParameter(onClickListener, "onClickListener");
                return new Action(title, onClickListener);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Action)) {
                    return false;
                }
                Action action = (Action) other;
                return Intrinsics.areEqual(this.title, action.title) && Intrinsics.areEqual(this.onClickListener, action.onClickListener);
            }

            public int hashCode() {
                return (this.title.hashCode() * 31) + this.onClickListener.hashCode();
            }

            public String toString() {
                return "Action(title=" + this.title + ", onClickListener=" + this.onClickListener + ")";
            }

            public Action(String title, View.OnClickListener onClickListener) {
                Intrinsics.checkNotNullParameter(title, "title");
                Intrinsics.checkNotNullParameter(onClickListener, "onClickListener");
                this.title = title;
                this.onClickListener = onClickListener;
            }

            public final View.OnClickListener getOnClickListener() {
                return this.onClickListener;
            }

            public final String getTitle() {
                return this.title;
            }
        }

        /* compiled from: ProductIntroDetailViewModel.kt */
        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/moneyfarm/sections/productintro/detail/ProductIntroDetailViewModel$ProductIntro$InfoBarData;", "", "text", "", "style", "Lcom/moneyfarm/ds/components/InfoBar$Style;", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/ds/components/InfoBar$Style;)V", "getText", "()Ljava/lang/String;", "getStyle", "()Lcom/moneyfarm/ds/components/InfoBar$Style;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class InfoBarData {
            public static final int $stable = 0;
            private final InfoBar.Style style;
            private final String text;

            public static /* synthetic */ InfoBarData copy$default(InfoBarData infoBarData, String str, InfoBar.Style style, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = infoBarData.text;
                }
                if ((i & 2) != 0) {
                    style = infoBarData.style;
                }
                return infoBarData.copy(str, style);
            }

            /* renamed from: component1, reason: from getter */
            public final String getText() {
                return this.text;
            }

            /* renamed from: component2, reason: from getter */
            public final InfoBar.Style getStyle() {
                return this.style;
            }

            public final InfoBarData copy(String text, InfoBar.Style style) {
                Intrinsics.checkNotNullParameter(text, "text");
                Intrinsics.checkNotNullParameter(style, "style");
                return new InfoBarData(text, style);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof InfoBarData)) {
                    return false;
                }
                InfoBarData infoBarData = (InfoBarData) other;
                return Intrinsics.areEqual(this.text, infoBarData.text) && this.style == infoBarData.style;
            }

            public int hashCode() {
                return (this.text.hashCode() * 31) + this.style.hashCode();
            }

            public String toString() {
                return "InfoBarData(text=" + this.text + ", style=" + this.style + ")";
            }

            public InfoBarData(String text, InfoBar.Style style) {
                Intrinsics.checkNotNullParameter(text, "text");
                Intrinsics.checkNotNullParameter(style, "style");
                this.text = text;
                this.style = style;
            }

            public final InfoBar.Style getStyle() {
                return this.style;
            }

            public final String getText() {
                return this.text;
            }
        }

        /* compiled from: ProductIntroDetailViewModel.kt */
        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\rJ.\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0013J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/moneyfarm/sections/productintro/detail/ProductIntroDetailViewModel$ProductIntro$InfoItem;", "", "title", "", "markdown", "illustrationRes", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "getTitle", "()Ljava/lang/String;", "getMarkdown", "getIllustrationRes", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Lcom/moneyfarm/sections/productintro/detail/ProductIntroDetailViewModel$ProductIntro$InfoItem;", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class InfoItem {
            public static final int $stable = 0;
            private final Integer illustrationRes;
            private final String markdown;
            private final String title;

            public static /* synthetic */ InfoItem copy$default(InfoItem infoItem, String str, String str2, Integer num, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = infoItem.title;
                }
                if ((i & 2) != 0) {
                    str2 = infoItem.markdown;
                }
                if ((i & 4) != 0) {
                    num = infoItem.illustrationRes;
                }
                return infoItem.copy(str, str2, num);
            }

            /* renamed from: component1, reason: from getter */
            public final String getTitle() {
                return this.title;
            }

            /* renamed from: component2, reason: from getter */
            public final String getMarkdown() {
                return this.markdown;
            }

            /* renamed from: component3, reason: from getter */
            public final Integer getIllustrationRes() {
                return this.illustrationRes;
            }

            public final InfoItem copy(String title, String markdown, Integer illustrationRes) {
                Intrinsics.checkNotNullParameter(title, "title");
                Intrinsics.checkNotNullParameter(markdown, "markdown");
                return new InfoItem(title, markdown, illustrationRes);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof InfoItem)) {
                    return false;
                }
                InfoItem infoItem = (InfoItem) other;
                return Intrinsics.areEqual(this.title, infoItem.title) && Intrinsics.areEqual(this.markdown, infoItem.markdown) && Intrinsics.areEqual(this.illustrationRes, infoItem.illustrationRes);
            }

            public int hashCode() {
                int hashCode = ((this.title.hashCode() * 31) + this.markdown.hashCode()) * 31;
                Integer num = this.illustrationRes;
                return hashCode + (num == null ? 0 : num.hashCode());
            }

            public String toString() {
                return "InfoItem(title=" + this.title + ", markdown=" + this.markdown + ", illustrationRes=" + this.illustrationRes + ")";
            }

            public InfoItem(String title, String markdown, Integer num) {
                Intrinsics.checkNotNullParameter(title, "title");
                Intrinsics.checkNotNullParameter(markdown, "markdown");
                this.title = title;
                this.markdown = markdown;
                this.illustrationRes = num;
            }

            public /* synthetic */ InfoItem(String str, String str2, Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, str2, (i & 4) != 0 ? null : num);
            }

            public final Integer getIllustrationRes() {
                return this.illustrationRes;
            }

            public final String getMarkdown() {
                return this.markdown;
            }

            public final String getTitle() {
                return this.title;
            }
        }
    }
}
