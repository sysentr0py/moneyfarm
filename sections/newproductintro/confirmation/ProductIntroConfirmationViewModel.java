package com.moneyfarm.sections.newproductintro.confirmation;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ViewModelKt;
import com.adjust.sdk.Constants;
import com.moneyfarm.MfViewModel;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.core.interactors.lifeinsurance.LifeInsuranceApplicationBreadcrumbsUseCase;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.repository.LifeInsuranceRepository;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.components.models.LinkStyle;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.navigation.routing.NavigationFlow;
import com.moneyfarm.sections.dashboard.shared.models.PortfolioApplicationRow;
import com.moneyfarm.sections.dashboard.shared.models.UiModelLinkSimpleCta;
import com.moneyfarm.sections.newproductintro.AbsProductIntroViewModel;
import com.moneyfarm.sections.newproductintro.ProductIntroRoute;
import com.moneyfarm.sections.newproductintro.ProductIntroType;
import com.moneyfarm.ui.BottomSheetContent;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.models.UiModelCta;
import com.salesforce.marketingcloud.UrlHandler;
import io.sentry.protocol.Request;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: ProductIntroConfirmationViewModel.kt */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u000234BO\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(H\u0002J\u0010\u0010)\u001a\u00020&2\u0006\u0010*\u001a\u00020+H\u0002J\u000e\u0010,\u001a\u00020&2\u0006\u0010*\u001a\u00020+J\u0018\u0010-\u001a\u00020&2\u0006\u0010.\u001a\u00020\u00182\u0006\u0010/\u001a\u00020\u0018H\u0002J\u0018\u00100\u001a\u00020&2\u0006\u0010*\u001a\u00020+2\u0006\u00101\u001a\u000202H\u0016R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0019\u001a\u00020\u00188F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u001c\u001a\u00020\u00188F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001bR\u0014\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\"¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$¨\u00065"}, d2 = {"Lcom/moneyfarm/sections/newproductintro/confirmation/ProductIntroConfirmationViewModel;", "Lcom/moneyfarm/sections/newproductintro/AbsProductIntroViewModel;", "arguments", "Landroid/os/Bundle;", "appRouter", "Lcom/moneyfarm/ds/delegators/AppRouter;", "navigationFlow", "Lcom/moneyfarm/navigation/routing/NavigationFlow;", "Lcom/moneyfarm/sections/newproductintro/ProductIntroRoute;", "userDataSource", "Lcom/moneyfarm/domain/datasource/UserDataSource;", Constants.ADJUST_PREINSTALL_CONTENT_URI_PATH, "Lcom/moneyfarm/core/facilities/tracking/Trackers;", "lifeInsuranceRepository", "Lcom/moneyfarm/domain/repository/LifeInsuranceRepository;", "lifeInsuranceApplicationBreadcrumbsUseCase", "Lcom/moneyfarm/core/interactors/lifeinsurance/LifeInsuranceApplicationBreadcrumbsUseCase;", "dataManager", "Lcom/moneyfarm/core/Datamanager;", "<init>", "(Landroid/os/Bundle;Lcom/moneyfarm/ds/delegators/AppRouter;Lcom/moneyfarm/navigation/routing/NavigationFlow;Lcom/moneyfarm/domain/datasource/UserDataSource;Lcom/moneyfarm/core/facilities/tracking/Trackers;Lcom/moneyfarm/domain/repository/LifeInsuranceRepository;Lcom/moneyfarm/core/interactors/lifeinsurance/LifeInsuranceApplicationBreadcrumbsUseCase;Lcom/moneyfarm/core/Datamanager;)V", "productIntroType", "Lcom/moneyfarm/sections/newproductintro/ProductIntroType;", "portfolioName", "", "headingTitle", "getHeadingTitle", "()Ljava/lang/String;", "headingMarkdown", "getHeadingMarkdown", "_productConfirmationFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/moneyfarm/sections/newproductintro/confirmation/ProductIntroConfirmationViewModel$ProductConfirmationData;", "productConfirmationFlow", "Lkotlinx/coroutines/flow/StateFlow;", "getProductConfirmationFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "updateExpandableStatus", "", "expanded", "", "continueFlow", "context", "Landroid/content/Context;", "setupBreadcrumbs", "showTodoBottomSheet", "title", "markdown", "onAction", UrlHandler.ACTION, "Lcom/moneyfarm/ui/models/UiModelCta$Action;", "ProductConfirmationData", "ProductIntroConfirmationAction", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ProductIntroConfirmationViewModel extends AbsProductIntroViewModel {
    public static final int $stable = 8;
    private final MutableStateFlow<ProductConfirmationData> _productConfirmationFlow;
    private final Datamanager dataManager;
    private final LifeInsuranceApplicationBreadcrumbsUseCase lifeInsuranceApplicationBreadcrumbsUseCase;
    private final LifeInsuranceRepository lifeInsuranceRepository;
    private final String portfolioName;
    private final StateFlow<ProductConfirmationData> productConfirmationFlow;
    private final ProductIntroType productIntroType;

    /* compiled from: ProductIntroConfirmationViewModel.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ProductIntroType.values().length];
            try {
                iArr[ProductIntroType.GIA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ProductIntroType.ISA.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ProductIntroType.ISA_CASH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ProductIntroType.JISA.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ProductIntroType.PIP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[ProductIntroType.SIPP.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[ProductIntroType.SIPPv2.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[ProductIntroType.LIFE_INSURANCE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[ProductIntroType.GIA_XO.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[ProductIntroType.ISA_XO.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[ProductIntroType.GIA_ADVICE_AND_EXECUTION.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showTodoBottomSheet$lambda$2(View view) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProductIntroConfirmationViewModel(Bundle bundle, AppRouter appRouter, NavigationFlow<ProductIntroRoute> navigationFlow, UserDataSource userDataSource, Trackers trackers, LifeInsuranceRepository lifeInsuranceRepository, LifeInsuranceApplicationBreadcrumbsUseCase lifeInsuranceApplicationBreadcrumbsUseCase, Datamanager dataManager) {
        super(appRouter, navigationFlow, userDataSource, trackers);
        Object obj;
        Object obj2;
        Intrinsics.checkNotNullParameter(appRouter, "appRouter");
        Intrinsics.checkNotNullParameter(navigationFlow, "navigationFlow");
        Intrinsics.checkNotNullParameter(userDataSource, "userDataSource");
        Intrinsics.checkNotNullParameter(trackers, "trackers");
        Intrinsics.checkNotNullParameter(lifeInsuranceRepository, "lifeInsuranceRepository");
        Intrinsics.checkNotNullParameter(lifeInsuranceApplicationBreadcrumbsUseCase, "lifeInsuranceApplicationBreadcrumbsUseCase");
        Intrinsics.checkNotNullParameter(dataManager, "dataManager");
        this.lifeInsuranceRepository = lifeInsuranceRepository;
        this.lifeInsuranceApplicationBreadcrumbsUseCase = lifeInsuranceApplicationBreadcrumbsUseCase;
        this.dataManager = dataManager;
        if (bundle != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                obj = bundle.getSerializable("productIntroType", ProductIntroType.class);
            } else {
                Object serializable = bundle.getSerializable("productIntroType");
                obj = (Serializable) ((ProductIntroType) (serializable instanceof ProductIntroType ? serializable : null));
            }
            ProductIntroType productIntroType = (ProductIntroType) obj;
            if (productIntroType != null) {
                this.productIntroType = productIntroType;
                String string = bundle.getString("portfolioName");
                if (string == null) {
                    throw new IllegalArgumentException("Required value was null.".toString());
                }
                this.portfolioName = string;
                if (Build.VERSION.SDK_INT >= 33) {
                    obj2 = bundle.getSerializable(ProductIntroRoute.ProductIntroConfirmation.APPLICATION, PortfolioApplicationRow.class);
                } else {
                    Object serializable2 = bundle.getSerializable(ProductIntroRoute.ProductIntroConfirmation.APPLICATION);
                    obj2 = (Serializable) ((PortfolioApplicationRow) (serializable2 instanceof PortfolioApplicationRow ? serializable2 : null));
                }
                PortfolioApplicationRow portfolioApplicationRow = (PortfolioApplicationRow) obj2;
                if (portfolioApplicationRow != null) {
                    MutableStateFlow<ProductConfirmationData> MutableStateFlow = StateFlowKt.MutableStateFlow(new ProductConfirmationData(portfolioApplicationRow, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16278getProductIntroCreationSummaryErrorTitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16277getProductIntroCreationSummaryErrorDescriptionJxLJQgU(), new MfSParam[0]), new UiModelLinkSimpleCta(LinkStyle.Small, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13914getGenericCtaTryAgainJxLJQgU(), new MfSParam[0]), null, new View.OnClickListener() { // from class: com.moneyfarm.sections.newproductintro.confirmation.ProductIntroConfirmationViewModel$$ExternalSyntheticLambda0
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            ProductIntroConfirmationViewModel._productConfirmationFlow$lambda$0(ProductIntroConfirmationViewModel.this, view);
                        }
                    }, 4, null), new UiModelCta(ButtonSimple.Style.Primary.INSTANCE, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13900getGenericCtaContinueJxLJQgU(), new MfSParam[0]), ProductIntroConfirmationAction.ContinueFlow.INSTANCE)));
                    this._productConfirmationFlow = MutableStateFlow;
                    this.productConfirmationFlow = FlowKt.asStateFlow(MutableStateFlow);
                    return;
                }
                throw new IllegalArgumentException("APPLICATION argument cannot be null");
            }
        }
        throw new IllegalArgumentException("PRODUCT_INTRO_TYPE argument cannot be null");
    }

    public final String getHeadingTitle() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16288getProductIntroCreationSummaryTitleJxLJQgU(), new MfSParam(MfSParam.Key.PortfolioName.INSTANCE, this.portfolioName));
    }

    public final String getHeadingMarkdown() {
        String m16280x3aea13f9;
        MfS.Companion companion = MfS.INSTANCE;
        switch (WhenMappings.$EnumSwitchMapping$0[this.productIntroType.ordinal()]) {
            case 1:
                m16280x3aea13f9 = MfSSmithersKey.INSTANCE.m16280x3aea13f9();
                break;
            case 2:
                m16280x3aea13f9 = MfSSmithersKey.INSTANCE.m16281xc5ef2041();
                break;
            case 3:
                m16280x3aea13f9 = MfSSmithersKey.INSTANCE.m16279getProductIntroCreationSummaryISACASHDescriptionJxLJQgU();
                break;
            case 4:
                m16280x3aea13f9 = MfSSmithersKey.INSTANCE.m16282x74c0b9df();
                break;
            case 5:
                m16280x3aea13f9 = MfSSmithersKey.INSTANCE.m16284x88193321();
                break;
            case 6:
                m16280x3aea13f9 = MfSSmithersKey.INSTANCE.m16285x7d2fcc36();
                break;
            case 7:
                m16280x3aea13f9 = MfSSmithersKey.INSTANCE.m16285x7d2fcc36();
                break;
            case 8:
                m16280x3aea13f9 = MfSSmithersKey.INSTANCE.m16283x329e867a();
                break;
            case 9:
                m16280x3aea13f9 = MfSSmithersKey.INSTANCE.m16286x6dfb65();
                break;
            case 10:
                m16280x3aea13f9 = MfSSmithersKey.INSTANCE.m16287x8b7307ad();
                break;
            case 11:
                m16280x3aea13f9 = MfSSmithersKey.INSTANCE.m16276xf0b84c90();
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        return companion.m12700smithersCeaDx_A(m16280x3aea13f9, new MfSParam[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _productConfirmationFlow$lambda$0(ProductIntroConfirmationViewModel productIntroConfirmationViewModel, View view) {
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        productIntroConfirmationViewModel.setupBreadcrumbs(context);
    }

    public final StateFlow<ProductConfirmationData> getProductConfirmationFlow() {
        return this.productConfirmationFlow;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateExpandableStatus(boolean expanded) {
        ProductConfirmationData value;
        ProductConfirmationData productConfirmationData;
        MutableStateFlow<ProductConfirmationData> mutableStateFlow = this._productConfirmationFlow;
        do {
            value = mutableStateFlow.getValue();
            productConfirmationData = value;
        } while (!mutableStateFlow.compareAndSet(value, ProductConfirmationData.copy$default(productConfirmationData, PortfolioApplicationRow.copy$default(productConfirmationData.getApplication(), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, expanded, null, false, 458751, null), null, null, null, null, 30, null)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void continueFlow(Context context) {
        String portfolioApplicationId = this._productConfirmationFlow.getValue().getApplication().getPortfolioApplicationId();
        if (portfolioApplicationId == null) {
            portfolioApplicationId = "";
        }
        continueApplicationFlow(context, this.productIntroType, portfolioApplicationId);
    }

    public final void setupBreadcrumbs(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new ProductIntroConfirmationViewModel$setupBreadcrumbs$1(this, context, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showTodoBottomSheet(String title, String markdown) {
        MfViewModel.BottomSheetCtaUI bottomSheetCtaUI = null;
        int i = 0;
        MfViewModel.BottomSheetUI.Type type = null;
        showBottomSheet(new MfViewModel.BottomSheetUI(title, markdown, new MfViewModel.BottomSheetCtaUI(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13898getGenericCtaCloseJxLJQgU(), new MfSParam[0]), new View.OnClickListener() { // from class: com.moneyfarm.sections.newproductintro.confirmation.ProductIntroConfirmationViewModel$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ProductIntroConfirmationViewModel.showTodoBottomSheet$lambda$2(view);
            }
        }, null, 4, null), bottomSheetCtaUI, i, HugeIcons.INSTANCE.getIcon("information-circle"), BottomSheetContent.Style.Info, type, 136, null));
    }

    @Override // com.moneyfarm.sections.newproductintro.AbsProductIntroViewModel
    public void onAction(Context context, UiModelCta.Action action) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(action, "action");
        if (!(action instanceof ProductIntroConfirmationAction)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (!(((ProductIntroConfirmationAction) action) instanceof ProductIntroConfirmationAction.ContinueFlow)) {
            throw new NoWhenBranchMatchedException();
        }
        continueFlow(context);
    }

    /* compiled from: ProductIntroConfirmationViewModel.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\bHÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\nHÆ\u0003J=\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\""}, d2 = {"Lcom/moneyfarm/sections/newproductintro/confirmation/ProductIntroConfirmationViewModel$ProductConfirmationData;", "", ProductIntroRoute.ProductIntroConfirmation.APPLICATION, "Lcom/moneyfarm/sections/dashboard/shared/models/PortfolioApplicationRow;", "errorTitle", "", "errorText", "errorCta", "Lcom/moneyfarm/sections/dashboard/shared/models/UiModelLinkSimpleCta;", "cta", "Lcom/moneyfarm/ui/models/UiModelCta;", "<init>", "(Lcom/moneyfarm/sections/dashboard/shared/models/PortfolioApplicationRow;Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/sections/dashboard/shared/models/UiModelLinkSimpleCta;Lcom/moneyfarm/ui/models/UiModelCta;)V", "getApplication", "()Lcom/moneyfarm/sections/dashboard/shared/models/PortfolioApplicationRow;", "getErrorTitle", "()Ljava/lang/String;", "getErrorText", "getErrorCta", "()Lcom/moneyfarm/sections/dashboard/shared/models/UiModelLinkSimpleCta;", "getCta", "()Lcom/moneyfarm/ui/models/UiModelCta;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class ProductConfirmationData {
        public static final int $stable = 8;
        private final PortfolioApplicationRow application;
        private final UiModelCta cta;
        private final UiModelLinkSimpleCta errorCta;
        private final String errorText;
        private final String errorTitle;

        public static /* synthetic */ ProductConfirmationData copy$default(ProductConfirmationData productConfirmationData, PortfolioApplicationRow portfolioApplicationRow, String str, String str2, UiModelLinkSimpleCta uiModelLinkSimpleCta, UiModelCta uiModelCta, int i, Object obj) {
            if ((i & 1) != 0) {
                portfolioApplicationRow = productConfirmationData.application;
            }
            if ((i & 2) != 0) {
                str = productConfirmationData.errorTitle;
            }
            if ((i & 4) != 0) {
                str2 = productConfirmationData.errorText;
            }
            if ((i & 8) != 0) {
                uiModelLinkSimpleCta = productConfirmationData.errorCta;
            }
            if ((i & 16) != 0) {
                uiModelCta = productConfirmationData.cta;
            }
            UiModelCta uiModelCta2 = uiModelCta;
            String str3 = str2;
            return productConfirmationData.copy(portfolioApplicationRow, str, str3, uiModelLinkSimpleCta, uiModelCta2);
        }

        /* renamed from: component1, reason: from getter */
        public final PortfolioApplicationRow getApplication() {
            return this.application;
        }

        /* renamed from: component2, reason: from getter */
        public final String getErrorTitle() {
            return this.errorTitle;
        }

        /* renamed from: component3, reason: from getter */
        public final String getErrorText() {
            return this.errorText;
        }

        /* renamed from: component4, reason: from getter */
        public final UiModelLinkSimpleCta getErrorCta() {
            return this.errorCta;
        }

        /* renamed from: component5, reason: from getter */
        public final UiModelCta getCta() {
            return this.cta;
        }

        public final ProductConfirmationData copy(PortfolioApplicationRow application, String errorTitle, String errorText, UiModelLinkSimpleCta errorCta, UiModelCta cta) {
            Intrinsics.checkNotNullParameter(application, "application");
            Intrinsics.checkNotNullParameter(errorTitle, "errorTitle");
            Intrinsics.checkNotNullParameter(errorText, "errorText");
            Intrinsics.checkNotNullParameter(errorCta, "errorCta");
            return new ProductConfirmationData(application, errorTitle, errorText, errorCta, cta);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ProductConfirmationData)) {
                return false;
            }
            ProductConfirmationData productConfirmationData = (ProductConfirmationData) other;
            return Intrinsics.areEqual(this.application, productConfirmationData.application) && Intrinsics.areEqual(this.errorTitle, productConfirmationData.errorTitle) && Intrinsics.areEqual(this.errorText, productConfirmationData.errorText) && Intrinsics.areEqual(this.errorCta, productConfirmationData.errorCta) && Intrinsics.areEqual(this.cta, productConfirmationData.cta);
        }

        public int hashCode() {
            int hashCode = ((((((this.application.hashCode() * 31) + this.errorTitle.hashCode()) * 31) + this.errorText.hashCode()) * 31) + this.errorCta.hashCode()) * 31;
            UiModelCta uiModelCta = this.cta;
            return hashCode + (uiModelCta == null ? 0 : uiModelCta.hashCode());
        }

        public String toString() {
            return "ProductConfirmationData(application=" + this.application + ", errorTitle=" + this.errorTitle + ", errorText=" + this.errorText + ", errorCta=" + this.errorCta + ", cta=" + this.cta + ")";
        }

        public ProductConfirmationData(PortfolioApplicationRow application, String errorTitle, String errorText, UiModelLinkSimpleCta errorCta, UiModelCta uiModelCta) {
            Intrinsics.checkNotNullParameter(application, "application");
            Intrinsics.checkNotNullParameter(errorTitle, "errorTitle");
            Intrinsics.checkNotNullParameter(errorText, "errorText");
            Intrinsics.checkNotNullParameter(errorCta, "errorCta");
            this.application = application;
            this.errorTitle = errorTitle;
            this.errorText = errorText;
            this.errorCta = errorCta;
            this.cta = uiModelCta;
        }

        public /* synthetic */ ProductConfirmationData(PortfolioApplicationRow portfolioApplicationRow, String str, String str2, UiModelLinkSimpleCta uiModelLinkSimpleCta, UiModelCta uiModelCta, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(portfolioApplicationRow, str, str2, uiModelLinkSimpleCta, (i & 16) != 0 ? null : uiModelCta);
        }

        public final PortfolioApplicationRow getApplication() {
            return this.application;
        }

        public final UiModelCta getCta() {
            return this.cta;
        }

        public final UiModelLinkSimpleCta getErrorCta() {
            return this.errorCta;
        }

        public final String getErrorText() {
            return this.errorText;
        }

        public final String getErrorTitle() {
            return this.errorTitle;
        }
    }

    /* compiled from: ProductIntroConfirmationViewModel.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0001\u0002\u0082\u0001\u0001\u0003¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/newproductintro/confirmation/ProductIntroConfirmationViewModel$ProductIntroConfirmationAction;", "Lcom/moneyfarm/ui/models/UiModelCta$Action;", "ContinueFlow", "Lcom/moneyfarm/sections/newproductintro/confirmation/ProductIntroConfirmationViewModel$ProductIntroConfirmationAction$ContinueFlow;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public interface ProductIntroConfirmationAction extends UiModelCta.Action {

        /* compiled from: ProductIntroConfirmationViewModel.kt */
        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0013\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tHÖ\u0003J\t\u0010\n\u001a\u00020\u0005HÖ\u0001J\t\u0010\u000b\u001a\u00020\fHÖ\u0001J\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0005¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/sections/newproductintro/confirmation/ProductIntroConfirmationViewModel$ProductIntroConfirmationAction$ContinueFlow;", "Lcom/moneyfarm/sections/newproductintro/confirmation/ProductIntroConfirmationViewModel$ProductIntroConfirmationAction;", "<init>", "()V", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class ContinueFlow implements ProductIntroConfirmationAction {
            public static final int $stable = 0;
            public static final ContinueFlow INSTANCE = new ContinueFlow();
            public static final Parcelable.Creator<ContinueFlow> CREATOR = new Creator();

            /* compiled from: ProductIntroConfirmationViewModel.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes10.dex */
            public static final class Creator implements Parcelable.Creator<ContinueFlow> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final ContinueFlow createFromParcel(Parcel parcel) {
                    Intrinsics.checkNotNullParameter(parcel, "parcel");
                    parcel.readInt();
                    return ContinueFlow.INSTANCE;
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final ContinueFlow[] newArray(int i) {
                    return new ContinueFlow[i];
                }
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ContinueFlow)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return -670648462;
            }

            public String toString() {
                return "ContinueFlow";
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel dest, int flags) {
                Intrinsics.checkNotNullParameter(dest, "dest");
                dest.writeInt(1);
            }

            private ContinueFlow() {
            }
        }
    }
}
