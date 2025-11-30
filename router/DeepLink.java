package com.moneyfarm.router;

import android.net.Uri;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.credentials.exceptions.publickeycredential.DomExceptionUtils;
import com.moneyfarm.BuildConfig;
import com.moneyfarm.domain.entities.BookACallContext;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.router.DeepLink;
import com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsActivity;
import com.salesforce.marketingcloud.config.a;
import io.sentry.protocol.Message;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* compiled from: DeepLink.kt */
@Metadata(d1 = {"\u0000ì\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b8\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 B2\u00020\u0001:4\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"#$%&'()*+,-./0123456789:;<=>?@ABB\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R'\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\f\u0082\u00013CDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcdefghijklmnopqrstu¨\u0006v"}, d2 = {"Lcom/moneyfarm/router/DeepLink;", "", "uri", "Landroid/net/Uri;", "<init>", "(Landroid/net/Uri;)V", "getUri", "()Landroid/net/Uri;", Message.JsonKeys.PARAMS, "", "", "getParams", "()Ljava/util/Map;", "params$delegate", "Lkotlin/Lazy;", "Account", "Activities", "AdviceCentre", "ApplyPromo", "Blog", "BookAppointment", "Cart", "Chat", "ContactUs", "CreatePortfolio", "CreatePortfolioShareInvesting", "Dashboard", "DiscoverXoPortfolio", "DiscoverXoProduct", "Documents", "Explore", "FindCheckTransfer", "Funding", "FundingCallback", "FundingDetails", "FundingTopUp", "FundingTransfer", "FundingTransferShareInvesting", "GsProductSelection", "GsPurchase", "Inbox", "InternalUrl", "Invite", "MiniOnboarding", "Onboarding", "OnboardingCallback", "PensionInbox", "PersonalDetailsUpdate", "PortfolioApplication", "PortfolioDetails", "PortfolioInsight", "Product", "ProductShareInvesting", "RecommendationReview", "RequiredActions", "Security", "SignUp", "SippTransferOnly", "Stories", "TransferOnlyCart", "UpdateJisaBeneficiary", "InstrumentCorporateAction", "RegularInvestmentPlan", "WealthTiers", "PortfolioOrder", "Screeb", "Companion", "Lcom/moneyfarm/router/DeepLink$Account;", "Lcom/moneyfarm/router/DeepLink$Activities;", "Lcom/moneyfarm/router/DeepLink$AdviceCentre;", "Lcom/moneyfarm/router/DeepLink$ApplyPromo;", "Lcom/moneyfarm/router/DeepLink$Blog;", "Lcom/moneyfarm/router/DeepLink$BookAppointment;", "Lcom/moneyfarm/router/DeepLink$Cart;", "Lcom/moneyfarm/router/DeepLink$Chat;", "Lcom/moneyfarm/router/DeepLink$ContactUs;", "Lcom/moneyfarm/router/DeepLink$CreatePortfolio;", "Lcom/moneyfarm/router/DeepLink$CreatePortfolioShareInvesting;", "Lcom/moneyfarm/router/DeepLink$Dashboard;", "Lcom/moneyfarm/router/DeepLink$DiscoverXoPortfolio;", "Lcom/moneyfarm/router/DeepLink$DiscoverXoProduct;", "Lcom/moneyfarm/router/DeepLink$Documents;", "Lcom/moneyfarm/router/DeepLink$Explore;", "Lcom/moneyfarm/router/DeepLink$FindCheckTransfer;", "Lcom/moneyfarm/router/DeepLink$Funding;", "Lcom/moneyfarm/router/DeepLink$FundingCallback;", "Lcom/moneyfarm/router/DeepLink$FundingDetails;", "Lcom/moneyfarm/router/DeepLink$FundingTopUp;", "Lcom/moneyfarm/router/DeepLink$FundingTransfer;", "Lcom/moneyfarm/router/DeepLink$FundingTransferShareInvesting;", "Lcom/moneyfarm/router/DeepLink$GsProductSelection;", "Lcom/moneyfarm/router/DeepLink$GsPurchase;", "Lcom/moneyfarm/router/DeepLink$Inbox;", "Lcom/moneyfarm/router/DeepLink$InstrumentCorporateAction;", "Lcom/moneyfarm/router/DeepLink$InternalUrl;", "Lcom/moneyfarm/router/DeepLink$Invite;", "Lcom/moneyfarm/router/DeepLink$MiniOnboarding;", "Lcom/moneyfarm/router/DeepLink$Onboarding;", "Lcom/moneyfarm/router/DeepLink$OnboardingCallback;", "Lcom/moneyfarm/router/DeepLink$PensionInbox;", "Lcom/moneyfarm/router/DeepLink$PersonalDetailsUpdate;", "Lcom/moneyfarm/router/DeepLink$PortfolioApplication;", "Lcom/moneyfarm/router/DeepLink$PortfolioDetails;", "Lcom/moneyfarm/router/DeepLink$PortfolioInsight;", "Lcom/moneyfarm/router/DeepLink$PortfolioOrder;", "Lcom/moneyfarm/router/DeepLink$Product;", "Lcom/moneyfarm/router/DeepLink$ProductShareInvesting;", "Lcom/moneyfarm/router/DeepLink$RecommendationReview;", "Lcom/moneyfarm/router/DeepLink$RegularInvestmentPlan;", "Lcom/moneyfarm/router/DeepLink$RequiredActions;", "Lcom/moneyfarm/router/DeepLink$Screeb;", "Lcom/moneyfarm/router/DeepLink$Security;", "Lcom/moneyfarm/router/DeepLink$SignUp;", "Lcom/moneyfarm/router/DeepLink$SippTransferOnly;", "Lcom/moneyfarm/router/DeepLink$Stories;", "Lcom/moneyfarm/router/DeepLink$TransferOnlyCart;", "Lcom/moneyfarm/router/DeepLink$UpdateJisaBeneficiary;", "Lcom/moneyfarm/router/DeepLink$WealthTiers;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public abstract class DeepLink {

    /* renamed from: params$delegate, reason: from kotlin metadata */
    private final Lazy params;
    private final Uri uri;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public /* synthetic */ DeepLink(Uri uri, DefaultConstructorMarker defaultConstructorMarker) {
        this(uri);
    }

    private DeepLink(Uri uri) {
        this.uri = uri;
        this.params = LazyKt.lazy(new Function0() { // from class: com.moneyfarm.router.DeepLink$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Map params_delegate$lambda$2;
                params_delegate$lambda$2 = DeepLink.params_delegate$lambda$2(DeepLink.this);
                return params_delegate$lambda$2;
            }
        });
    }

    protected final Uri getUri() {
        return this.uri;
    }

    public final Map<String, String> getParams() {
        return (Map) this.params.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map params_delegate$lambda$2(DeepLink deepLink) {
        Map createMapBuilder = MapsKt.createMapBuilder();
        Set<String> queryParameterNames = deepLink.uri.getQueryParameterNames();
        Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
        for (String str : queryParameterNames) {
            Intrinsics.checkNotNull(str);
            String queryParameter = deepLink.uri.getQueryParameter(str);
            if (queryParameter == null) {
                queryParameter = "";
            }
            createMapBuilder.put(str, queryParameter);
        }
        return MapsKt.build(createMapBuilder);
    }

    /* compiled from: DeepLink.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/router/DeepLink$Account;", "Lcom/moneyfarm/router/DeepLink;", "uri", "Landroid/net/Uri;", "<init>", "(Landroid/net/Uri;)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Account extends DeepLink {
        public static final int $stable = 8;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Account(Uri uri) {
            super(uri, null);
            Intrinsics.checkNotNullParameter(uri, "uri");
        }
    }

    /* compiled from: DeepLink.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/router/DeepLink$Activities;", "Lcom/moneyfarm/router/DeepLink;", "uri", "Landroid/net/Uri;", "<init>", "(Landroid/net/Uri;)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Activities extends DeepLink {
        public static final int $stable = 8;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Activities(Uri uri) {
            super(uri, null);
            Intrinsics.checkNotNullParameter(uri, "uri");
        }
    }

    /* compiled from: DeepLink.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/router/DeepLink$AdviceCentre;", "Lcom/moneyfarm/router/DeepLink;", "uri", "Landroid/net/Uri;", "<init>", "(Landroid/net/Uri;)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class AdviceCentre extends DeepLink {
        public static final int $stable = 8;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AdviceCentre(Uri uri) {
            super(uri, null);
            Intrinsics.checkNotNullParameter(uri, "uri");
        }
    }

    /* compiled from: DeepLink.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0006\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/moneyfarm/router/DeepLink$ApplyPromo;", "Lcom/moneyfarm/router/DeepLink;", "uri", "Landroid/net/Uri;", "<init>", "(Landroid/net/Uri;)V", "promoCode", "", "getPromoCode", "()Ljava/lang/String;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class ApplyPromo extends DeepLink {
        public static final int $stable = 8;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ApplyPromo(Uri uri) {
            super(uri, null);
            Intrinsics.checkNotNullParameter(uri, "uri");
        }

        public final String getPromoCode() {
            List<String> pathSegments = getUri().getPathSegments();
            Intrinsics.checkNotNullExpressionValue(pathSegments, "getPathSegments(...)");
            return 1 < pathSegments.size() ? pathSegments.get(1) : "";
        }
    }

    /* compiled from: DeepLink.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/router/DeepLink$Blog;", "Lcom/moneyfarm/router/DeepLink;", "uri", "Landroid/net/Uri;", "<init>", "(Landroid/net/Uri;)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Blog extends DeepLink {
        public static final int $stable = 8;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Blog(Uri uri) {
            super(uri, null);
            Intrinsics.checkNotNullParameter(uri, "uri");
        }
    }

    /* compiled from: DeepLink.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u00078F¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0013\u0010\n\u001a\u0004\u0018\u00010\u00078F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\t¨\u0006\f"}, d2 = {"Lcom/moneyfarm/router/DeepLink$BookAppointment;", "Lcom/moneyfarm/router/DeepLink;", "uri", "Landroid/net/Uri;", "<init>", "(Landroid/net/Uri;)V", "context", "", "getContext", "()Ljava/lang/String;", "reason", "getReason", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class BookAppointment extends DeepLink {
        public static final int $stable = 8;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BookAppointment(Uri uri) {
            super(uri, null);
            Intrinsics.checkNotNullParameter(uri, "uri");
        }

        public final String getContext() {
            return getUri().getQueryParameter("context");
        }

        public final String getReason() {
            return getUri().getQueryParameter("reason");
        }
    }

    /* compiled from: DeepLink.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/router/DeepLink$Cart;", "Lcom/moneyfarm/router/DeepLink;", "uri", "Landroid/net/Uri;", "<init>", "(Landroid/net/Uri;)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Cart extends DeepLink {
        public static final int $stable = 8;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Cart(Uri uri) {
            super(uri, null);
            Intrinsics.checkNotNullParameter(uri, "uri");
        }
    }

    /* compiled from: DeepLink.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/router/DeepLink$Chat;", "Lcom/moneyfarm/router/DeepLink;", "uri", "Landroid/net/Uri;", "<init>", "(Landroid/net/Uri;)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Chat extends DeepLink {
        public static final int $stable = 8;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Chat(Uri uri) {
            super(uri, null);
            Intrinsics.checkNotNullParameter(uri, "uri");
        }
    }

    /* compiled from: DeepLink.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/router/DeepLink$ContactUs;", "Lcom/moneyfarm/router/DeepLink;", "uri", "Landroid/net/Uri;", "<init>", "(Landroid/net/Uri;)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class ContactUs extends DeepLink {
        public static final int $stable = 8;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ContactUs(Uri uri) {
            super(uri, null);
            Intrinsics.checkNotNullParameter(uri, "uri");
        }
    }

    /* compiled from: DeepLink.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0006\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/moneyfarm/router/DeepLink$CreatePortfolio;", "Lcom/moneyfarm/router/DeepLink;", "uri", "Landroid/net/Uri;", "<init>", "(Landroid/net/Uri;)V", a.j, "", "getPath", "()Ljava/lang/String;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class CreatePortfolio extends DeepLink {
        public static final int $stable = 8;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CreatePortfolio(Uri uri) {
            super(uri, null);
            Intrinsics.checkNotNullParameter(uri, "uri");
        }

        public final String getPath() {
            List<String> pathSegments = getUri().getPathSegments();
            Intrinsics.checkNotNullExpressionValue(pathSegments, "getPathSegments(...)");
            return 1 < pathSegments.size() ? pathSegments.get(1) : "";
        }
    }

    /* compiled from: DeepLink.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0006\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/moneyfarm/router/DeepLink$CreatePortfolioShareInvesting;", "Lcom/moneyfarm/router/DeepLink;", "uri", "Landroid/net/Uri;", "<init>", "(Landroid/net/Uri;)V", a.j, "", "getPath", "()Ljava/lang/String;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class CreatePortfolioShareInvesting extends DeepLink {
        public static final int $stable = 8;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CreatePortfolioShareInvesting(Uri uri) {
            super(uri, null);
            Intrinsics.checkNotNullParameter(uri, "uri");
        }

        public final String getPath() {
            List<String> pathSegments = getUri().getPathSegments();
            Intrinsics.checkNotNullExpressionValue(pathSegments, "getPathSegments(...)");
            return 2 < pathSegments.size() ? pathSegments.get(2) : "";
        }
    }

    /* compiled from: DeepLink.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u00078F¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0013\u0010\n\u001a\u0004\u0018\u00010\u00078F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\t¨\u0006\f"}, d2 = {"Lcom/moneyfarm/router/DeepLink$Dashboard;", "Lcom/moneyfarm/router/DeepLink;", "uri", "Landroid/net/Uri;", "<init>", "(Landroid/net/Uri;)V", "portfolioId", "", "getPortfolioId", "()Ljava/lang/String;", "variant", "getVariant", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Dashboard extends DeepLink {
        public static final int $stable = 8;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Dashboard(Uri uri) {
            super(uri, null);
            Intrinsics.checkNotNullParameter(uri, "uri");
        }

        public final String getPortfolioId() {
            String queryParameter = getUri().getQueryParameter("portfolioId");
            if (queryParameter == null || queryParameter.length() <= 0) {
                return null;
            }
            return queryParameter;
        }

        public final String getVariant() {
            return getUri().getQueryParameter("variant");
        }
    }

    /* compiled from: DeepLink.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0006\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/moneyfarm/router/DeepLink$DiscoverXoPortfolio;", "Lcom/moneyfarm/router/DeepLink;", "uri", "Landroid/net/Uri;", "<init>", "(Landroid/net/Uri;)V", "portfolioId", "", "getPortfolioId", "()Ljava/lang/String;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class DiscoverXoPortfolio extends DeepLink {
        public static final int $stable = 8;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DiscoverXoPortfolio(Uri uri) {
            super(uri, null);
            Intrinsics.checkNotNullParameter(uri, "uri");
        }

        public final String getPortfolioId() {
            List<String> pathSegments = getUri().getPathSegments();
            Intrinsics.checkNotNullExpressionValue(pathSegments, "getPathSegments(...)");
            return 2 < pathSegments.size() ? pathSegments.get(2) : "";
        }
    }

    /* compiled from: DeepLink.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u00078F¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0013\u0010\n\u001a\u0004\u0018\u00010\u00078F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\tR\u0013\u0010\f\u001a\u0004\u0018\u00010\u00078F¢\u0006\u0006\u001a\u0004\b\r\u0010\tR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u00078F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\t¨\u0006\u0010"}, d2 = {"Lcom/moneyfarm/router/DeepLink$DiscoverXoProduct;", "Lcom/moneyfarm/router/DeepLink;", "uri", "Landroid/net/Uri;", "<init>", "(Landroid/net/Uri;)V", "productId", "", "getProductId", "()Ljava/lang/String;", "destinationType", "getDestinationType", "destinationId", "getDestinationId", "orderTarget", "getOrderTarget", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class DiscoverXoProduct extends DeepLink {
        public static final int $stable = 8;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DiscoverXoProduct(Uri uri) {
            super(uri, null);
            Intrinsics.checkNotNullParameter(uri, "uri");
        }

        public final String getProductId() {
            List<String> pathSegments = getUri().getPathSegments();
            Intrinsics.checkNotNullExpressionValue(pathSegments, "getPathSegments(...)");
            return (String) CollectionsKt.getOrNull(pathSegments, 1);
        }

        public final String getDestinationType() {
            List<String> pathSegments = getUri().getPathSegments();
            Intrinsics.checkNotNullExpressionValue(pathSegments, "getPathSegments(...)");
            return (String) CollectionsKt.getOrNull(pathSegments, 2);
        }

        public final String getDestinationId() {
            List<String> pathSegments = getUri().getPathSegments();
            Intrinsics.checkNotNullExpressionValue(pathSegments, "getPathSegments(...)");
            return (String) CollectionsKt.getOrNull(pathSegments, 3);
        }

        public final String getOrderTarget() {
            String queryParameter = getUri().getQueryParameter("orderTarget");
            if (queryParameter == null || queryParameter.length() <= 0) {
                return null;
            }
            return queryParameter;
        }
    }

    /* compiled from: DeepLink.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/router/DeepLink$Documents;", "Lcom/moneyfarm/router/DeepLink;", "uri", "Landroid/net/Uri;", "<init>", "(Landroid/net/Uri;)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Documents extends DeepLink {
        public static final int $stable = 8;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Documents(Uri uri) {
            super(uri, null);
            Intrinsics.checkNotNullParameter(uri, "uri");
        }
    }

    /* compiled from: DeepLink.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/router/DeepLink$Explore;", "Lcom/moneyfarm/router/DeepLink;", "uri", "Landroid/net/Uri;", "<init>", "(Landroid/net/Uri;)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Explore extends DeepLink {
        public static final int $stable = 8;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Explore(Uri uri) {
            super(uri, null);
            Intrinsics.checkNotNullParameter(uri, "uri");
        }
    }

    /* compiled from: DeepLink.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/router/DeepLink$FindCheckTransfer;", "Lcom/moneyfarm/router/DeepLink;", "uri", "Landroid/net/Uri;", "<init>", "(Landroid/net/Uri;)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class FindCheckTransfer extends DeepLink {
        public static final int $stable = 8;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FindCheckTransfer(Uri uri) {
            super(uri, null);
            Intrinsics.checkNotNullParameter(uri, "uri");
        }
    }

    /* compiled from: DeepLink.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/router/DeepLink$Funding;", "Lcom/moneyfarm/router/DeepLink;", "uri", "Landroid/net/Uri;", "<init>", "(Landroid/net/Uri;)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Funding extends DeepLink {
        public static final int $stable = 8;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Funding(Uri uri) {
            super(uri, null);
            Intrinsics.checkNotNullParameter(uri, "uri");
        }
    }

    /* compiled from: DeepLink.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u00078F¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/moneyfarm/router/DeepLink$FundingCallback;", "Lcom/moneyfarm/router/DeepLink;", "uri", "Landroid/net/Uri;", "<init>", "(Landroid/net/Uri;)V", "queryString", "", "getQueryString", "()Ljava/lang/String;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class FundingCallback extends DeepLink {
        public static final int $stable = 8;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FundingCallback(Uri uri) {
            super(uri, null);
            Intrinsics.checkNotNullParameter(uri, "uri");
        }

        public final String getQueryString() {
            return getUri().getQuery();
        }
    }

    /* compiled from: DeepLink.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u00078F¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/moneyfarm/router/DeepLink$FundingDetails;", "Lcom/moneyfarm/router/DeepLink;", "uri", "Landroid/net/Uri;", "<init>", "(Landroid/net/Uri;)V", "section", "", "getSection", "()Ljava/lang/String;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class FundingDetails extends DeepLink {
        public static final int $stable = 8;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FundingDetails(Uri uri) {
            super(uri, null);
            Intrinsics.checkNotNullParameter(uri, "uri");
        }

        public final String getSection() {
            List<String> pathSegments = getUri().getPathSegments();
            Intrinsics.checkNotNullExpressionValue(pathSegments, "getPathSegments(...)");
            return (String) CollectionsKt.getOrNull(pathSegments, 1);
        }
    }

    /* compiled from: DeepLink.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u00078F¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/moneyfarm/router/DeepLink$FundingTopUp;", "Lcom/moneyfarm/router/DeepLink;", "uri", "Landroid/net/Uri;", "<init>", "(Landroid/net/Uri;)V", "destinationId", "", "getDestinationId", "()Ljava/lang/String;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class FundingTopUp extends DeepLink {
        public static final int $stable = 8;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FundingTopUp(Uri uri) {
            super(uri, null);
            Intrinsics.checkNotNullParameter(uri, "uri");
        }

        public final String getDestinationId() {
            List<String> pathSegments = getUri().getPathSegments();
            Intrinsics.checkNotNullExpressionValue(pathSegments, "getPathSegments(...)");
            String str = (String) CollectionsKt.getOrNull(pathSegments, 1);
            if (Intrinsics.areEqual(str, AppRoute.RouteToAddMoneyTopUp.AVAILABLE_CASH_SOURCE)) {
                return AppRoute.RouteToAddMoneyTopUp.AVAILABLE_CASH_SOURCE;
            }
            if (!Intrinsics.areEqual(str, "portfolio")) {
                return null;
            }
            List<String> pathSegments2 = getUri().getPathSegments();
            Intrinsics.checkNotNullExpressionValue(pathSegments2, "getPathSegments(...)");
            return (String) CollectionsKt.getOrNull(pathSegments2, 2);
        }
    }

    /* compiled from: DeepLink.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u00078F¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0013\u0010\n\u001a\u0004\u0018\u00010\u00078F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\t¨\u0006\f"}, d2 = {"Lcom/moneyfarm/router/DeepLink$FundingTransfer;", "Lcom/moneyfarm/router/DeepLink;", "uri", "Landroid/net/Uri;", "<init>", "(Landroid/net/Uri;)V", "portfolioType", "", "getPortfolioType", "()Ljava/lang/String;", "destinationId", "getDestinationId", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class FundingTransfer extends DeepLink {
        public static final int $stable = 8;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FundingTransfer(Uri uri) {
            super(uri, null);
            Intrinsics.checkNotNullParameter(uri, "uri");
        }

        public final String getPortfolioType() {
            List<String> pathSegments = getUri().getPathSegments();
            Intrinsics.checkNotNullExpressionValue(pathSegments, "getPathSegments(...)");
            if (!Intrinsics.areEqual((String) CollectionsKt.getOrNull(pathSegments, 0), "transfer-portfolio")) {
                return null;
            }
            List<String> pathSegments2 = getUri().getPathSegments();
            Intrinsics.checkNotNullExpressionValue(pathSegments2, "getPathSegments(...)");
            return (String) CollectionsKt.getOrNull(pathSegments2, 1);
        }

        public final String getDestinationId() {
            List<String> pathSegments = getUri().getPathSegments();
            Intrinsics.checkNotNullExpressionValue(pathSegments, "getPathSegments(...)");
            if (!Intrinsics.areEqual((String) CollectionsKt.getOrNull(pathSegments, 0), "transfer-portfolio")) {
                return null;
            }
            List<String> pathSegments2 = getUri().getPathSegments();
            Intrinsics.checkNotNullExpressionValue(pathSegments2, "getPathSegments(...)");
            return (String) CollectionsKt.getOrNull(pathSegments2, 2);
        }
    }

    /* compiled from: DeepLink.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0006\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/moneyfarm/router/DeepLink$FundingTransferShareInvesting;", "Lcom/moneyfarm/router/DeepLink;", "uri", "Landroid/net/Uri;", "<init>", "(Landroid/net/Uri;)V", a.j, "", "getPath", "()Ljava/lang/String;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class FundingTransferShareInvesting extends DeepLink {
        public static final int $stable = 8;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FundingTransferShareInvesting(Uri uri) {
            super(uri, null);
            Intrinsics.checkNotNullParameter(uri, "uri");
        }

        public final String getPath() {
            List<String> pathSegments = getUri().getPathSegments();
            Intrinsics.checkNotNullExpressionValue(pathSegments, "getPathSegments(...)");
            return 2 < pathSegments.size() ? pathSegments.get(2) : "";
        }
    }

    /* compiled from: DeepLink.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u00078F¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/moneyfarm/router/DeepLink$GsProductSelection;", "Lcom/moneyfarm/router/DeepLink;", "uri", "Landroid/net/Uri;", "<init>", "(Landroid/net/Uri;)V", "instrumentId", "", "getInstrumentId", "()Ljava/lang/String;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class GsProductSelection extends DeepLink {
        public static final int $stable = 8;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GsProductSelection(Uri uri) {
            super(uri, null);
            Intrinsics.checkNotNullParameter(uri, "uri");
        }

        public final String getInstrumentId() {
            List<String> pathSegments = getUri().getPathSegments();
            Intrinsics.checkNotNullExpressionValue(pathSegments, "getPathSegments(...)");
            return (String) CollectionsKt.getOrNull(pathSegments, 2);
        }
    }

    /* compiled from: DeepLink.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0006\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\t¨\u0006\f"}, d2 = {"Lcom/moneyfarm/router/DeepLink$GsPurchase;", "Lcom/moneyfarm/router/DeepLink;", "uri", "Landroid/net/Uri;", "<init>", "(Landroid/net/Uri;)V", "portfolioId", "", "getPortfolioId", "()Ljava/lang/String;", "instrumentId", "getInstrumentId", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class GsPurchase extends DeepLink {
        public static final int $stable = 8;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GsPurchase(Uri uri) {
            super(uri, null);
            Intrinsics.checkNotNullParameter(uri, "uri");
        }

        public final String getPortfolioId() {
            List<String> pathSegments = getUri().getPathSegments();
            Intrinsics.checkNotNullExpressionValue(pathSegments, "getPathSegments(...)");
            return 1 < pathSegments.size() ? pathSegments.get(1) : "";
        }

        public final String getInstrumentId() {
            List<String> pathSegments = getUri().getPathSegments();
            Intrinsics.checkNotNullExpressionValue(pathSegments, "getPathSegments(...)");
            return 2 < pathSegments.size() ? pathSegments.get(2) : "";
        }
    }

    /* compiled from: DeepLink.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/router/DeepLink$Inbox;", "Lcom/moneyfarm/router/DeepLink;", "uri", "Landroid/net/Uri;", "<init>", "(Landroid/net/Uri;)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Inbox extends DeepLink {
        public static final int $stable = 8;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Inbox(Uri uri) {
            super(uri, null);
            Intrinsics.checkNotNullParameter(uri, "uri");
        }
    }

    /* compiled from: DeepLink.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0006\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/moneyfarm/router/DeepLink$InternalUrl;", "Lcom/moneyfarm/router/DeepLink;", "uri", "Landroid/net/Uri;", "<init>", "(Landroid/net/Uri;)V", "url", "", "getUrl", "()Ljava/lang/String;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class InternalUrl extends DeepLink {
        public static final int $stable = 8;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public InternalUrl(Uri uri) {
            super(uri, null);
            Intrinsics.checkNotNullParameter(uri, "uri");
        }

        public final String getUrl() {
            String queryParameter = getUri().getQueryParameter("url");
            return queryParameter == null ? "" : queryParameter;
        }
    }

    /* compiled from: DeepLink.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/router/DeepLink$Invite;", "Lcom/moneyfarm/router/DeepLink;", "uri", "Landroid/net/Uri;", "<init>", "(Landroid/net/Uri;)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Invite extends DeepLink {
        public static final int $stable = 8;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Invite(Uri uri) {
            super(uri, null);
            Intrinsics.checkNotNullParameter(uri, "uri");
        }
    }

    /* compiled from: DeepLink.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/router/DeepLink$MiniOnboarding;", "Lcom/moneyfarm/router/DeepLink;", "uri", "Landroid/net/Uri;", "<init>", "(Landroid/net/Uri;)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class MiniOnboarding extends DeepLink {
        public static final int $stable = 8;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MiniOnboarding(Uri uri) {
            super(uri, null);
            Intrinsics.checkNotNullParameter(uri, "uri");
        }
    }

    /* compiled from: DeepLink.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u00078F¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/moneyfarm/router/DeepLink$Onboarding;", "Lcom/moneyfarm/router/DeepLink;", "uri", "Landroid/net/Uri;", "<init>", "(Landroid/net/Uri;)V", "queryString", "", "getQueryString", "()Ljava/lang/String;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Onboarding extends DeepLink {
        public static final int $stable = 8;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Onboarding(Uri uri) {
            super(uri, null);
            Intrinsics.checkNotNullParameter(uri, "uri");
        }

        public final String getQueryString() {
            return getUri().getQuery();
        }
    }

    /* compiled from: DeepLink.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u00078F¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/moneyfarm/router/DeepLink$OnboardingCallback;", "Lcom/moneyfarm/router/DeepLink;", "uri", "Landroid/net/Uri;", "<init>", "(Landroid/net/Uri;)V", "queryString", "", "getQueryString", "()Ljava/lang/String;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class OnboardingCallback extends DeepLink {
        public static final int $stable = 8;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnboardingCallback(Uri uri) {
            super(uri, null);
            Intrinsics.checkNotNullParameter(uri, "uri");
        }

        public final String getQueryString() {
            return getUri().getQuery();
        }
    }

    /* compiled from: DeepLink.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/router/DeepLink$PensionInbox;", "Lcom/moneyfarm/router/DeepLink;", "uri", "Landroid/net/Uri;", "<init>", "(Landroid/net/Uri;)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class PensionInbox extends DeepLink {
        public static final int $stable = 8;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PensionInbox(Uri uri) {
            super(uri, null);
            Intrinsics.checkNotNullParameter(uri, "uri");
        }
    }

    /* compiled from: DeepLink.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/router/DeepLink$PersonalDetailsUpdate;", "Lcom/moneyfarm/router/DeepLink;", "uri", "Landroid/net/Uri;", "<init>", "(Landroid/net/Uri;)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class PersonalDetailsUpdate extends DeepLink {
        public static final int $stable = 8;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PersonalDetailsUpdate(Uri uri) {
            super(uri, null);
            Intrinsics.checkNotNullParameter(uri, "uri");
        }
    }

    /* compiled from: DeepLink.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u00078F¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0013\u0010\n\u001a\u0004\u0018\u00010\u00078F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\t¨\u0006\f"}, d2 = {"Lcom/moneyfarm/router/DeepLink$PortfolioApplication;", "Lcom/moneyfarm/router/DeepLink;", "uri", "Landroid/net/Uri;", "<init>", "(Landroid/net/Uri;)V", "applicationType", "", "getApplicationType", "()Ljava/lang/String;", "applicationId", "getApplicationId", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class PortfolioApplication extends DeepLink {
        public static final int $stable = 8;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PortfolioApplication(Uri uri) {
            super(uri, null);
            Intrinsics.checkNotNullParameter(uri, "uri");
        }

        public final String getApplicationType() {
            if (getUri().getPathSegments().size() <= 2) {
                return null;
            }
            List<String> pathSegments = getUri().getPathSegments();
            Intrinsics.checkNotNullExpressionValue(pathSegments, "getPathSegments(...)");
            return (String) CollectionsKt.getOrNull(pathSegments, 1);
        }

        public final String getApplicationId() {
            if (getUri().getPathSegments().size() > 2) {
                List<String> pathSegments = getUri().getPathSegments();
                Intrinsics.checkNotNullExpressionValue(pathSegments, "getPathSegments(...)");
                return (String) CollectionsKt.getOrNull(pathSegments, 2);
            }
            List<String> pathSegments2 = getUri().getPathSegments();
            Intrinsics.checkNotNullExpressionValue(pathSegments2, "getPathSegments(...)");
            return (String) CollectionsKt.getOrNull(pathSegments2, 1);
        }
    }

    /* compiled from: DeepLink.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u00078F¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/moneyfarm/router/DeepLink$PortfolioDetails;", "Lcom/moneyfarm/router/DeepLink;", "uri", "Landroid/net/Uri;", "<init>", "(Landroid/net/Uri;)V", "portfolioId", "", "getPortfolioId", "()Ljava/lang/String;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class PortfolioDetails extends DeepLink {
        public static final int $stable = 8;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PortfolioDetails(Uri uri) {
            super(uri, null);
            Intrinsics.checkNotNullParameter(uri, "uri");
        }

        public final String getPortfolioId() {
            List<String> pathSegments = getUri().getPathSegments();
            Intrinsics.checkNotNullExpressionValue(pathSegments, "getPathSegments(...)");
            return (String) CollectionsKt.getOrNull(pathSegments, 1);
        }
    }

    /* compiled from: DeepLink.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078F¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/router/DeepLink$PortfolioInsight;", "Lcom/moneyfarm/router/DeepLink;", "uri", "Landroid/net/Uri;", "<init>", "(Landroid/net/Uri;)V", "portfolioIds", "", "", "getPortfolioIds", "()Ljava/util/List;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class PortfolioInsight extends DeepLink {
        public static final int $stable = 8;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PortfolioInsight(Uri uri) {
            super(uri, null);
            Intrinsics.checkNotNullParameter(uri, "uri");
        }

        public final List<String> getPortfolioIds() {
            String queryParameter = getUri().getQueryParameter("portfolioId");
            if (queryParameter != null) {
                return StringsKt.split$default((CharSequence) queryParameter, new char[]{AbstractJsonLexerKt.COMMA}, false, 0, 6, (Object) null);
            }
            return null;
        }
    }

    /* compiled from: DeepLink.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0006\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/moneyfarm/router/DeepLink$Product;", "Lcom/moneyfarm/router/DeepLink;", "uri", "Landroid/net/Uri;", "<init>", "(Landroid/net/Uri;)V", "productId", "", "getProductId", "()Ljava/lang/String;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Product extends DeepLink {
        public static final int $stable = 8;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Product(Uri uri) {
            super(uri, null);
            Intrinsics.checkNotNullParameter(uri, "uri");
        }

        public final String getProductId() {
            return CollectionsKt.joinToString$default(getUri().getPathSegments().subList(1, getUri().getPathSegments().size()), DomExceptionUtils.SEPARATOR, null, null, 0, null, null, 62, null);
        }
    }

    /* compiled from: DeepLink.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0006\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/moneyfarm/router/DeepLink$ProductShareInvesting;", "Lcom/moneyfarm/router/DeepLink;", "uri", "Landroid/net/Uri;", "<init>", "(Landroid/net/Uri;)V", "productId", "", "getProductId", "()Ljava/lang/String;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class ProductShareInvesting extends DeepLink {
        public static final int $stable = 8;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ProductShareInvesting(Uri uri) {
            super(uri, null);
            Intrinsics.checkNotNullParameter(uri, "uri");
        }

        public final String getProductId() {
            List<String> pathSegments = getUri().getPathSegments();
            Intrinsics.checkNotNullExpressionValue(pathSegments, "getPathSegments(...)");
            return 2 < pathSegments.size() ? pathSegments.get(2) : "";
        }
    }

    /* compiled from: DeepLink.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u00078F¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/moneyfarm/router/DeepLink$RecommendationReview;", "Lcom/moneyfarm/router/DeepLink;", "uri", "Landroid/net/Uri;", "<init>", "(Landroid/net/Uri;)V", "portfolioId", "", "getPortfolioId", "()Ljava/lang/String;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class RecommendationReview extends DeepLink {
        public static final int $stable = 8;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RecommendationReview(Uri uri) {
            super(uri, null);
            Intrinsics.checkNotNullParameter(uri, "uri");
        }

        public final String getPortfolioId() {
            List<String> pathSegments = getUri().getPathSegments();
            Intrinsics.checkNotNullExpressionValue(pathSegments, "getPathSegments(...)");
            return (String) CollectionsKt.getOrNull(pathSegments, 1);
        }
    }

    /* compiled from: DeepLink.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/router/DeepLink$RequiredActions;", "Lcom/moneyfarm/router/DeepLink;", "uri", "Landroid/net/Uri;", "<init>", "(Landroid/net/Uri;)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class RequiredActions extends DeepLink {
        public static final int $stable = 8;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RequiredActions(Uri uri) {
            super(uri, null);
            Intrinsics.checkNotNullParameter(uri, "uri");
        }
    }

    /* compiled from: DeepLink.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/router/DeepLink$Security;", "Lcom/moneyfarm/router/DeepLink;", "uri", "Landroid/net/Uri;", "<init>", "(Landroid/net/Uri;)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Security extends DeepLink {
        public static final int $stable = 8;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Security(Uri uri) {
            super(uri, null);
            Intrinsics.checkNotNullParameter(uri, "uri");
        }
    }

    /* compiled from: DeepLink.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u00078F¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0013\u0010\n\u001a\u0004\u0018\u00010\u00078F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\tR\u0013\u0010\f\u001a\u0004\u0018\u00010\u00078F¢\u0006\u0006\u001a\u0004\b\r\u0010\t¨\u0006\u000e"}, d2 = {"Lcom/moneyfarm/router/DeepLink$SignUp;", "Lcom/moneyfarm/router/DeepLink;", "uri", "Landroid/net/Uri;", "<init>", "(Landroid/net/Uri;)V", "promoCode", "", "getPromoCode", "()Ljava/lang/String;", "intent", "getIntent", "journey", "getJourney", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class SignUp extends DeepLink {
        public static final int $stable = 8;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SignUp(Uri uri) {
            super(uri, null);
            Intrinsics.checkNotNullParameter(uri, "uri");
        }

        public final String getPromoCode() {
            return getUri().getQueryParameter("promocode");
        }

        public final String getIntent() {
            return getUri().getQueryParameter("intent");
        }

        public final String getJourney() {
            return getUri().getQueryParameter("journey");
        }
    }

    /* compiled from: DeepLink.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/router/DeepLink$SippTransferOnly;", "Lcom/moneyfarm/router/DeepLink;", "uri", "Landroid/net/Uri;", "<init>", "(Landroid/net/Uri;)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class SippTransferOnly extends DeepLink {
        public static final int $stable = 8;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SippTransferOnly(Uri uri) {
            super(uri, null);
            Intrinsics.checkNotNullParameter(uri, "uri");
        }
    }

    /* compiled from: DeepLink.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\bR\u0013\u0010\t\u001a\u0004\u0018\u00010\n8F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\r\u001a\u0004\u0018\u00010\n8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\fR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\n8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\u0011\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\bR\u0013\u0010\u0013\u001a\u0004\u0018\u00010\n8F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\f¨\u0006\u0015"}, d2 = {"Lcom/moneyfarm/router/DeepLink$Stories;", "Lcom/moneyfarm/router/DeepLink;", "uri", "Landroid/net/Uri;", "isInternal", "", "<init>", "(Landroid/net/Uri;Z)V", "()Z", "storyType", "", "getStoryType", "()Ljava/lang/String;", "product", "getProduct", "productDetailsType", "getProductDetailsType", "openFlow", "getOpenFlow", "portfolioId", "getPortfolioId", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Stories extends DeepLink {
        public static final int $stable = 8;
        private final boolean isInternal;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Stories(Uri uri, boolean z) {
            super(uri, null);
            Intrinsics.checkNotNullParameter(uri, "uri");
            this.isInternal = z;
        }

        /* renamed from: isInternal, reason: from getter */
        public final boolean getIsInternal() {
            return this.isInternal;
        }

        public final String getStoryType() {
            List<String> pathSegments = getUri().getPathSegments();
            Intrinsics.checkNotNullExpressionValue(pathSegments, "getPathSegments(...)");
            return (String) CollectionsKt.getOrNull(pathSegments, 1);
        }

        public final String getProduct() {
            List<String> pathSegments = getUri().getPathSegments();
            Intrinsics.checkNotNullExpressionValue(pathSegments, "getPathSegments(...)");
            return (String) CollectionsKt.getOrNull(pathSegments, 2);
        }

        public final String getProductDetailsType() {
            if (getUri().getPathSegments().size() < 3) {
                return null;
            }
            return CollectionsKt.joinToString$default(getUri().getPathSegments().subList(2, getUri().getPathSegments().size()), DomExceptionUtils.SEPARATOR, null, null, 0, null, null, 62, null);
        }

        public final boolean getOpenFlow() {
            return Boolean.parseBoolean(getUri().getQueryParameter("openFlow"));
        }

        public final String getPortfolioId() {
            return getUri().getQueryParameter("portfolioId");
        }
    }

    /* compiled from: DeepLink.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/router/DeepLink$TransferOnlyCart;", "Lcom/moneyfarm/router/DeepLink;", "uri", "Landroid/net/Uri;", "<init>", "(Landroid/net/Uri;)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class TransferOnlyCart extends DeepLink {
        public static final int $stable = 8;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TransferOnlyCart(Uri uri) {
            super(uri, null);
            Intrinsics.checkNotNullParameter(uri, "uri");
        }
    }

    /* compiled from: DeepLink.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0006\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/moneyfarm/router/DeepLink$UpdateJisaBeneficiary;", "Lcom/moneyfarm/router/DeepLink;", "uri", "Landroid/net/Uri;", "<init>", "(Landroid/net/Uri;)V", "portfolioId", "", "getPortfolioId", "()Ljava/lang/String;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class UpdateJisaBeneficiary extends DeepLink {
        public static final int $stable = 8;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UpdateJisaBeneficiary(Uri uri) {
            super(uri, null);
            Intrinsics.checkNotNullParameter(uri, "uri");
        }

        public final String getPortfolioId() {
            List<String> pathSegments = getUri().getPathSegments();
            Intrinsics.checkNotNullExpressionValue(pathSegments, "getPathSegments(...)");
            return 1 < pathSegments.size() ? pathSegments.get(1) : "";
        }
    }

    /* compiled from: DeepLink.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0006\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\t¨\u0006\f"}, d2 = {"Lcom/moneyfarm/router/DeepLink$InstrumentCorporateAction;", "Lcom/moneyfarm/router/DeepLink;", "uri", "Landroid/net/Uri;", "<init>", "(Landroid/net/Uri;)V", "instrumentId", "", "getInstrumentId", "()Ljava/lang/String;", CorporateActionDetailsActivity.CORPORATE_ACTION_ID, "getCorporateActionId", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class InstrumentCorporateAction extends DeepLink {
        public static final int $stable = 8;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public InstrumentCorporateAction(Uri uri) {
            super(uri, null);
            Intrinsics.checkNotNullParameter(uri, "uri");
        }

        public final String getInstrumentId() {
            String str = getUri().getPathSegments().get(1);
            Intrinsics.checkNotNullExpressionValue(str, "get(...)");
            return str;
        }

        public final String getCorporateActionId() {
            String str = getUri().getPathSegments().get(3);
            Intrinsics.checkNotNullExpressionValue(str, "get(...)");
            return str;
        }
    }

    /* compiled from: DeepLink.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0006\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/moneyfarm/router/DeepLink$RegularInvestmentPlan;", "Lcom/moneyfarm/router/DeepLink;", "uri", "Landroid/net/Uri;", "<init>", "(Landroid/net/Uri;)V", "productId", "", "getProductId", "()Ljava/lang/String;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class RegularInvestmentPlan extends DeepLink {
        public static final int $stable = 8;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RegularInvestmentPlan(Uri uri) {
            super(uri, null);
            Intrinsics.checkNotNullParameter(uri, "uri");
        }

        public final String getProductId() {
            String str = getUri().getPathSegments().get(1);
            Intrinsics.checkNotNullExpressionValue(str, "get(...)");
            return str;
        }
    }

    /* compiled from: DeepLink.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/router/DeepLink$WealthTiers;", "Lcom/moneyfarm/router/DeepLink;", "uri", "Landroid/net/Uri;", "<init>", "(Landroid/net/Uri;)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class WealthTiers extends DeepLink {
        public static final int $stable = 8;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public WealthTiers(Uri uri) {
            super(uri, null);
            Intrinsics.checkNotNullParameter(uri, "uri");
        }
    }

    /* compiled from: DeepLink.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0006\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\t¨\u0006\f"}, d2 = {"Lcom/moneyfarm/router/DeepLink$PortfolioOrder;", "Lcom/moneyfarm/router/DeepLink;", "uri", "Landroid/net/Uri;", "<init>", "(Landroid/net/Uri;)V", "portfolioId", "", "getPortfolioId", "()Ljava/lang/String;", "orderId", "getOrderId", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class PortfolioOrder extends DeepLink {
        public static final int $stable = 8;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PortfolioOrder(Uri uri) {
            super(uri, null);
            Intrinsics.checkNotNullParameter(uri, "uri");
        }

        public final String getPortfolioId() {
            String str = getUri().getPathSegments().get(1);
            Intrinsics.checkNotNullExpressionValue(str, "get(...)");
            return str;
        }

        public final String getOrderId() {
            String str = getUri().getPathSegments().get(3);
            Intrinsics.checkNotNullExpressionValue(str, "get(...)");
            return str;
        }
    }

    /* compiled from: DeepLink.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0006\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/moneyfarm/router/DeepLink$Screeb;", "Lcom/moneyfarm/router/DeepLink;", "uri", "Landroid/net/Uri;", "<init>", "(Landroid/net/Uri;)V", "extractUri", "getExtractUri", "()Landroid/net/Uri;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Screeb extends DeepLink {
        public static final int $stable = 8;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Screeb(Uri uri) {
            super(uri, null);
            Intrinsics.checkNotNullParameter(uri, "uri");
        }

        public final Uri getExtractUri() {
            return getUri();
        }
    }

    /* compiled from: DeepLink.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\b\u001a\u00020\t*\u00020\u0005H\u0002J\u0014\u0010\n\u001a\u0004\u0018\u00010\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005H\u0002J\u0012\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005R\u0014\u0010\u0004\u001a\u00020\u00058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000f²\u0006\f\u0010\u0010\u001a\u0004\u0018\u00010\u0005X\u008a\u0084\u0002²\u0006\f\u0010\u0011\u001a\u0004\u0018\u00010\u0005X\u008a\u0084\u0002"}, d2 = {"Lcom/moneyfarm/router/DeepLink$Companion;", "", "<init>", "()V", "screebScheme", "", "getScreebScheme", "()Ljava/lang/String;", "asUri", "Landroid/net/Uri;", "getDeepLink", "url", "parse", "Lcom/moneyfarm/router/DeepLink;", "deeplink", "app_playStoreRelease", "segment0", "segment1"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        private final String getScreebScheme() {
            return "screeb-f0f25d28-a7a8-4b14-92d7-6c35027e4ec0";
        }

        private final Uri asUri(String str) {
            return Uri.parse(BuildConfig.WEB_APP_URL + str);
        }

        private final String getDeepLink(String url) {
            String substringAfter$default;
            if (url == null) {
                return null;
            }
            if (StringsKt.startsWith$default(url, "moneyfarm://", false, 2, (Object) null)) {
                substringAfter$default = StringsKt.substringAfter$default(url, "moneyfarm://", (String) null, 2, (Object) null);
            } else {
                substringAfter$default = StringsKt.startsWith$default(url, "https://moneyfarm.go.link/", false, 2, (Object) null) ? StringsKt.substringAfter$default(url, "https://moneyfarm.go.link/", (String) null, 2, (Object) null) : null;
            }
            if (substringAfter$default != null) {
                return substringAfter$default;
            }
            Uri parse = Uri.parse(url);
            String host = parse.getHost();
            String path = parse.getPath();
            if (path == null) {
                return null;
            }
            Set<String> supported_schemes = RouteUtils.INSTANCE.getSUPPORTED_SCHEMES();
            ArrayList arrayList = new ArrayList();
            for (Object obj : supported_schemes) {
                String str = (String) obj;
                if (host == null || StringsKt.contains$default((CharSequence) host, (CharSequence) "moneyfarm.com", false, 2, (Object) null)) {
                    if (StringsKt.startsWith$default(path, DomExceptionUtils.SEPARATOR + str + DomExceptionUtils.SEPARATOR, false, 2, (Object) null)) {
                        arrayList.add(obj);
                    }
                }
            }
            Iterator it = arrayList.iterator();
            if (!it.hasNext()) {
                return null;
            }
            return StringsKt.substringAfter$default(url, DomExceptionUtils.SEPARATOR + ((String) it.next()) + DomExceptionUtils.SEPARATOR, (String) null, 2, (Object) null);
        }

        public final DeepLink parse(String deeplink) {
            final List<String> pathSegments;
            if (deeplink != null && StringsKt.startsWith$default(deeplink, getScreebScheme(), false, 2, (Object) null)) {
                return new Screeb(Uri.parse(deeplink));
            }
            String deepLink = getDeepLink(deeplink);
            Uri asUri = deepLink != null ? asUri(deepLink) : null;
            if (asUri != null && (pathSegments = asUri.getPathSegments()) != null) {
                Lazy lazy = LazyKt.lazy(new Function0() { // from class: com.moneyfarm.router.DeepLink$Companion$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        String parse$lambda$7$lambda$3;
                        parse$lambda$7$lambda$3 = DeepLink.Companion.parse$lambda$7$lambda$3(pathSegments);
                        return parse$lambda$7$lambda$3;
                    }
                });
                Lazy lazy2 = LazyKt.lazy(new Function0() { // from class: com.moneyfarm.router.DeepLink$Companion$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        String parse$lambda$7$lambda$5;
                        parse$lambda$7$lambda$5 = DeepLink.Companion.parse$lambda$7$lambda$5(pathSegments);
                        return parse$lambda$7$lambda$5;
                    }
                });
                if (Intrinsics.areEqual(parse$lambda$7$lambda$4(lazy), "activities")) {
                    return new Activities(asUri);
                }
                if (Intrinsics.areEqual(parse$lambda$7$lambda$4(lazy), "add-funds")) {
                    String parse$lambda$7$lambda$6 = parse$lambda$7$lambda$6(lazy2);
                    if (parse$lambda$7$lambda$6 != null) {
                        int hashCode = parse$lambda$7$lambda$6.hashCode();
                        if (hashCode != -2100598857) {
                            if (hashCode != -172220347) {
                                if (hashCode == 1121781064 && parse$lambda$7$lambda$6.equals("portfolio")) {
                                    return new FundingTopUp(asUri);
                                }
                            } else if (parse$lambda$7$lambda$6.equals("callback")) {
                                return new FundingCallback(asUri);
                            }
                        } else if (parse$lambda$7$lambda$6.equals(AppRoute.RouteToAddMoneyTopUp.AVAILABLE_CASH_SOURCE)) {
                            return new FundingTopUp(asUri);
                        }
                    }
                    return new FundingTopUp(asUri);
                }
                if (Intrinsics.areEqual(parse$lambda$7$lambda$4(lazy), "add-money")) {
                    String parse$lambda$7$lambda$62 = parse$lambda$7$lambda$6(lazy2);
                    return Intrinsics.areEqual(parse$lambda$7$lambda$62, "topup") ? new FundingTopUp(asUri) : Intrinsics.areEqual(parse$lambda$7$lambda$62, "transfer") ? new FundingTransfer(asUri) : new Funding(asUri);
                }
                if (Intrinsics.areEqual(parse$lambda$7$lambda$4(lazy), BookACallContext.KEY_ADVICE_CENTRE)) {
                    return new AdviceCentre(asUri);
                }
                if (Intrinsics.areEqual(parse$lambda$7$lambda$4(lazy), BookACallContext.KEY_APPLY_PROMO)) {
                    return new ApplyPromo(asUri);
                }
                if (Intrinsics.areEqual(parse$lambda$7$lambda$4(lazy), "blog")) {
                    return new Blog(asUri);
                }
                if (Intrinsics.areEqual(parse$lambda$7$lambda$4(lazy), "book-appointment")) {
                    return new BookAppointment(asUri);
                }
                if (Intrinsics.areEqual(parse$lambda$7$lambda$4(lazy), "buy-gs-product-flow") && asUri.getPathSegments().size() == 3) {
                    return new GsPurchase(asUri);
                }
                if (Intrinsics.areEqual(parse$lambda$7$lambda$4(lazy), "cart")) {
                    return new Cart(asUri);
                }
                if (Intrinsics.areEqual(parse$lambda$7$lambda$4(lazy), "chat")) {
                    return new Chat(asUri);
                }
                if (Intrinsics.areEqual(parse$lambda$7$lambda$4(lazy), "contact-us")) {
                    return new ContactUs(asUri);
                }
                if (Intrinsics.areEqual(parse$lambda$7$lambda$4(lazy), "create-portfolio")) {
                    String parse$lambda$7$lambda$63 = parse$lambda$7$lambda$6(lazy2);
                    return Intrinsics.areEqual(parse$lambda$7$lambda$63, AppRoute.ModalRouteContactUs.CALL_REASON_XO) ? new CreatePortfolioShareInvesting(asUri) : Intrinsics.areEqual(parse$lambda$7$lambda$63, AppRoute.ModalRouteContactUs.CALL_REASON_DISCRETIONARY) ? new CreatePortfolio(asUri) : new CreatePortfolio(asUri);
                }
                if (Intrinsics.areEqual(parse$lambda$7$lambda$4(lazy), BookACallContext.KEY_DASHBOARD)) {
                    return new Dashboard(asUri);
                }
                if (Intrinsics.areEqual(parse$lambda$7$lambda$4(lazy), "discover")) {
                    return new DiscoverXoProduct(asUri);
                }
                if (Intrinsics.areEqual(parse$lambda$7$lambda$4(lazy), "discover-stocks") && Intrinsics.areEqual(parse$lambda$7$lambda$6(lazy2), "portfolio")) {
                    return new DiscoverXoPortfolio(asUri);
                }
                if (Intrinsics.areEqual(parse$lambda$7$lambda$4(lazy), "documents")) {
                    return new Documents(asUri);
                }
                if (Intrinsics.areEqual(parse$lambda$7$lambda$4(lazy), BookACallContext.KEY_EXPLORE)) {
                    return new Explore(asUri);
                }
                if (Intrinsics.areEqual(parse$lambda$7$lambda$4(lazy), "find-check-transfer")) {
                    return new FindCheckTransfer(asUri);
                }
                if (Intrinsics.areEqual(parse$lambda$7$lambda$4(lazy), "funding-details")) {
                    return new FundingDetails(asUri);
                }
                if (Intrinsics.areEqual(parse$lambda$7$lambda$4(lazy), "gs-product") && Intrinsics.areEqual(parse$lambda$7$lambda$6(lazy2), "selection")) {
                    return new GsProductSelection(asUri);
                }
                if (Intrinsics.areEqual(parse$lambda$7$lambda$4(lazy), "inbox")) {
                    return new Inbox(asUri);
                }
                if (Intrinsics.areEqual(parse$lambda$7$lambda$4(lazy), "insights")) {
                    return new PortfolioInsight(asUri);
                }
                if (Intrinsics.areEqual(parse$lambda$7$lambda$4(lazy), "internal-url")) {
                    return new InternalUrl(asUri);
                }
                if (Intrinsics.areEqual(parse$lambda$7$lambda$4(lazy), "invite")) {
                    return new Invite(asUri);
                }
                if (Intrinsics.areEqual(parse$lambda$7$lambda$4(lazy), "mini-onboarding")) {
                    return new MiniOnboarding(asUri);
                }
                if (Intrinsics.areEqual(parse$lambda$7$lambda$4(lazy), "onboarding")) {
                    return Intrinsics.areEqual(parse$lambda$7$lambda$6(lazy2), "callback") ? new OnboardingCallback(asUri) : new Onboarding(asUri);
                }
                if (Intrinsics.areEqual(parse$lambda$7$lambda$4(lazy), "payments")) {
                    return new FundingDetails(asUri);
                }
                if (Intrinsics.areEqual(parse$lambda$7$lambda$4(lazy), "pension-inbox")) {
                    return new PensionInbox(asUri);
                }
                if (Intrinsics.areEqual(parse$lambda$7$lambda$4(lazy), "personalDetailsUpdate")) {
                    return new PersonalDetailsUpdate(asUri);
                }
                if (Intrinsics.areEqual(parse$lambda$7$lambda$4(lazy), "portfolio-application")) {
                    return new PortfolioApplication(asUri);
                }
                if (Intrinsics.areEqual(parse$lambda$7$lambda$4(lazy), "portfolio-details")) {
                    return new PortfolioDetails(asUri);
                }
                if (Intrinsics.areEqual(parse$lambda$7$lambda$4(lazy), "product")) {
                    return Intrinsics.areEqual(parse$lambda$7$lambda$6(lazy2), AppRoute.ModalRouteContactUs.CALL_REASON_XO) ? new ProductShareInvesting(asUri) : new Product(asUri);
                }
                if (Intrinsics.areEqual(parse$lambda$7$lambda$4(lazy), "recommendation-review")) {
                    return new RecommendationReview(asUri);
                }
                if (Intrinsics.areEqual(parse$lambda$7$lambda$4(lazy), "required-actions")) {
                    return new RequiredActions(asUri);
                }
                if (Intrinsics.areEqual(parse$lambda$7$lambda$4(lazy), "settings") && Intrinsics.areEqual(parse$lambda$7$lambda$6(lazy2), "security")) {
                    return new Security(asUri);
                }
                if (Intrinsics.areEqual(parse$lambda$7$lambda$4(lazy), "sign-up")) {
                    return new SignUp(asUri);
                }
                if (Intrinsics.areEqual(parse$lambda$7$lambda$4(lazy), "sipp-transfer-only")) {
                    return new SippTransferOnly(asUri);
                }
                if (Intrinsics.areEqual(parse$lambda$7$lambda$4(lazy), "stories")) {
                    return new Stories(asUri, false);
                }
                if (Intrinsics.areEqual(parse$lambda$7$lambda$4(lazy), "story")) {
                    return new Stories(asUri, true);
                }
                if (Intrinsics.areEqual(parse$lambda$7$lambda$4(lazy), "transfer-only-cart")) {
                    return new TransferOnlyCart(asUri);
                }
                if (Intrinsics.areEqual(parse$lambda$7$lambda$4(lazy), "transfer-portfolio")) {
                    return Intrinsics.areEqual(parse$lambda$7$lambda$6(lazy2), AppRoute.ModalRouteContactUs.CALL_REASON_XO) ? new FundingTransferShareInvesting(asUri) : new FundingTransfer(asUri);
                }
                if (Intrinsics.areEqual(parse$lambda$7$lambda$4(lazy), "update-jisa-beneficiary")) {
                    return new UpdateJisaBeneficiary(asUri);
                }
                if (Intrinsics.areEqual(parse$lambda$7$lambda$4(lazy), "user-account") && Intrinsics.areEqual(parse$lambda$7$lambda$6(lazy2), "fees")) {
                    return new Account(asUri);
                }
                if (Intrinsics.areEqual(parse$lambda$7$lambda$4(lazy), "instruments") && pathSegments.size() == 4 && Intrinsics.areEqual(pathSegments.get(2), "corporate-actions")) {
                    return new InstrumentCorporateAction(asUri);
                }
                if (Intrinsics.areEqual(parse$lambda$7$lambda$4(lazy), "regular-investment-plan")) {
                    return new RegularInvestmentPlan(asUri);
                }
                if (Intrinsics.areEqual(parse$lambda$7$lambda$4(lazy), "wealth-tiers")) {
                    return new WealthTiers(asUri);
                }
                if (Intrinsics.areEqual(parse$lambda$7$lambda$4(lazy), "portfolio")) {
                    return new PortfolioOrder(asUri);
                }
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String parse$lambda$7$lambda$3(List list) {
            return (String) CollectionsKt.getOrNull(list, 0);
        }

        private static final String parse$lambda$7$lambda$4(Lazy<String> lazy) {
            return lazy.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String parse$lambda$7$lambda$5(List list) {
            return (String) CollectionsKt.getOrNull(list, 1);
        }

        private static final String parse$lambda$7$lambda$6(Lazy<String> lazy) {
            return lazy.getValue();
        }
    }
}
