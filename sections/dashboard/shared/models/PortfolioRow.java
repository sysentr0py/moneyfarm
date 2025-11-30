package com.moneyfarm.sections.dashboard.shared.models;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.PlatformEntity;
import com.moneyfarm.domain.entities.PortfolioConstraintCreation;
import com.moneyfarm.domain.entities.account.AccountProductEntity;
import com.moneyfarm.domain.entities.payment.InvestmentOrdersEntity;
import com.moneyfarm.domain.entities.payment.PaymentEntity;
import com.moneyfarm.domain.entities.payment.PaymentOrderEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioDefinition;
import com.moneyfarm.domain.entities.portfolio.PortfolioDisinvestmentRequestEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioProductType;
import com.moneyfarm.ds.IconInterface;
import com.moneyfarm.ui.models.UiModelCta;
import com.moneyfarm.ui.viewholder.ViewHolderState;
import io.sentry.protocol.Request;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PortfolioRow.kt */
@Metadata(d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0004\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b@\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001BÏ\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u0012\u0012\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\u0012\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b\u0012\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0012\u0012\u0018\u0010\u001e\u001a\u0014\u0012\u0004\u0012\u00020 \u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0!0\u001f\u0012\u0018\u0010#\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020&0$0\u0012\u0012\b\u0010'\u001a\u0004\u0018\u00010(\u0012\b\u0010)\u001a\u0004\u0018\u00010*\u0012\f\u0010+\u001a\b\u0012\u0004\u0012\u00020*0\u0012\u00128\u0010,\u001a4\u0012\u0013\u0012\u00110\n¢\u0006\f\b.\u0012\b\b/\u0012\u0004\b\b(\t\u0012\u0015\u0012\u0013\u0018\u00010\u001b¢\u0006\f\b.\u0012\b\b/\u0012\u0004\b\b(\u001a\u0012\u0004\u0012\u0002000-\u0012\u0006\u00101\u001a\u000202¢\u0006\u0004\b3\u00104J\t\u0010Y\u001a\u00020\u0003HÆ\u0003J\t\u0010Z\u001a\u00020\u0003HÆ\u0003J\u000b\u0010[\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\\\u001a\u00020\u0007HÆ\u0003J\u000b\u0010]\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010^\u001a\u00020\nHÆ\u0003J\u000b\u0010_\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010`\u001a\u0004\u0018\u00010\fHÆ\u0003J\t\u0010a\u001a\u00020\u0003HÆ\u0003J\u000b\u0010b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010c\u001a\u00020\u0003HÆ\u0003J\u000f\u0010d\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012HÆ\u0003J\t\u0010e\u001a\u00020\u0015HÆ\u0003J\u000f\u0010f\u001a\b\u0012\u0004\u0012\u00020\u00170\u0012HÆ\u0003J\u000f\u0010g\u001a\b\u0012\u0004\u0012\u00020\u00190\u0012HÆ\u0003J\u000b\u0010h\u001a\u0004\u0018\u00010\u001bHÆ\u0003J\u000f\u0010i\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0012HÆ\u0003J\u001b\u0010j\u001a\u0014\u0012\u0004\u0012\u00020 \u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0!0\u001fHÆ\u0003J\u001b\u0010k\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020&0$0\u0012HÆ\u0003J\u000b\u0010l\u001a\u0004\u0018\u00010(HÆ\u0003J\u000b\u0010m\u001a\u0004\u0018\u00010*HÆ\u0003J\u000f\u0010n\u001a\b\u0012\u0004\u0012\u00020*0\u0012HÆ\u0003J;\u0010o\u001a4\u0012\u0013\u0012\u00110\n¢\u0006\f\b.\u0012\b\b/\u0012\u0004\b\b(\t\u0012\u0015\u0012\u0013\u0018\u00010\u001b¢\u0006\f\b.\u0012\b\b/\u0012\u0004\b\b(\u001a\u0012\u0004\u0012\u0002000-HÆ\u0003J\t\u0010p\u001a\u000202HÆ\u0003Jý\u0002\u0010q\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u000e\u001a\u00020\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00032\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u00152\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u00122\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\u00122\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00122\u001a\b\u0002\u0010\u001e\u001a\u0014\u0012\u0004\u0012\u00020 \u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0!0\u001f2\u001a\b\u0002\u0010#\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020&0$0\u00122\n\b\u0002\u0010'\u001a\u0004\u0018\u00010(2\n\b\u0002\u0010)\u001a\u0004\u0018\u00010*2\u000e\b\u0002\u0010+\u001a\b\u0012\u0004\u0012\u00020*0\u00122:\b\u0002\u0010,\u001a4\u0012\u0013\u0012\u00110\n¢\u0006\f\b.\u0012\b\b/\u0012\u0004\b\b(\t\u0012\u0015\u0012\u0013\u0018\u00010\u001b¢\u0006\f\b.\u0012\b\b/\u0012\u0004\b\b(\u001a\u0012\u0004\u0012\u0002000-2\b\b\u0002\u00101\u001a\u000202HÆ\u0001J\u0013\u0010r\u001a\u00020s2\b\u0010t\u001a\u0004\u0018\u00010uHÖ\u0003J\t\u0010v\u001a\u00020&HÖ\u0001J\t\u0010w\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b5\u00106R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b7\u00106R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b8\u00106R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b9\u0010:R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b;\u00106R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b<\u0010=R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b>\u0010?R\u0013\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b@\u0010?R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bA\u00106R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bB\u00106R\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bC\u00106R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012¢\u0006\b\n\u0000\u001a\u0004\bD\u0010ER\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\bF\u0010GR\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u0012¢\u0006\b\n\u0000\u001a\u0004\bH\u0010ER\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\u0012¢\u0006\b\n\u0000\u001a\u0004\bI\u0010ER\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u001b¢\u0006\b\n\u0000\u001a\u0004\bJ\u0010KR\u0017\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0012¢\u0006\b\n\u0000\u001a\u0004\bL\u0010ER#\u0010\u001e\u001a\u0014\u0012\u0004\u0012\u00020 \u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0!0\u001f¢\u0006\b\n\u0000\u001a\u0004\bM\u0010NR#\u0010#\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020&0$0\u0012¢\u0006\b\n\u0000\u001a\u0004\bO\u0010ER\u0013\u0010'\u001a\u0004\u0018\u00010(¢\u0006\b\n\u0000\u001a\u0004\bP\u0010QR\u0013\u0010)\u001a\u0004\u0018\u00010*¢\u0006\b\n\u0000\u001a\u0004\bR\u0010SR\u0017\u0010+\u001a\b\u0012\u0004\u0012\u00020*0\u0012¢\u0006\b\n\u0000\u001a\u0004\bT\u0010ERC\u0010,\u001a4\u0012\u0013\u0012\u00110\n¢\u0006\f\b.\u0012\b\b/\u0012\u0004\b\b(\t\u0012\u0015\u0012\u0013\u0018\u00010\u001b¢\u0006\f\b.\u0012\b\b/\u0012\u0004\b\b(\u001a\u0012\u0004\u0012\u0002000-¢\u0006\b\n\u0000\u001a\u0004\bU\u0010VR\u0011\u00101\u001a\u000202¢\u0006\b\n\u0000\u001a\u0004\bW\u0010X¨\u0006x"}, d2 = {"Lcom/moneyfarm/sections/dashboard/shared/models/PortfolioRow;", "Lcom/moneyfarm/sections/dashboard/shared/models/AbsDashboardViewHolderModel;", "portfolioInfo", "", "portfolioName", "firstInvestmentOn", "product", "Lcom/moneyfarm/domain/entities/account/AccountProductEntity;", "legacyId", "portfolio", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioDefinition;", "performanceSinceInception", "", "performanceYTD", "performanceYTDLabel", "isaCashInterestRate", "isaCashInterestRateLabel", "disinvestmentRequests", "", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioDisinvestmentRequestEntity;", "platform", "Lcom/moneyfarm/domain/entities/PlatformEntity;", "payments", "Lcom/moneyfarm/domain/entities/payment/PaymentEntity;", "paymentOrders", "Lcom/moneyfarm/domain/entities/payment/PaymentOrderEntity;", "paymentStatus", "Lcom/moneyfarm/domain/entities/payment/PaymentEntity$Status;", "investmentOrders", "Lcom/moneyfarm/domain/entities/payment/InvestmentOrdersEntity$InvestmentOrder;", "suggestionRules", "", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioProductType;", "", "Lcom/moneyfarm/domain/entities/PortfolioConstraintCreation;", "icons", "Lkotlin/Pair;", "Lcom/moneyfarm/ds/IconInterface;", "", "cta", "Lcom/moneyfarm/ui/models/UiModelCta;", "addFundsNotification", "Lcom/moneyfarm/sections/dashboard/shared/models/UiModelNotification;", "notifications", "onNavigateToPortfolioDetail", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "", "viewHolderState", "Lcom/moneyfarm/ui/viewholder/ViewHolderState;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/domain/entities/account/AccountProductEntity;Ljava/lang/String;Lcom/moneyfarm/domain/entities/portfolio/PortfolioDefinition;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/moneyfarm/domain/entities/PlatformEntity;Ljava/util/List;Ljava/util/List;Lcom/moneyfarm/domain/entities/payment/PaymentEntity$Status;Ljava/util/List;Ljava/util/Map;Ljava/util/List;Lcom/moneyfarm/ui/models/UiModelCta;Lcom/moneyfarm/sections/dashboard/shared/models/UiModelNotification;Ljava/util/List;Lkotlin/jvm/functions/Function2;Lcom/moneyfarm/ui/viewholder/ViewHolderState;)V", "getPortfolioInfo", "()Ljava/lang/String;", "getPortfolioName", "getFirstInvestmentOn", "getProduct", "()Lcom/moneyfarm/domain/entities/account/AccountProductEntity;", "getLegacyId", "getPortfolio", "()Lcom/moneyfarm/domain/entities/portfolio/PortfolioDefinition;", "getPerformanceSinceInception", "()Ljava/lang/Number;", "getPerformanceYTD", "getPerformanceYTDLabel", "getIsaCashInterestRate", "getIsaCashInterestRateLabel", "getDisinvestmentRequests", "()Ljava/util/List;", "getPlatform", "()Lcom/moneyfarm/domain/entities/PlatformEntity;", "getPayments", "getPaymentOrders", "getPaymentStatus", "()Lcom/moneyfarm/domain/entities/payment/PaymentEntity$Status;", "getInvestmentOrders", "getSuggestionRules", "()Ljava/util/Map;", "getIcons", "getCta", "()Lcom/moneyfarm/ui/models/UiModelCta;", "getAddFundsNotification", "()Lcom/moneyfarm/sections/dashboard/shared/models/UiModelNotification;", "getNotifications", "getOnNavigateToPortfolioDetail", "()Lkotlin/jvm/functions/Function2;", "getViewHolderState", "()Lcom/moneyfarm/ui/viewholder/ViewHolderState;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* data */ class PortfolioRow extends AbsDashboardViewHolderModel {
    public static final int $stable = 8;
    private final UiModelNotification addFundsNotification;
    private final UiModelCta cta;
    private final List<PortfolioDisinvestmentRequestEntity> disinvestmentRequests;
    private final String firstInvestmentOn;
    private final List<Pair<IconInterface, Integer>> icons;
    private final List<InvestmentOrdersEntity.InvestmentOrder> investmentOrders;
    private final String isaCashInterestRate;
    private final String isaCashInterestRateLabel;
    private final String legacyId;
    private final List<UiModelNotification> notifications;
    private final Function2<PortfolioDefinition, PaymentEntity.Status, Unit> onNavigateToPortfolioDetail;
    private final List<PaymentOrderEntity> paymentOrders;
    private final PaymentEntity.Status paymentStatus;
    private final List<PaymentEntity> payments;
    private final Number performanceSinceInception;
    private final Number performanceYTD;
    private final String performanceYTDLabel;
    private final PlatformEntity platform;
    private final PortfolioDefinition portfolio;
    private final String portfolioInfo;
    private final String portfolioName;
    private final AccountProductEntity product;
    private final Map<PortfolioProductType, PortfolioConstraintCreation[]> suggestionRules;
    private final ViewHolderState viewHolderState;

    public static /* synthetic */ PortfolioRow copy$default(PortfolioRow portfolioRow, String str, String str2, String str3, AccountProductEntity accountProductEntity, String str4, PortfolioDefinition portfolioDefinition, Number number, Number number2, String str5, String str6, String str7, List list, PlatformEntity platformEntity, List list2, List list3, PaymentEntity.Status status, List list4, Map map, List list5, UiModelCta uiModelCta, UiModelNotification uiModelNotification, List list6, Function2 function2, ViewHolderState viewHolderState, int i, Object obj) {
        ViewHolderState viewHolderState2;
        Function2 function22;
        String str8 = (i & 1) != 0 ? portfolioRow.portfolioInfo : str;
        String str9 = (i & 2) != 0 ? portfolioRow.portfolioName : str2;
        String str10 = (i & 4) != 0 ? portfolioRow.firstInvestmentOn : str3;
        AccountProductEntity accountProductEntity2 = (i & 8) != 0 ? portfolioRow.product : accountProductEntity;
        String str11 = (i & 16) != 0 ? portfolioRow.legacyId : str4;
        PortfolioDefinition portfolioDefinition2 = (i & 32) != 0 ? portfolioRow.portfolio : portfolioDefinition;
        Number number3 = (i & 64) != 0 ? portfolioRow.performanceSinceInception : number;
        Number number4 = (i & 128) != 0 ? portfolioRow.performanceYTD : number2;
        String str12 = (i & 256) != 0 ? portfolioRow.performanceYTDLabel : str5;
        String str13 = (i & 512) != 0 ? portfolioRow.isaCashInterestRate : str6;
        String str14 = (i & 1024) != 0 ? portfolioRow.isaCashInterestRateLabel : str7;
        List list7 = (i & 2048) != 0 ? portfolioRow.disinvestmentRequests : list;
        PlatformEntity platformEntity2 = (i & 4096) != 0 ? portfolioRow.platform : platformEntity;
        List list8 = (i & 8192) != 0 ? portfolioRow.payments : list2;
        String str15 = str8;
        List list9 = (i & 16384) != 0 ? portfolioRow.paymentOrders : list3;
        PaymentEntity.Status status2 = (i & 32768) != 0 ? portfolioRow.paymentStatus : status;
        List list10 = (i & 65536) != 0 ? portfolioRow.investmentOrders : list4;
        Map map2 = (i & 131072) != 0 ? portfolioRow.suggestionRules : map;
        List list11 = (i & 262144) != 0 ? portfolioRow.icons : list5;
        UiModelCta uiModelCta2 = (i & 524288) != 0 ? portfolioRow.cta : uiModelCta;
        UiModelNotification uiModelNotification2 = (i & 1048576) != 0 ? portfolioRow.addFundsNotification : uiModelNotification;
        List list12 = (i & 2097152) != 0 ? portfolioRow.notifications : list6;
        Function2 function23 = (i & 4194304) != 0 ? portfolioRow.onNavigateToPortfolioDetail : function2;
        if ((i & 8388608) != 0) {
            function22 = function23;
            viewHolderState2 = portfolioRow.viewHolderState;
        } else {
            viewHolderState2 = viewHolderState;
            function22 = function23;
        }
        return portfolioRow.copy(str15, str9, str10, accountProductEntity2, str11, portfolioDefinition2, number3, number4, str12, str13, str14, list7, platformEntity2, list8, list9, status2, list10, map2, list11, uiModelCta2, uiModelNotification2, list12, function22, viewHolderState2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getPortfolioInfo() {
        return this.portfolioInfo;
    }

    /* renamed from: component10, reason: from getter */
    public final String getIsaCashInterestRate() {
        return this.isaCashInterestRate;
    }

    /* renamed from: component11, reason: from getter */
    public final String getIsaCashInterestRateLabel() {
        return this.isaCashInterestRateLabel;
    }

    public final List<PortfolioDisinvestmentRequestEntity> component12() {
        return this.disinvestmentRequests;
    }

    /* renamed from: component13, reason: from getter */
    public final PlatformEntity getPlatform() {
        return this.platform;
    }

    public final List<PaymentEntity> component14() {
        return this.payments;
    }

    public final List<PaymentOrderEntity> component15() {
        return this.paymentOrders;
    }

    /* renamed from: component16, reason: from getter */
    public final PaymentEntity.Status getPaymentStatus() {
        return this.paymentStatus;
    }

    public final List<InvestmentOrdersEntity.InvestmentOrder> component17() {
        return this.investmentOrders;
    }

    public final Map<PortfolioProductType, PortfolioConstraintCreation[]> component18() {
        return this.suggestionRules;
    }

    public final List<Pair<IconInterface, Integer>> component19() {
        return this.icons;
    }

    /* renamed from: component2, reason: from getter */
    public final String getPortfolioName() {
        return this.portfolioName;
    }

    /* renamed from: component20, reason: from getter */
    public final UiModelCta getCta() {
        return this.cta;
    }

    /* renamed from: component21, reason: from getter */
    public final UiModelNotification getAddFundsNotification() {
        return this.addFundsNotification;
    }

    public final List<UiModelNotification> component22() {
        return this.notifications;
    }

    public final Function2<PortfolioDefinition, PaymentEntity.Status, Unit> component23() {
        return this.onNavigateToPortfolioDetail;
    }

    /* renamed from: component24, reason: from getter */
    public final ViewHolderState getViewHolderState() {
        return this.viewHolderState;
    }

    /* renamed from: component3, reason: from getter */
    public final String getFirstInvestmentOn() {
        return this.firstInvestmentOn;
    }

    /* renamed from: component4, reason: from getter */
    public final AccountProductEntity getProduct() {
        return this.product;
    }

    /* renamed from: component5, reason: from getter */
    public final String getLegacyId() {
        return this.legacyId;
    }

    /* renamed from: component6, reason: from getter */
    public final PortfolioDefinition getPortfolio() {
        return this.portfolio;
    }

    /* renamed from: component7, reason: from getter */
    public final Number getPerformanceSinceInception() {
        return this.performanceSinceInception;
    }

    /* renamed from: component8, reason: from getter */
    public final Number getPerformanceYTD() {
        return this.performanceYTD;
    }

    /* renamed from: component9, reason: from getter */
    public final String getPerformanceYTDLabel() {
        return this.performanceYTDLabel;
    }

    public final PortfolioRow copy(String portfolioInfo, String portfolioName, String firstInvestmentOn, AccountProductEntity product, String legacyId, PortfolioDefinition portfolio, Number performanceSinceInception, Number performanceYTD, String performanceYTDLabel, String isaCashInterestRate, String isaCashInterestRateLabel, List<? extends PortfolioDisinvestmentRequestEntity> disinvestmentRequests, PlatformEntity platform, List<PaymentEntity> payments, List<PaymentOrderEntity> paymentOrders, PaymentEntity.Status paymentStatus, List<InvestmentOrdersEntity.InvestmentOrder> investmentOrders, Map<PortfolioProductType, PortfolioConstraintCreation[]> suggestionRules, List<? extends Pair<? extends IconInterface, Integer>> icons, UiModelCta cta, UiModelNotification addFundsNotification, List<UiModelNotification> notifications, Function2<? super PortfolioDefinition, ? super PaymentEntity.Status, Unit> onNavigateToPortfolioDetail, ViewHolderState viewHolderState) {
        Intrinsics.checkNotNullParameter(portfolioInfo, "portfolioInfo");
        Intrinsics.checkNotNullParameter(portfolioName, "portfolioName");
        Intrinsics.checkNotNullParameter(product, "product");
        Intrinsics.checkNotNullParameter(portfolio, "portfolio");
        Intrinsics.checkNotNullParameter(performanceYTDLabel, "performanceYTDLabel");
        Intrinsics.checkNotNullParameter(isaCashInterestRateLabel, "isaCashInterestRateLabel");
        Intrinsics.checkNotNullParameter(disinvestmentRequests, "disinvestmentRequests");
        Intrinsics.checkNotNullParameter(platform, "platform");
        Intrinsics.checkNotNullParameter(payments, "payments");
        Intrinsics.checkNotNullParameter(paymentOrders, "paymentOrders");
        Intrinsics.checkNotNullParameter(investmentOrders, "investmentOrders");
        Intrinsics.checkNotNullParameter(suggestionRules, "suggestionRules");
        Intrinsics.checkNotNullParameter(icons, "icons");
        Intrinsics.checkNotNullParameter(notifications, "notifications");
        Intrinsics.checkNotNullParameter(onNavigateToPortfolioDetail, "onNavigateToPortfolioDetail");
        Intrinsics.checkNotNullParameter(viewHolderState, "viewHolderState");
        return new PortfolioRow(portfolioInfo, portfolioName, firstInvestmentOn, product, legacyId, portfolio, performanceSinceInception, performanceYTD, performanceYTDLabel, isaCashInterestRate, isaCashInterestRateLabel, disinvestmentRequests, platform, payments, paymentOrders, paymentStatus, investmentOrders, suggestionRules, icons, cta, addFundsNotification, notifications, onNavigateToPortfolioDetail, viewHolderState);
    }

    public boolean equals(Object r5) {
        if (this == r5) {
            return true;
        }
        if (!(r5 instanceof PortfolioRow)) {
            return false;
        }
        PortfolioRow portfolioRow = (PortfolioRow) r5;
        return Intrinsics.areEqual(this.portfolioInfo, portfolioRow.portfolioInfo) && Intrinsics.areEqual(this.portfolioName, portfolioRow.portfolioName) && Intrinsics.areEqual(this.firstInvestmentOn, portfolioRow.firstInvestmentOn) && Intrinsics.areEqual(this.product, portfolioRow.product) && Intrinsics.areEqual(this.legacyId, portfolioRow.legacyId) && Intrinsics.areEqual(this.portfolio, portfolioRow.portfolio) && Intrinsics.areEqual(this.performanceSinceInception, portfolioRow.performanceSinceInception) && Intrinsics.areEqual(this.performanceYTD, portfolioRow.performanceYTD) && Intrinsics.areEqual(this.performanceYTDLabel, portfolioRow.performanceYTDLabel) && Intrinsics.areEqual(this.isaCashInterestRate, portfolioRow.isaCashInterestRate) && Intrinsics.areEqual(this.isaCashInterestRateLabel, portfolioRow.isaCashInterestRateLabel) && Intrinsics.areEqual(this.disinvestmentRequests, portfolioRow.disinvestmentRequests) && this.platform == portfolioRow.platform && Intrinsics.areEqual(this.payments, portfolioRow.payments) && Intrinsics.areEqual(this.paymentOrders, portfolioRow.paymentOrders) && this.paymentStatus == portfolioRow.paymentStatus && Intrinsics.areEqual(this.investmentOrders, portfolioRow.investmentOrders) && Intrinsics.areEqual(this.suggestionRules, portfolioRow.suggestionRules) && Intrinsics.areEqual(this.icons, portfolioRow.icons) && Intrinsics.areEqual(this.cta, portfolioRow.cta) && Intrinsics.areEqual(this.addFundsNotification, portfolioRow.addFundsNotification) && Intrinsics.areEqual(this.notifications, portfolioRow.notifications) && Intrinsics.areEqual(this.onNavigateToPortfolioDetail, portfolioRow.onNavigateToPortfolioDetail) && this.viewHolderState == portfolioRow.viewHolderState;
    }

    public int hashCode() {
        int hashCode = ((this.portfolioInfo.hashCode() * 31) + this.portfolioName.hashCode()) * 31;
        String str = this.firstInvestmentOn;
        int hashCode2 = (((hashCode + (str == null ? 0 : str.hashCode())) * 31) + this.product.hashCode()) * 31;
        String str2 = this.legacyId;
        int hashCode3 = (((hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.portfolio.hashCode()) * 31;
        Number number = this.performanceSinceInception;
        int hashCode4 = (hashCode3 + (number == null ? 0 : number.hashCode())) * 31;
        Number number2 = this.performanceYTD;
        int hashCode5 = (((hashCode4 + (number2 == null ? 0 : number2.hashCode())) * 31) + this.performanceYTDLabel.hashCode()) * 31;
        String str3 = this.isaCashInterestRate;
        int hashCode6 = (((((((((((hashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.isaCashInterestRateLabel.hashCode()) * 31) + this.disinvestmentRequests.hashCode()) * 31) + this.platform.hashCode()) * 31) + this.payments.hashCode()) * 31) + this.paymentOrders.hashCode()) * 31;
        PaymentEntity.Status status = this.paymentStatus;
        int hashCode7 = (((((((hashCode6 + (status == null ? 0 : status.hashCode())) * 31) + this.investmentOrders.hashCode()) * 31) + this.suggestionRules.hashCode()) * 31) + this.icons.hashCode()) * 31;
        UiModelCta uiModelCta = this.cta;
        int hashCode8 = (hashCode7 + (uiModelCta == null ? 0 : uiModelCta.hashCode())) * 31;
        UiModelNotification uiModelNotification = this.addFundsNotification;
        return ((((((hashCode8 + (uiModelNotification != null ? uiModelNotification.hashCode() : 0)) * 31) + this.notifications.hashCode()) * 31) + this.onNavigateToPortfolioDetail.hashCode()) * 31) + this.viewHolderState.hashCode();
    }

    public String toString() {
        return "PortfolioRow(portfolioInfo=" + this.portfolioInfo + ", portfolioName=" + this.portfolioName + ", firstInvestmentOn=" + this.firstInvestmentOn + ", product=" + this.product + ", legacyId=" + this.legacyId + ", portfolio=" + this.portfolio + ", performanceSinceInception=" + this.performanceSinceInception + ", performanceYTD=" + this.performanceYTD + ", performanceYTDLabel=" + this.performanceYTDLabel + ", isaCashInterestRate=" + this.isaCashInterestRate + ", isaCashInterestRateLabel=" + this.isaCashInterestRateLabel + ", disinvestmentRequests=" + this.disinvestmentRequests + ", platform=" + this.platform + ", payments=" + this.payments + ", paymentOrders=" + this.paymentOrders + ", paymentStatus=" + this.paymentStatus + ", investmentOrders=" + this.investmentOrders + ", suggestionRules=" + this.suggestionRules + ", icons=" + this.icons + ", cta=" + this.cta + ", addFundsNotification=" + this.addFundsNotification + ", notifications=" + this.notifications + ", onNavigateToPortfolioDetail=" + this.onNavigateToPortfolioDetail + ", viewHolderState=" + this.viewHolderState + ")";
    }

    public final String getPortfolioInfo() {
        return this.portfolioInfo;
    }

    public final String getPortfolioName() {
        return this.portfolioName;
    }

    public final String getFirstInvestmentOn() {
        return this.firstInvestmentOn;
    }

    public final AccountProductEntity getProduct() {
        return this.product;
    }

    public final String getLegacyId() {
        return this.legacyId;
    }

    public final PortfolioDefinition getPortfolio() {
        return this.portfolio;
    }

    public final Number getPerformanceSinceInception() {
        return this.performanceSinceInception;
    }

    public final Number getPerformanceYTD() {
        return this.performanceYTD;
    }

    public final String getPerformanceYTDLabel() {
        return this.performanceYTDLabel;
    }

    public final String getIsaCashInterestRate() {
        return this.isaCashInterestRate;
    }

    public final String getIsaCashInterestRateLabel() {
        return this.isaCashInterestRateLabel;
    }

    public /* synthetic */ PortfolioRow(String str, String str2, String str3, AccountProductEntity accountProductEntity, String str4, PortfolioDefinition portfolioDefinition, Number number, Number number2, String str5, String str6, String str7, List list, PlatformEntity platformEntity, List list2, List list3, PaymentEntity.Status status, List list4, Map map, List list5, UiModelCta uiModelCta, UiModelNotification uiModelNotification, List list6, Function2 function2, ViewHolderState viewHolderState, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, accountProductEntity, str4, portfolioDefinition, number, number2, str5, (i & 512) != 0 ? null : str6, str7, (i & 2048) != 0 ? CollectionsKt.emptyList() : list, platformEntity, list2, list3, status, list4, map, list5, uiModelCta, uiModelNotification, list6, function2, viewHolderState);
    }

    public final List<PortfolioDisinvestmentRequestEntity> getDisinvestmentRequests() {
        return this.disinvestmentRequests;
    }

    public final PlatformEntity getPlatform() {
        return this.platform;
    }

    public final List<PaymentEntity> getPayments() {
        return this.payments;
    }

    public final List<PaymentOrderEntity> getPaymentOrders() {
        return this.paymentOrders;
    }

    public final PaymentEntity.Status getPaymentStatus() {
        return this.paymentStatus;
    }

    public final List<InvestmentOrdersEntity.InvestmentOrder> getInvestmentOrders() {
        return this.investmentOrders;
    }

    public final Map<PortfolioProductType, PortfolioConstraintCreation[]> getSuggestionRules() {
        return this.suggestionRules;
    }

    public final List<Pair<IconInterface, Integer>> getIcons() {
        return this.icons;
    }

    public final UiModelCta getCta() {
        return this.cta;
    }

    public final UiModelNotification getAddFundsNotification() {
        return this.addFundsNotification;
    }

    public final List<UiModelNotification> getNotifications() {
        return this.notifications;
    }

    public final Function2<PortfolioDefinition, PaymentEntity.Status, Unit> getOnNavigateToPortfolioDetail() {
        return this.onNavigateToPortfolioDetail;
    }

    public final ViewHolderState getViewHolderState() {
        return this.viewHolderState;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PortfolioRow(String portfolioInfo, String portfolioName, String str, AccountProductEntity product, String str2, PortfolioDefinition portfolio, Number number, Number number2, String performanceYTDLabel, String str3, String isaCashInterestRateLabel, List<? extends PortfolioDisinvestmentRequestEntity> disinvestmentRequests, PlatformEntity platform, List<PaymentEntity> payments, List<PaymentOrderEntity> paymentOrders, PaymentEntity.Status status, List<InvestmentOrdersEntity.InvestmentOrder> investmentOrders, Map<PortfolioProductType, PortfolioConstraintCreation[]> suggestionRules, List<? extends Pair<? extends IconInterface, Integer>> icons, UiModelCta uiModelCta, UiModelNotification uiModelNotification, List<UiModelNotification> notifications, Function2<? super PortfolioDefinition, ? super PaymentEntity.Status, Unit> onNavigateToPortfolioDetail, ViewHolderState viewHolderState) {
        super(viewHolderState, null, 2, null);
        Intrinsics.checkNotNullParameter(portfolioInfo, "portfolioInfo");
        Intrinsics.checkNotNullParameter(portfolioName, "portfolioName");
        Intrinsics.checkNotNullParameter(product, "product");
        Intrinsics.checkNotNullParameter(portfolio, "portfolio");
        Intrinsics.checkNotNullParameter(performanceYTDLabel, "performanceYTDLabel");
        Intrinsics.checkNotNullParameter(isaCashInterestRateLabel, "isaCashInterestRateLabel");
        Intrinsics.checkNotNullParameter(disinvestmentRequests, "disinvestmentRequests");
        Intrinsics.checkNotNullParameter(platform, "platform");
        Intrinsics.checkNotNullParameter(payments, "payments");
        Intrinsics.checkNotNullParameter(paymentOrders, "paymentOrders");
        Intrinsics.checkNotNullParameter(investmentOrders, "investmentOrders");
        Intrinsics.checkNotNullParameter(suggestionRules, "suggestionRules");
        Intrinsics.checkNotNullParameter(icons, "icons");
        Intrinsics.checkNotNullParameter(notifications, "notifications");
        Intrinsics.checkNotNullParameter(onNavigateToPortfolioDetail, "onNavigateToPortfolioDetail");
        Intrinsics.checkNotNullParameter(viewHolderState, "viewHolderState");
        this.portfolioInfo = portfolioInfo;
        this.portfolioName = portfolioName;
        this.firstInvestmentOn = str;
        this.product = product;
        this.legacyId = str2;
        this.portfolio = portfolio;
        this.performanceSinceInception = number;
        this.performanceYTD = number2;
        this.performanceYTDLabel = performanceYTDLabel;
        this.isaCashInterestRate = str3;
        this.isaCashInterestRateLabel = isaCashInterestRateLabel;
        this.disinvestmentRequests = disinvestmentRequests;
        this.platform = platform;
        this.payments = payments;
        this.paymentOrders = paymentOrders;
        this.paymentStatus = status;
        this.investmentOrders = investmentOrders;
        this.suggestionRules = suggestionRules;
        this.icons = icons;
        this.cta = uiModelCta;
        this.addFundsNotification = uiModelNotification;
        this.notifications = notifications;
        this.onNavigateToPortfolioDetail = onNavigateToPortfolioDetail;
        this.viewHolderState = viewHolderState;
    }
}
