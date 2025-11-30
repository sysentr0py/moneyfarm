package com.moneyfarm.sections.dashboard.shared.models;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.firebase.perf.util.Constants;
import com.moneyfarm.domain.entities.product.ProductEntity;
import com.moneyfarm.ds.IconInterface;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import com.moneyfarm.ui.models.UiModelCta;
import com.moneyfarm.ui.viewholder.ViewHolderState;
import io.sentry.SentryBaseEvent;
import io.sentry.protocol.Request;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PortfolioApplicationRow.kt */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b5\n\u0002\u0010\u0000\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002:\u0002]^Bó\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\u0018\u0010\u0010\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u00120\u0011\u0012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u0011\u0012\u0006\u0010\u0017\u001a\u00020\u0018\u0012\u0006\u0010\u0019\u001a\u00020\u001a\u0012\u0016\b\u0002\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001c\u0012\u000e\b\u0002\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0 \u0012\u000e\b\u0002\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\u0011\u0012\b\b\u0002\u0010#\u001a\u00020$\u0012\u0014\u0010%\u001a\u0010\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001c\u0012\b\b\u0002\u0010&\u001a\u00020$¢\u0006\u0004\b'\u0010(J\t\u0010D\u001a\u00020\u0004HÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010G\u001a\u00020\u0006HÆ\u0003J\t\u0010H\u001a\u00020\u0006HÆ\u0003J\t\u0010I\u001a\u00020\u0006HÆ\u0003J\u000b\u0010J\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010K\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010L\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u001b\u0010M\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u00120\u0011HÆ\u0003J\u000f\u0010N\u001a\b\u0012\u0004\u0012\u00020\u00160\u0011HÆ\u0003J\t\u0010O\u001a\u00020\u0018HÆ\u0003J\t\u0010P\u001a\u00020\u001aHÆ\u0003J\u0017\u0010Q\u001a\u0010\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001cHÆ\u0003J\u000f\u0010R\u001a\b\u0012\u0004\u0012\u00020\u001e0 HÆ\u0003J\u000f\u0010S\u001a\b\u0012\u0004\u0012\u00020\"0\u0011HÆ\u0003J\t\u0010T\u001a\u00020$HÆ\u0003J\u0017\u0010U\u001a\u0010\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001cHÆ\u0003J\t\u0010V\u001a\u00020$HÆ\u0003J\u0091\u0002\u0010W\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u001a\b\u0002\u0010\u0010\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u00120\u00112\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u00112\b\b\u0002\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u001a2\u0016\b\u0002\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001c2\u000e\b\u0002\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0 2\u000e\b\u0002\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\u00112\b\b\u0002\u0010#\u001a\u00020$2\u0016\b\u0002\u0010%\u001a\u0010\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001c2\b\b\u0002\u0010&\u001a\u00020$HÆ\u0001J\u0013\u0010X\u001a\u00020$2\b\u0010Y\u001a\u0004\u0018\u00010ZHÖ\u0003J\t\u0010[\u001a\u00020\u0014HÖ\u0001J\t\u0010\\\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b-\u0010,R\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b.\u0010,R\u0011\u0010\t\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b/\u0010,R\u0011\u0010\n\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b0\u0010,R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b1\u00102R\u0013\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b3\u00102R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b4\u00105R#\u0010\u0010\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u00120\u0011¢\u0006\b\n\u0000\u001a\u0004\b6\u00107R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u0011¢\u0006\b\n\u0000\u001a\u0004\b8\u00107R\u0011\u0010\u0017\u001a\u00020\u0018¢\u0006\b\n\u0000\u001a\u0004\b9\u0010:R\u0011\u0010\u0019\u001a\u00020\u001a¢\u0006\b\n\u0000\u001a\u0004\b;\u0010<R\u001f\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001c¢\u0006\b\n\u0000\u001a\u0004\b=\u0010>R\u0017\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0 ¢\u0006\b\n\u0000\u001a\u0004\b?\u0010@R\u0017\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\u0011¢\u0006\b\n\u0000\u001a\u0004\bA\u00107R\u0011\u0010#\u001a\u00020$¢\u0006\b\n\u0000\u001a\u0004\b#\u0010BR\u001f\u0010%\u001a\u0010\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001c¢\u0006\b\n\u0000\u001a\u0004\bC\u0010>R\u0011\u0010&\u001a\u00020$¢\u0006\b\n\u0000\u001a\u0004\b&\u0010B¨\u0006_"}, d2 = {"Lcom/moneyfarm/sections/dashboard/shared/models/PortfolioApplicationRow;", "Lcom/moneyfarm/sections/dashboard/shared/models/AbsDashboardViewHolderModel;", "Ljava/io/Serializable;", "applicationType", "Lcom/moneyfarm/sections/dashboard/shared/models/PortfolioApplicationRow$Type;", "portfolioApplicationId", "", LifeInsurancePortfolioApplicationRoute.LIFE_INSURANCE_ID, "investmentStrategy", "applicationInfo", "applicationName", "primaryCta", "Lcom/moneyfarm/ui/models/UiModelCta;", "secondaryCta", "ctaDelete", "Lcom/moneyfarm/sections/dashboard/shared/models/UiModelLinkSimpleCta;", "icons", "", "Lkotlin/Pair;", "Lcom/moneyfarm/ds/IconInterface;", "", "notifications", "Lcom/moneyfarm/sections/dashboard/shared/models/UiModelNotification;", "product", "Lcom/moneyfarm/domain/entities/product/ProductEntity;", "viewHolderState", "Lcom/moneyfarm/ui/viewholder/ViewHolderState;", "onCardClick", "Lkotlin/Function1;", "Landroid/view/View;", "", "retryCallback", "Lkotlin/Function0;", SentryBaseEvent.JsonKeys.BREADCRUMBS, "Lcom/moneyfarm/sections/dashboard/shared/models/PortfolioApplicationRow$Breadcrumb;", "isBreadcrumbExpanded", "", "updateExpandableStatus", Constants.ENABLE_DISABLE, "<init>", "(Lcom/moneyfarm/sections/dashboard/shared/models/PortfolioApplicationRow$Type;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/ui/models/UiModelCta;Lcom/moneyfarm/ui/models/UiModelCta;Lcom/moneyfarm/sections/dashboard/shared/models/UiModelLinkSimpleCta;Ljava/util/List;Ljava/util/List;Lcom/moneyfarm/domain/entities/product/ProductEntity;Lcom/moneyfarm/ui/viewholder/ViewHolderState;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Ljava/util/List;ZLkotlin/jvm/functions/Function1;Z)V", "getApplicationType", "()Lcom/moneyfarm/sections/dashboard/shared/models/PortfolioApplicationRow$Type;", "getPortfolioApplicationId", "()Ljava/lang/String;", "getLifeInsuranceId", "getInvestmentStrategy", "getApplicationInfo", "getApplicationName", "getPrimaryCta", "()Lcom/moneyfarm/ui/models/UiModelCta;", "getSecondaryCta", "getCtaDelete", "()Lcom/moneyfarm/sections/dashboard/shared/models/UiModelLinkSimpleCta;", "getIcons", "()Ljava/util/List;", "getNotifications", "getProduct", "()Lcom/moneyfarm/domain/entities/product/ProductEntity;", "getViewHolderState", "()Lcom/moneyfarm/ui/viewholder/ViewHolderState;", "getOnCardClick", "()Lkotlin/jvm/functions/Function1;", "getRetryCallback", "()Lkotlin/jvm/functions/Function0;", "getBreadcrumbs", "()Z", "getUpdateExpandableStatus", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "copy", "equals", Request.JsonKeys.OTHER, "", "hashCode", "toString", "Type", "Breadcrumb", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* data */ class PortfolioApplicationRow extends AbsDashboardViewHolderModel implements Serializable {
    public static final int $stable = 8;
    private final String applicationInfo;
    private final String applicationName;
    private final Type applicationType;
    private final List<Breadcrumb> breadcrumbs;
    private final UiModelLinkSimpleCta ctaDelete;
    private final List<Pair<IconInterface, Integer>> icons;
    private final String investmentStrategy;
    private final boolean isBreadcrumbExpanded;
    private final boolean isEnabled;
    private final String lifeInsuranceId;
    private final List<UiModelNotification> notifications;
    private final Function1<View, Unit> onCardClick;
    private final String portfolioApplicationId;
    private final UiModelCta primaryCta;
    private final ProductEntity product;
    private final Function0<Unit> retryCallback;
    private final UiModelCta secondaryCta;
    private final Function1<Boolean, Unit> updateExpandableStatus;
    private final ViewHolderState viewHolderState;

    public static /* synthetic */ PortfolioApplicationRow copy$default(PortfolioApplicationRow portfolioApplicationRow, Type type, String str, String str2, String str3, String str4, String str5, UiModelCta uiModelCta, UiModelCta uiModelCta2, UiModelLinkSimpleCta uiModelLinkSimpleCta, List list, List list2, ProductEntity productEntity, ViewHolderState viewHolderState, Function1 function1, Function0 function0, List list3, boolean z, Function1 function12, boolean z2, int i, Object obj) {
        boolean z3;
        Function1 function13;
        Type type2 = (i & 1) != 0 ? portfolioApplicationRow.applicationType : type;
        String str6 = (i & 2) != 0 ? portfolioApplicationRow.portfolioApplicationId : str;
        String str7 = (i & 4) != 0 ? portfolioApplicationRow.lifeInsuranceId : str2;
        String str8 = (i & 8) != 0 ? portfolioApplicationRow.investmentStrategy : str3;
        String str9 = (i & 16) != 0 ? portfolioApplicationRow.applicationInfo : str4;
        String str10 = (i & 32) != 0 ? portfolioApplicationRow.applicationName : str5;
        UiModelCta uiModelCta3 = (i & 64) != 0 ? portfolioApplicationRow.primaryCta : uiModelCta;
        UiModelCta uiModelCta4 = (i & 128) != 0 ? portfolioApplicationRow.secondaryCta : uiModelCta2;
        UiModelLinkSimpleCta uiModelLinkSimpleCta2 = (i & 256) != 0 ? portfolioApplicationRow.ctaDelete : uiModelLinkSimpleCta;
        List list4 = (i & 512) != 0 ? portfolioApplicationRow.icons : list;
        List list5 = (i & 1024) != 0 ? portfolioApplicationRow.notifications : list2;
        ProductEntity productEntity2 = (i & 2048) != 0 ? portfolioApplicationRow.product : productEntity;
        ViewHolderState viewHolderState2 = (i & 4096) != 0 ? portfolioApplicationRow.viewHolderState : viewHolderState;
        Function1 function14 = (i & 8192) != 0 ? portfolioApplicationRow.onCardClick : function1;
        Type type3 = type2;
        Function0 function02 = (i & 16384) != 0 ? portfolioApplicationRow.retryCallback : function0;
        List list6 = (i & 32768) != 0 ? portfolioApplicationRow.breadcrumbs : list3;
        boolean z4 = (i & 65536) != 0 ? portfolioApplicationRow.isBreadcrumbExpanded : z;
        Function1 function15 = (i & 131072) != 0 ? portfolioApplicationRow.updateExpandableStatus : function12;
        if ((i & 262144) != 0) {
            function13 = function15;
            z3 = portfolioApplicationRow.isEnabled;
        } else {
            z3 = z2;
            function13 = function15;
        }
        return portfolioApplicationRow.copy(type3, str6, str7, str8, str9, str10, uiModelCta3, uiModelCta4, uiModelLinkSimpleCta2, list4, list5, productEntity2, viewHolderState2, function14, function02, list6, z4, function13, z3);
    }

    /* renamed from: component1, reason: from getter */
    public final Type getApplicationType() {
        return this.applicationType;
    }

    public final List<Pair<IconInterface, Integer>> component10() {
        return this.icons;
    }

    public final List<UiModelNotification> component11() {
        return this.notifications;
    }

    /* renamed from: component12, reason: from getter */
    public final ProductEntity getProduct() {
        return this.product;
    }

    /* renamed from: component13, reason: from getter */
    public final ViewHolderState getViewHolderState() {
        return this.viewHolderState;
    }

    public final Function1<View, Unit> component14() {
        return this.onCardClick;
    }

    public final Function0<Unit> component15() {
        return this.retryCallback;
    }

    public final List<Breadcrumb> component16() {
        return this.breadcrumbs;
    }

    /* renamed from: component17, reason: from getter */
    public final boolean getIsBreadcrumbExpanded() {
        return this.isBreadcrumbExpanded;
    }

    public final Function1<Boolean, Unit> component18() {
        return this.updateExpandableStatus;
    }

    /* renamed from: component19, reason: from getter */
    public final boolean getIsEnabled() {
        return this.isEnabled;
    }

    /* renamed from: component2, reason: from getter */
    public final String getPortfolioApplicationId() {
        return this.portfolioApplicationId;
    }

    /* renamed from: component3, reason: from getter */
    public final String getLifeInsuranceId() {
        return this.lifeInsuranceId;
    }

    /* renamed from: component4, reason: from getter */
    public final String getInvestmentStrategy() {
        return this.investmentStrategy;
    }

    /* renamed from: component5, reason: from getter */
    public final String getApplicationInfo() {
        return this.applicationInfo;
    }

    /* renamed from: component6, reason: from getter */
    public final String getApplicationName() {
        return this.applicationName;
    }

    /* renamed from: component7, reason: from getter */
    public final UiModelCta getPrimaryCta() {
        return this.primaryCta;
    }

    /* renamed from: component8, reason: from getter */
    public final UiModelCta getSecondaryCta() {
        return this.secondaryCta;
    }

    /* renamed from: component9, reason: from getter */
    public final UiModelLinkSimpleCta getCtaDelete() {
        return this.ctaDelete;
    }

    public final PortfolioApplicationRow copy(Type applicationType, String portfolioApplicationId, String lifeInsuranceId, String investmentStrategy, String applicationInfo, String applicationName, UiModelCta primaryCta, UiModelCta secondaryCta, UiModelLinkSimpleCta ctaDelete, List<? extends Pair<? extends IconInterface, Integer>> icons, List<UiModelNotification> notifications, ProductEntity product, ViewHolderState viewHolderState, Function1<? super View, Unit> onCardClick, Function0<Unit> retryCallback, List<Breadcrumb> breadcrumbs, boolean isBreadcrumbExpanded, Function1<? super Boolean, Unit> updateExpandableStatus, boolean isEnabled) {
        Intrinsics.checkNotNullParameter(applicationType, "applicationType");
        Intrinsics.checkNotNullParameter(investmentStrategy, "investmentStrategy");
        Intrinsics.checkNotNullParameter(applicationInfo, "applicationInfo");
        Intrinsics.checkNotNullParameter(applicationName, "applicationName");
        Intrinsics.checkNotNullParameter(icons, "icons");
        Intrinsics.checkNotNullParameter(notifications, "notifications");
        Intrinsics.checkNotNullParameter(product, "product");
        Intrinsics.checkNotNullParameter(viewHolderState, "viewHolderState");
        Intrinsics.checkNotNullParameter(retryCallback, "retryCallback");
        Intrinsics.checkNotNullParameter(breadcrumbs, "breadcrumbs");
        return new PortfolioApplicationRow(applicationType, portfolioApplicationId, lifeInsuranceId, investmentStrategy, applicationInfo, applicationName, primaryCta, secondaryCta, ctaDelete, icons, notifications, product, viewHolderState, onCardClick, retryCallback, breadcrumbs, isBreadcrumbExpanded, updateExpandableStatus, isEnabled);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PortfolioApplicationRow)) {
            return false;
        }
        PortfolioApplicationRow portfolioApplicationRow = (PortfolioApplicationRow) other;
        return this.applicationType == portfolioApplicationRow.applicationType && Intrinsics.areEqual(this.portfolioApplicationId, portfolioApplicationRow.portfolioApplicationId) && Intrinsics.areEqual(this.lifeInsuranceId, portfolioApplicationRow.lifeInsuranceId) && Intrinsics.areEqual(this.investmentStrategy, portfolioApplicationRow.investmentStrategy) && Intrinsics.areEqual(this.applicationInfo, portfolioApplicationRow.applicationInfo) && Intrinsics.areEqual(this.applicationName, portfolioApplicationRow.applicationName) && Intrinsics.areEqual(this.primaryCta, portfolioApplicationRow.primaryCta) && Intrinsics.areEqual(this.secondaryCta, portfolioApplicationRow.secondaryCta) && Intrinsics.areEqual(this.ctaDelete, portfolioApplicationRow.ctaDelete) && Intrinsics.areEqual(this.icons, portfolioApplicationRow.icons) && Intrinsics.areEqual(this.notifications, portfolioApplicationRow.notifications) && this.product == portfolioApplicationRow.product && this.viewHolderState == portfolioApplicationRow.viewHolderState && Intrinsics.areEqual(this.onCardClick, portfolioApplicationRow.onCardClick) && Intrinsics.areEqual(this.retryCallback, portfolioApplicationRow.retryCallback) && Intrinsics.areEqual(this.breadcrumbs, portfolioApplicationRow.breadcrumbs) && this.isBreadcrumbExpanded == portfolioApplicationRow.isBreadcrumbExpanded && Intrinsics.areEqual(this.updateExpandableStatus, portfolioApplicationRow.updateExpandableStatus) && this.isEnabled == portfolioApplicationRow.isEnabled;
    }

    public int hashCode() {
        int hashCode = this.applicationType.hashCode() * 31;
        String str = this.portfolioApplicationId;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.lifeInsuranceId;
        int hashCode3 = (((((((hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.investmentStrategy.hashCode()) * 31) + this.applicationInfo.hashCode()) * 31) + this.applicationName.hashCode()) * 31;
        UiModelCta uiModelCta = this.primaryCta;
        int hashCode4 = (hashCode3 + (uiModelCta == null ? 0 : uiModelCta.hashCode())) * 31;
        UiModelCta uiModelCta2 = this.secondaryCta;
        int hashCode5 = (hashCode4 + (uiModelCta2 == null ? 0 : uiModelCta2.hashCode())) * 31;
        UiModelLinkSimpleCta uiModelLinkSimpleCta = this.ctaDelete;
        int hashCode6 = (((((((((hashCode5 + (uiModelLinkSimpleCta == null ? 0 : uiModelLinkSimpleCta.hashCode())) * 31) + this.icons.hashCode()) * 31) + this.notifications.hashCode()) * 31) + this.product.hashCode()) * 31) + this.viewHolderState.hashCode()) * 31;
        Function1<View, Unit> function1 = this.onCardClick;
        int hashCode7 = (((((((hashCode6 + (function1 == null ? 0 : function1.hashCode())) * 31) + this.retryCallback.hashCode()) * 31) + this.breadcrumbs.hashCode()) * 31) + Boolean.hashCode(this.isBreadcrumbExpanded)) * 31;
        Function1<Boolean, Unit> function12 = this.updateExpandableStatus;
        return ((hashCode7 + (function12 != null ? function12.hashCode() : 0)) * 31) + Boolean.hashCode(this.isEnabled);
    }

    public String toString() {
        return "PortfolioApplicationRow(applicationType=" + this.applicationType + ", portfolioApplicationId=" + this.portfolioApplicationId + ", lifeInsuranceId=" + this.lifeInsuranceId + ", investmentStrategy=" + this.investmentStrategy + ", applicationInfo=" + this.applicationInfo + ", applicationName=" + this.applicationName + ", primaryCta=" + this.primaryCta + ", secondaryCta=" + this.secondaryCta + ", ctaDelete=" + this.ctaDelete + ", icons=" + this.icons + ", notifications=" + this.notifications + ", product=" + this.product + ", viewHolderState=" + this.viewHolderState + ", onCardClick=" + this.onCardClick + ", retryCallback=" + this.retryCallback + ", breadcrumbs=" + this.breadcrumbs + ", isBreadcrumbExpanded=" + this.isBreadcrumbExpanded + ", updateExpandableStatus=" + this.updateExpandableStatus + ", isEnabled=" + this.isEnabled + ")";
    }

    public final Type getApplicationType() {
        return this.applicationType;
    }

    public final String getPortfolioApplicationId() {
        return this.portfolioApplicationId;
    }

    public final String getLifeInsuranceId() {
        return this.lifeInsuranceId;
    }

    public final String getInvestmentStrategy() {
        return this.investmentStrategy;
    }

    public final String getApplicationInfo() {
        return this.applicationInfo;
    }

    public final String getApplicationName() {
        return this.applicationName;
    }

    public final UiModelCta getPrimaryCta() {
        return this.primaryCta;
    }

    public final UiModelCta getSecondaryCta() {
        return this.secondaryCta;
    }

    public final UiModelLinkSimpleCta getCtaDelete() {
        return this.ctaDelete;
    }

    public final List<Pair<IconInterface, Integer>> getIcons() {
        return this.icons;
    }

    public final List<UiModelNotification> getNotifications() {
        return this.notifications;
    }

    public final ProductEntity getProduct() {
        return this.product;
    }

    public final ViewHolderState getViewHolderState() {
        return this.viewHolderState;
    }

    public final Function1<View, Unit> getOnCardClick() {
        return this.onCardClick;
    }

    public /* synthetic */ PortfolioApplicationRow(Type type, String str, String str2, String str3, String str4, String str5, UiModelCta uiModelCta, UiModelCta uiModelCta2, UiModelLinkSimpleCta uiModelLinkSimpleCta, List list, List list2, ProductEntity productEntity, ViewHolderState viewHolderState, Function1 function1, Function0 function0, List list3, boolean z, Function1 function12, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(type, str, str2, str3, str4, str5, uiModelCta, uiModelCta2, uiModelLinkSimpleCta, list, list2, productEntity, viewHolderState, (i & 8192) != 0 ? null : function1, (i & 16384) != 0 ? new Function0() { // from class: com.moneyfarm.sections.dashboard.shared.models.PortfolioApplicationRow$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit unit;
                unit = Unit.INSTANCE;
                return unit;
            }
        } : function0, (32768 & i) != 0 ? CollectionsKt.emptyList() : list3, (65536 & i) != 0 ? false : z, function12, (i & 262144) != 0 ? true : z2);
    }

    public final Function0<Unit> getRetryCallback() {
        return this.retryCallback;
    }

    public final List<Breadcrumb> getBreadcrumbs() {
        return this.breadcrumbs;
    }

    public final boolean isBreadcrumbExpanded() {
        return this.isBreadcrumbExpanded;
    }

    public final Function1<Boolean, Unit> getUpdateExpandableStatus() {
        return this.updateExpandableStatus;
    }

    public final boolean isEnabled() {
        return this.isEnabled;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PortfolioApplicationRow(Type applicationType, String str, String str2, String investmentStrategy, String applicationInfo, String applicationName, UiModelCta uiModelCta, UiModelCta uiModelCta2, UiModelLinkSimpleCta uiModelLinkSimpleCta, List<? extends Pair<? extends IconInterface, Integer>> icons, List<UiModelNotification> notifications, ProductEntity product, ViewHolderState viewHolderState, Function1<? super View, Unit> function1, Function0<Unit> retryCallback, List<Breadcrumb> breadcrumbs, boolean z, Function1<? super Boolean, Unit> function12, boolean z2) {
        super(viewHolderState, null, 2, null);
        Intrinsics.checkNotNullParameter(applicationType, "applicationType");
        Intrinsics.checkNotNullParameter(investmentStrategy, "investmentStrategy");
        Intrinsics.checkNotNullParameter(applicationInfo, "applicationInfo");
        Intrinsics.checkNotNullParameter(applicationName, "applicationName");
        Intrinsics.checkNotNullParameter(icons, "icons");
        Intrinsics.checkNotNullParameter(notifications, "notifications");
        Intrinsics.checkNotNullParameter(product, "product");
        Intrinsics.checkNotNullParameter(viewHolderState, "viewHolderState");
        Intrinsics.checkNotNullParameter(retryCallback, "retryCallback");
        Intrinsics.checkNotNullParameter(breadcrumbs, "breadcrumbs");
        this.applicationType = applicationType;
        this.portfolioApplicationId = str;
        this.lifeInsuranceId = str2;
        this.investmentStrategy = investmentStrategy;
        this.applicationInfo = applicationInfo;
        this.applicationName = applicationName;
        this.primaryCta = uiModelCta;
        this.secondaryCta = uiModelCta2;
        this.ctaDelete = uiModelLinkSimpleCta;
        this.icons = icons;
        this.notifications = notifications;
        this.product = product;
        this.viewHolderState = viewHolderState;
        this.onCardClick = function1;
        this.retryCallback = retryCallback;
        this.breadcrumbs = breadcrumbs;
        this.isBreadcrumbExpanded = z;
        this.updateExpandableStatus = function12;
        this.isEnabled = z2;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: PortfolioApplicationRow.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/sections/dashboard/shared/models/PortfolioApplicationRow$Type;", "", "<init>", "(Ljava/lang/String;I)V", "PortfolioApplication", "Portfolio", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Type {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Type[] $VALUES;
        public static final Type PortfolioApplication = new Type("PortfolioApplication", 0);
        public static final Type Portfolio = new Type("Portfolio", 1);

        private static final /* synthetic */ Type[] $values() {
            return new Type[]{PortfolioApplication, Portfolio};
        }

        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }

        public static Type valueOf(String str) {
            return (Type) Enum.valueOf(Type.class, str);
        }

        public static Type[] values() {
            return (Type[]) $VALUES.clone();
        }

        static {
            Type[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private Type(String str, int i) {
        }
    }

    /* compiled from: PortfolioApplicationRow.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u001fB3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÆ\u0003J\u0011\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0003J;\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006 "}, d2 = {"Lcom/moneyfarm/sections/dashboard/shared/models/PortfolioApplicationRow$Breadcrumb;", "Ljava/io/Serializable;", "titleKey", "", "subtitleKey", "state", "Lcom/moneyfarm/sections/dashboard/shared/models/PortfolioApplicationRow$Breadcrumb$State;", "onClickBreadcrumb", "Lkotlin/Function0;", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/sections/dashboard/shared/models/PortfolioApplicationRow$Breadcrumb$State;Lkotlin/jvm/functions/Function0;)V", "getTitleKey", "()Ljava/lang/String;", "getSubtitleKey", "getState", "()Lcom/moneyfarm/sections/dashboard/shared/models/PortfolioApplicationRow$Breadcrumb$State;", "getOnClickBreadcrumb", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "component3", "component4", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "State", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class Breadcrumb implements Serializable {
        public static final int $stable = 0;
        private final Function0<Unit> onClickBreadcrumb;
        private final State state;
        private final String subtitleKey;
        private final String titleKey;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Breadcrumb copy$default(Breadcrumb breadcrumb, String str, String str2, State state, Function0 function0, int i, Object obj) {
            if ((i & 1) != 0) {
                str = breadcrumb.titleKey;
            }
            if ((i & 2) != 0) {
                str2 = breadcrumb.subtitleKey;
            }
            if ((i & 4) != 0) {
                state = breadcrumb.state;
            }
            if ((i & 8) != 0) {
                function0 = breadcrumb.onClickBreadcrumb;
            }
            return breadcrumb.copy(str, str2, state, function0);
        }

        /* renamed from: component1, reason: from getter */
        public final String getTitleKey() {
            return this.titleKey;
        }

        /* renamed from: component2, reason: from getter */
        public final String getSubtitleKey() {
            return this.subtitleKey;
        }

        /* renamed from: component3, reason: from getter */
        public final State getState() {
            return this.state;
        }

        public final Function0<Unit> component4() {
            return this.onClickBreadcrumb;
        }

        public final Breadcrumb copy(String titleKey, String subtitleKey, State state, Function0<Unit> onClickBreadcrumb) {
            Intrinsics.checkNotNullParameter(titleKey, "titleKey");
            Intrinsics.checkNotNullParameter(state, "state");
            return new Breadcrumb(titleKey, subtitleKey, state, onClickBreadcrumb);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Breadcrumb)) {
                return false;
            }
            Breadcrumb breadcrumb = (Breadcrumb) other;
            return Intrinsics.areEqual(this.titleKey, breadcrumb.titleKey) && Intrinsics.areEqual(this.subtitleKey, breadcrumb.subtitleKey) && this.state == breadcrumb.state && Intrinsics.areEqual(this.onClickBreadcrumb, breadcrumb.onClickBreadcrumb);
        }

        public int hashCode() {
            int hashCode = this.titleKey.hashCode() * 31;
            String str = this.subtitleKey;
            int hashCode2 = (((hashCode + (str == null ? 0 : str.hashCode())) * 31) + this.state.hashCode()) * 31;
            Function0<Unit> function0 = this.onClickBreadcrumb;
            return hashCode2 + (function0 != null ? function0.hashCode() : 0);
        }

        public String toString() {
            return "Breadcrumb(titleKey=" + this.titleKey + ", subtitleKey=" + this.subtitleKey + ", state=" + this.state + ", onClickBreadcrumb=" + this.onClickBreadcrumb + ")";
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* compiled from: PortfolioApplicationRow.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/sections/dashboard/shared/models/PortfolioApplicationRow$Breadcrumb$State;", "", "<init>", "(Ljava/lang/String;I)V", "Todo", "Progress", "Done", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class State {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ State[] $VALUES;
            public static final State Todo = new State("Todo", 0);
            public static final State Progress = new State("Progress", 1);
            public static final State Done = new State("Done", 2);

            private static final /* synthetic */ State[] $values() {
                return new State[]{Todo, Progress, Done};
            }

            public static EnumEntries<State> getEntries() {
                return $ENTRIES;
            }

            public static State valueOf(String str) {
                return (State) Enum.valueOf(State.class, str);
            }

            public static State[] values() {
                return (State[]) $VALUES.clone();
            }

            static {
                State[] $values = $values();
                $VALUES = $values;
                $ENTRIES = EnumEntriesKt.enumEntries($values);
            }

            private State(String str, int i) {
            }
        }

        public Breadcrumb(String titleKey, String str, State state, Function0<Unit> function0) {
            Intrinsics.checkNotNullParameter(titleKey, "titleKey");
            Intrinsics.checkNotNullParameter(state, "state");
            this.titleKey = titleKey;
            this.subtitleKey = str;
            this.state = state;
            this.onClickBreadcrumb = function0;
        }

        public /* synthetic */ Breadcrumb(String str, String str2, State state, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, state, (i & 8) != 0 ? null : function0);
        }

        public final Function0<Unit> getOnClickBreadcrumb() {
            return this.onClickBreadcrumb;
        }

        public final State getState() {
            return this.state;
        }

        public final String getSubtitleKey() {
            return this.subtitleKey;
        }

        public final String getTitleKey() {
            return this.titleKey;
        }
    }
}
