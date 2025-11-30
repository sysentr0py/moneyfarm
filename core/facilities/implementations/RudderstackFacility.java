package com.moneyfarm.core.facilities.implementations;

import android.app.Application;
import android.content.ContentResolver;
import android.content.res.Configuration;
import android.net.Uri;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.adjust.sdk.Adjust;
import com.adjust.sdk.AdjustDeeplink;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.moneyfarm.BuildConfig;
import com.moneyfarm.core.facilities.featureproviding.Feature;
import com.moneyfarm.core.facilities.featureproviding.FeatureProviders;
import com.moneyfarm.core.facilities.implementations.rudderstack.firebase.FirebaseIntegrationFactory;
import com.moneyfarm.core.facilities.tracking.ITrackableEvent;
import com.moneyfarm.core.facilities.tracking.ITracker;
import com.moneyfarm.core.facilities.tracking.TrackableEvent;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.core.facilities.tracking.TrackingUtilities;
import com.moneyfarm.core.facilities.tracking.TrackingUtilitiesImpl;
import com.moneyfarm.core.utils.PreferencesManager;
import com.moneyfarm.data.network.model.MfError;
import com.moneyfarm.data.p002enum.InvestmentStyleKt;
import com.moneyfarm.data.p002enum.PortfolioType;
import com.moneyfarm.data.p002enum.TalkToUsMode;
import com.moneyfarm.data.publicApi.InvestmentTypeKt;
import com.moneyfarm.domain.entities.BookACallContext;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.DetailedInstrumentEntity;
import com.moneyfarm.domain.entities.product.ProductEntity;
import com.moneyfarm.domain.entities.user.UserEntity;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.instrument.InstrumentUtils;
import com.moneyfarm.sections.newproductintro.ProductIntroRoute;
import com.moneyfarm.sections.newproductintro.ProductIntroType;
import com.moneyfarm.sections.newproductintro.detail.data.ProductIntroLifeInsurance;
import com.rudderstack.android.integration.adjust.AdjustIntegrationFactory;
import com.rudderstack.android.sdk.core.MessageType;
import com.rudderstack.android.sdk.core.ReportManager;
import com.rudderstack.android.sdk.core.RudderClient;
import com.rudderstack.android.sdk.core.RudderConfig;
import com.rudderstack.android.sdk.core.RudderIntegration;
import com.rudderstack.android.sdk.core.RudderProperty;
import com.rudderstack.android.sdk.core.RudderTraits;
import com.salesforce.marketingcloud.UrlHandler;
import com.salesforce.marketingcloud.messages.iam.j;
import io.sentry.ProfileChunk;
import io.sentry.SentryBaseEvent;
import io.sentry.protocol.Message;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.internal.ProgressionUtilKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.text.lookup.StringLookupFactory;

/* compiled from: RudderstackFacility.kt */
@Metadata(d1 = {"\u0000\u008c\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010%\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 ^2\u00020\u00012\u00020\u0002:\u0001^B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nB\u0019\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\u000bJ:\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\r2\b\u0010\u0015\u001a\u0004\u0018\u00010\r2\u0014\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0017H\u0016J\u001a\u0010\u0019\u001a\u00020\u00112\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J3\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u001f2\u0016\u0010 \u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00180!\"\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0002\u0010\"J\u0010\u0010#\u001a\u00020\u00112\u0006\u0010$\u001a\u00020%H\u0016J\u001a\u0010&\u001a\u00020\u00112\u0006\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010\rH\u0016J\u0012\u0010*\u001a\u00020\u00112\b\u0010+\u001a\u0004\u0018\u00010,H\u0016J\u0018\u0010-\u001a\u00020\u00112\u000e\u0010.\u001a\n\u0018\u00010/j\u0004\u0018\u0001`0H\u0016J\u0010\u00101\u001a\u00020\u00112\u0006\u00102\u001a\u000203H\u0016J\b\u00104\u001a\u00020\u0011H\u0016J\u0012\u00105\u001a\u00020\u00112\b\u0010+\u001a\u0004\u0018\u000106H\u0016JB\u00107\u001a\u00020\u00112\u0006\u0010$\u001a\u00020\r2\u0006\u00108\u001a\u00020\r2\u0006\u00109\u001a\u00020\r2\u0006\u0010:\u001a\u00020\r2\u0018\b\u0002\u0010;\u001a\u0012\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u0018\u0018\u00010\u0017H\u0002J\f\u0010<\u001a\u00020\r*\u00020=H\u0002J\u000e\u0010<\u001a\u00020\r*\u0004\u0018\u00010>H\u0002J\u000e\u0010?\u001a\u00020\r*\u0004\u0018\u00010>H\u0002J\u000e\u0010@\u001a\u00020\r*\u0004\u0018\u00010>H\u0002J\f\u0010@\u001a\u00020\r*\u00020AH\u0002J\f\u0010<\u001a\u00020\r*\u00020BH\u0002J\f\u0010:\u001a\u00020\r*\u00020CH\u0002J\f\u0010<\u001a\u00020\r*\u00020DH\u0002J\f\u0010@\u001a\u00020\r*\u00020DH\u0002J\f\u0010<\u001a\u00020\r*\u00020EH\u0002J\f\u0010@\u001a\u00020\r*\u00020EH\u0002J\f\u0010<\u001a\u00020\r*\u00020FH\u0002J\f\u0010@\u001a\u00020\r*\u00020FH\u0002J\f\u0010<\u001a\u00020\r*\u00020GH\u0002J\f\u0010H\u001a\u00020\r*\u00020IH\u0002J\f\u0010J\u001a\u00020\r*\u00020IH\u0002J\f\u0010H\u001a\u00020\r*\u00020KH\u0002J\f\u0010H\u001a\u00020\r*\u00020LH\u0002J\f\u0010H\u001a\u00020\r*\u00020MH\u0002J\f\u0010<\u001a\u00020\r*\u00020NH\u0002J\f\u0010@\u001a\u00020\r*\u00020NH\u0002J\f\u0010<\u001a\u00020\r*\u00020OH\u0002J\f\u0010@\u001a\u00020\r*\u00020OH\u0002J\f\u0010<\u001a\u00020\r*\u00020PH\u0002J\f\u0010@\u001a\u00020\r*\u00020PH\u0002J\f\u0010<\u001a\u00020\r*\u00020QH\u0002J\f\u0010@\u001a\u00020\r*\u00020QH\u0002J\f\u0010<\u001a\u00020\r*\u00020RH\u0002J\f\u0010@\u001a\u00020\r*\u00020RH\u0002J\f\u0010<\u001a\u00020\r*\u00020SH\u0002J\f\u0010@\u001a\u00020\r*\u00020SH\u0002J\f\u0010<\u001a\u00020\r*\u00020TH\u0002J\f\u0010@\u001a\u00020\r*\u00020TH\u0002J\f\u0010<\u001a\u00020\r*\u00020UH\u0002J\f\u0010@\u001a\u00020\r*\u00020UH\u0002J\f\u0010<\u001a\u00020\r*\u00020VH\u0002J\f\u0010@\u001a\u00020\r*\u00020VH\u0002J\f\u0010<\u001a\u00020\r*\u00020WH\u0002J\f\u0010@\u001a\u00020\r*\u00020WH\u0002J\f\u0010<\u001a\u00020\r*\u00020XH\u0002J\f\u0010@\u001a\u00020\r*\u00020XH\u0002J\f\u0010<\u001a\u00020\r*\u00020YH\u0002J\f\u0010<\u001a\u00020\r*\u00020ZH\u0002J\f\u0010@\u001a\u00020\r*\u00020YH\u0002J\f\u0010@\u001a\u00020\r*\u00020ZH\u0002J1\u0010[\u001a\u001a\u0012\u0004\u0012\u00020\r\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00180\u00170\\2\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0096\u0001JS\u0010]\u001a\u001a\u0012\u0004\u0012\u00020\r\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00180\u00170\\2\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\r2\b\u0010\u0015\u001a\u0004\u0018\u00010\r2\u0014\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0017H\u0096\u0001R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006_"}, d2 = {"Lcom/moneyfarm/core/facilities/implementations/RudderstackFacility;", "Lcom/moneyfarm/core/facilities/tracking/ITracker;", "Lcom/moneyfarm/core/facilities/tracking/TrackingUtilities;", "client", "Lcom/rudderstack/android/sdk/core/RudderClient;", ProductIntroRoute.ProductIntroConfirmation.APPLICATION, "Landroid/app/Application;", "preferencesManager", "Lcom/moneyfarm/core/utils/PreferencesManager;", "<init>", "(Lcom/rudderstack/android/sdk/core/RudderClient;Landroid/app/Application;Lcom/moneyfarm/core/utils/PreferencesManager;)V", "(Landroid/app/Application;Lcom/moneyfarm/core/utils/PreferencesManager;)V", "lastScreen", "", "lastScreenDescription", "platform", "trackScreen", "", MessageType.SCREEN, "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "screenId", "description", "extras", "", "", "trackUser", SentryBaseEvent.JsonKeys.USER, "Lcom/moneyfarm/domain/entities/user/UserEntity;", "isNew", "", "getParams", "", Message.JsonKeys.PARAMS, "", "([Ljava/lang/Object;)Ljava/util/Map;", "trackEvent", "event", "Lcom/moneyfarm/core/facilities/tracking/ITrackableEvent;", "trackLog", "level", "", "text", "trackError", "error", "Lcom/moneyfarm/data/network/model/MfError;", "trackException", "throwable", "Ljava/lang/Exception;", "Lkotlin/Exception;", "trackDeeplink", "uri", "Landroid/net/Uri;", "reset", "trackErrorMfErrorEntity", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", MessageType.TRACK, "category", UrlHandler.ACTION, "label", "customParams", "trackingName", "Lcom/moneyfarm/data/enum/PortfolioType;", "Lcom/moneyfarm/data/enum/TalkToUsMode;", "trackingAction", "trackingLabel", "Lcom/moneyfarm/core/facilities/tracking/TrackableEvent$CuratedContent;", "Lcom/moneyfarm/core/facilities/tracking/TrackableEvent$ActivityFilterApplied;", "Lcom/moneyfarm/core/facilities/tracking/TrackableEvent$ExploreInvestmentOptionsSelected$Type;", "Lcom/moneyfarm/core/facilities/tracking/TrackableEvent$ExploreInvestmentOptionsSelected;", "Lcom/moneyfarm/core/facilities/tracking/TrackableEvent$ExploreStoryViewed;", "Lcom/moneyfarm/core/facilities/tracking/TrackableEvent$WizardEventStoryViewed;", "Lcom/moneyfarm/domain/entities/product/ProductEntity;", "trackingKey", "Lcom/moneyfarm/sections/newproductintro/ProductIntroType;", "trackingKeyFaq", "Lcom/moneyfarm/core/facilities/tracking/TrackableEvent$ProductListFaqItemStarted$Type;", "Lcom/moneyfarm/core/facilities/tracking/TrackableEvent$ProductListFaqMoreStarted$Type;", "Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$InstrumentProductType;", "Lcom/moneyfarm/core/facilities/tracking/TrackableEvent$ProductDetailsConsultantStarted;", "Lcom/moneyfarm/core/facilities/tracking/TrackableEvent$ProductDetailsFaqItemStarted;", "Lcom/moneyfarm/core/facilities/tracking/TrackableEvent$ProductDetailsFaqMoreStarted;", "Lcom/moneyfarm/core/facilities/tracking/TrackableEvent$ProductDetailsFeesView;", "Lcom/moneyfarm/core/facilities/tracking/TrackableEvent$ProductDetailsPerformanceStarted;", "Lcom/moneyfarm/core/facilities/tracking/TrackableEvent$ProductDetailsStarted;", "Lcom/moneyfarm/core/facilities/tracking/TrackableEvent$ProductDetailsStoryView;", "Lcom/moneyfarm/core/facilities/tracking/TrackableEvent$ProductListConsultantStarted;", "Lcom/moneyfarm/core/facilities/tracking/TrackableEvent$ProductListFaqItemStarted;", "Lcom/moneyfarm/core/facilities/tracking/TrackableEvent$ProductListFaqMoreStarted;", "Lcom/moneyfarm/core/facilities/tracking/TrackableEvent$ProductListPerformanceStarted;", "Lcom/moneyfarm/core/facilities/tracking/TrackableEvent$AdviceAndExecutionProductDetailsFaqItemStarted;", "Lcom/moneyfarm/core/facilities/tracking/TrackableEvent$AdviceAndExecutionProductDetailsFaqMoreStarted;", "getTrackUserParams", "Lkotlin/Pair;", "getTrackableScreenParams", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class RudderstackFacility implements ITracker, TrackingUtilities {
    private final /* synthetic */ TrackingUtilitiesImpl $$delegate_0;
    private final Application application;
    private final RudderClient client;
    private String lastScreen;
    private String lastScreenDescription;
    private String platform;
    private final PreferencesManager preferencesManager;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: RudderstackFacility.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$10;
        public static final /* synthetic */ int[] $EnumSwitchMapping$11;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;
        public static final /* synthetic */ int[] $EnumSwitchMapping$3;
        public static final /* synthetic */ int[] $EnumSwitchMapping$4;
        public static final /* synthetic */ int[] $EnumSwitchMapping$5;
        public static final /* synthetic */ int[] $EnumSwitchMapping$6;
        public static final /* synthetic */ int[] $EnumSwitchMapping$7;
        public static final /* synthetic */ int[] $EnumSwitchMapping$8;
        public static final /* synthetic */ int[] $EnumSwitchMapping$9;

        static {
            int[] iArr = new int[TrackableEvent.OpenFromService.Service.values().length];
            try {
                iArr[TrackableEvent.OpenFromService.Service.None.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TrackableEvent.OpenFromService.Service.DeepLink.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TrackableEvent.OpenFromService.Service.PushNotification.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[PortfolioType.values().length];
            try {
                iArr2[PortfolioType.GIA.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[PortfolioType.ISA.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[PortfolioType.JISA.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[PortfolioType.SIPPv2.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[PortfolioType.SIPP.ordinal()] = 5;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[PortfolioType.PIP.ordinal()] = 6;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[PortfolioType.LIFE_INSURANCE.ordinal()] = 7;
            } catch (NoSuchFieldError unused10) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[TalkToUsMode.values().length];
            try {
                iArr3[TalkToUsMode.CHAT.ordinal()] = 1;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr3[TalkToUsMode.PHONE.ordinal()] = 2;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr3[TalkToUsMode.EMAIL.ordinal()] = 3;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr3[TalkToUsMode.BOOK_CALL.ordinal()] = 4;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr3[TalkToUsMode.BOOK_GROUP_SESSION.ordinal()] = 5;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr3[TalkToUsMode.FAQs.ordinal()] = 6;
            } catch (NoSuchFieldError unused16) {
            }
            $EnumSwitchMapping$2 = iArr3;
            int[] iArr4 = new int[TrackableEvent.CuratedContent.Type.values().length];
            try {
                iArr4[TrackableEvent.CuratedContent.Type.Viewed.ordinal()] = 1;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr4[TrackableEvent.CuratedContent.Type.Clicked.ordinal()] = 2;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr4[TrackableEvent.CuratedContent.Type.Snoozed.ordinal()] = 3;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr4[TrackableEvent.CuratedContent.Type.Dismissed.ordinal()] = 4;
            } catch (NoSuchFieldError unused20) {
            }
            $EnumSwitchMapping$3 = iArr4;
            int[] iArr5 = new int[TrackableEvent.ActivityFilterApplied.Type.values().length];
            try {
                iArr5[TrackableEvent.ActivityFilterApplied.Type.Destination.ordinal()] = 1;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr5[TrackableEvent.ActivityFilterApplied.Type.Category.ordinal()] = 2;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr5[TrackableEvent.ActivityFilterApplied.Type.Date.ordinal()] = 3;
            } catch (NoSuchFieldError unused23) {
            }
            $EnumSwitchMapping$4 = iArr5;
            int[] iArr6 = new int[TrackableEvent.ExploreInvestmentOptionsSelected.Type.values().length];
            try {
                iArr6[TrackableEvent.ExploreInvestmentOptionsSelected.Type.ManagedPortfolios.ordinal()] = 1;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr6[TrackableEvent.ExploreInvestmentOptionsSelected.Type.ShareInvesting.ordinal()] = 2;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr6[TrackableEvent.ExploreInvestmentOptionsSelected.Type.Pension.ordinal()] = 3;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr6[TrackableEvent.ExploreInvestmentOptionsSelected.Type.GuidedJourney.ordinal()] = 4;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                iArr6[TrackableEvent.ExploreInvestmentOptionsSelected.Type.IsaCash.ordinal()] = 5;
            } catch (NoSuchFieldError unused28) {
            }
            $EnumSwitchMapping$5 = iArr6;
            int[] iArr7 = new int[TrackableEvent.ExploreStoryViewed.Story.values().length];
            try {
                iArr7[TrackableEvent.ExploreStoryViewed.Story.WhyGIA.ordinal()] = 1;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                iArr7[TrackableEvent.ExploreStoryViewed.Story.WhyISA.ordinal()] = 2;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                iArr7[TrackableEvent.ExploreStoryViewed.Story.WhyJISA.ordinal()] = 3;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                iArr7[TrackableEvent.ExploreStoryViewed.Story.WhyMoneyfarm.ordinal()] = 4;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                iArr7[TrackableEvent.ExploreStoryViewed.Story.WhyPIP.ordinal()] = 5;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                iArr7[TrackableEvent.ExploreStoryViewed.Story.WhySIPP.ordinal()] = 6;
            } catch (NoSuchFieldError unused34) {
            }
            $EnumSwitchMapping$6 = iArr7;
            int[] iArr8 = new int[TrackableEvent.WizardEventStoryViewed.Story.values().length];
            try {
                iArr8[TrackableEvent.WizardEventStoryViewed.Story.PortfolioPreviewWhyGIA.ordinal()] = 1;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                iArr8[TrackableEvent.WizardEventStoryViewed.Story.PortfolioPreviewWhyISA.ordinal()] = 2;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                iArr8[TrackableEvent.WizardEventStoryViewed.Story.PortfolioPreviewWhyJISA.ordinal()] = 3;
            } catch (NoSuchFieldError unused37) {
            }
            try {
                iArr8[TrackableEvent.WizardEventStoryViewed.Story.PortfolioPreviewWhyMoneyfarm.ordinal()] = 4;
            } catch (NoSuchFieldError unused38) {
            }
            try {
                iArr8[TrackableEvent.WizardEventStoryViewed.Story.PortfolioPreviewWhyPIP.ordinal()] = 5;
            } catch (NoSuchFieldError unused39) {
            }
            try {
                iArr8[TrackableEvent.WizardEventStoryViewed.Story.PortfolioPreviewWhySIPP.ordinal()] = 6;
            } catch (NoSuchFieldError unused40) {
            }
            $EnumSwitchMapping$7 = iArr8;
            int[] iArr9 = new int[ProductIntroType.values().length];
            try {
                iArr9[ProductIntroType.GIA.ordinal()] = 1;
            } catch (NoSuchFieldError unused41) {
            }
            try {
                iArr9[ProductIntroType.GIA_XO.ordinal()] = 2;
            } catch (NoSuchFieldError unused42) {
            }
            try {
                iArr9[ProductIntroType.GIA_ADVICE_AND_EXECUTION.ordinal()] = 3;
            } catch (NoSuchFieldError unused43) {
            }
            try {
                iArr9[ProductIntroType.ISA.ordinal()] = 4;
            } catch (NoSuchFieldError unused44) {
            }
            try {
                iArr9[ProductIntroType.ISA_CASH.ordinal()] = 5;
            } catch (NoSuchFieldError unused45) {
            }
            try {
                iArr9[ProductIntroType.ISA_XO.ordinal()] = 6;
            } catch (NoSuchFieldError unused46) {
            }
            try {
                iArr9[ProductIntroType.JISA.ordinal()] = 7;
            } catch (NoSuchFieldError unused47) {
            }
            try {
                iArr9[ProductIntroType.LIFE_INSURANCE.ordinal()] = 8;
            } catch (NoSuchFieldError unused48) {
            }
            try {
                iArr9[ProductIntroType.PIP.ordinal()] = 9;
            } catch (NoSuchFieldError unused49) {
            }
            try {
                iArr9[ProductIntroType.SIPP.ordinal()] = 10;
            } catch (NoSuchFieldError unused50) {
            }
            try {
                iArr9[ProductIntroType.SIPPv2.ordinal()] = 11;
            } catch (NoSuchFieldError unused51) {
            }
            $EnumSwitchMapping$8 = iArr9;
            int[] iArr10 = new int[TrackableEvent.ProductListFaqItemStarted.Type.values().length];
            try {
                iArr10[TrackableEvent.ProductListFaqItemStarted.Type.ManagedPortfolios.ordinal()] = 1;
            } catch (NoSuchFieldError unused52) {
            }
            try {
                iArr10[TrackableEvent.ProductListFaqItemStarted.Type.ShareInvesting.ordinal()] = 2;
            } catch (NoSuchFieldError unused53) {
            }
            $EnumSwitchMapping$9 = iArr10;
            int[] iArr11 = new int[TrackableEvent.ProductListFaqMoreStarted.Type.values().length];
            try {
                iArr11[TrackableEvent.ProductListFaqMoreStarted.Type.ManagedPortfolios.ordinal()] = 1;
            } catch (NoSuchFieldError unused54) {
            }
            try {
                iArr11[TrackableEvent.ProductListFaqMoreStarted.Type.ShareInvesting.ordinal()] = 2;
            } catch (NoSuchFieldError unused55) {
            }
            $EnumSwitchMapping$10 = iArr11;
            int[] iArr12 = new int[DetailedInstrumentEntity.InstrumentProductType.values().length];
            try {
                iArr12[DetailedInstrumentEntity.InstrumentProductType.INCOME.ordinal()] = 1;
            } catch (NoSuchFieldError unused56) {
            }
            try {
                iArr12[DetailedInstrumentEntity.InstrumentProductType.GROWTH.ordinal()] = 2;
            } catch (NoSuchFieldError unused57) {
            }
            $EnumSwitchMapping$11 = iArr12;
        }
    }

    @Override // com.moneyfarm.core.facilities.tracking.TrackingUtilities
    public Pair<String, Map<String, Object>> getTrackUserParams(UserEntity user, boolean isNew) {
        Intrinsics.checkNotNullParameter(user, "user");
        return this.$$delegate_0.getTrackUserParams(user, isNew);
    }

    @Override // com.moneyfarm.core.facilities.tracking.TrackingUtilities
    public Pair<String, Map<String, Object>> getTrackableScreenParams(TrackableScreen screen, String screenId, String description, Map<String, ? extends Object> extras) {
        Intrinsics.checkNotNullParameter(screen, "screen");
        return this.$$delegate_0.getTrackableScreenParams(screen, screenId, description, extras);
    }

    @Override // com.moneyfarm.core.facilities.tracking.ITracker
    public void trackError(MfError error) {
    }

    @Override // com.moneyfarm.core.facilities.tracking.ITracker
    public void trackErrorMfErrorEntity(MfErrorEntity error) {
    }

    @Override // com.moneyfarm.core.facilities.tracking.ITracker
    public void trackException(Exception throwable) {
    }

    @Override // com.moneyfarm.core.facilities.tracking.ITracker
    public void trackLog(int level, String text) {
    }

    public RudderstackFacility(RudderClient client, Application application, PreferencesManager preferencesManager) {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(preferencesManager, "preferencesManager");
        this.$$delegate_0 = new TrackingUtilitiesImpl();
        this.client = client;
        this.application = application;
        this.preferencesManager = preferencesManager;
        preferencesManager.setGuestId(client.getAnonymousId());
    }

    @Override // com.moneyfarm.core.facilities.tracking.ITracker
    public Map<String, Object> getDeviceConfig(Configuration configuration, ContentResolver contentResolver, PreferencesManager preferencesManager) {
        return super.getDeviceConfig(configuration, contentResolver, preferencesManager);
    }

    /* compiled from: RudderstackFacility.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0007¨\u0006\f"}, d2 = {"Lcom/moneyfarm/core/facilities/implementations/RudderstackFacility$Companion;", "", "<init>", "()V", "getConfig", "Lcom/rudderstack/android/sdk/core/RudderConfig;", "builder", "Lcom/rudderstack/android/sdk/core/RudderConfig$Builder;", "dataPlaneUrl", "", "isDebug", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final RudderConfig getConfig(RudderConfig.Builder builder, String dataPlaneUrl, boolean isDebug) {
            Intrinsics.checkNotNullParameter(builder, "builder");
            Intrinsics.checkNotNullParameter(dataPlaneUrl, "dataPlaneUrl");
            RudderConfig.Builder withTrackLifecycleEvents = builder.withLogLevel(isDebug ? 2 : 0).withDataPlaneUrl(dataPlaneUrl).withFlushQueueSize(5).withSleepCount(15).withTrackDeepLinks(true).withNewLifecycleEvents(true).withTrackLifecycleEvents(true);
            RudderIntegration.Factory[] factoryArr = new RudderIntegration.Factory[2];
            factoryArr[0] = AdjustIntegrationFactory.FACTORY;
            factoryArr[1] = isDebug ? null : FirebaseIntegrationFactory.FACTORY;
            RudderConfig build = withTrackLifecycleEvents.withFactories(CollectionsKt.listOfNotNull((Object[]) factoryArr)).build();
            Intrinsics.checkNotNullExpressionValue(build, "build(...)");
            return build;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public RudderstackFacility(Application application, PreferencesManager preferencesManager) {
        this(r0, application, preferencesManager);
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(preferencesManager, "preferencesManager");
        RudderClient rudderClient = RudderClient.getInstance(application, BuildConfig.RUDDERSTACK_WRITE_KEY, INSTANCE.getConfig(new RudderConfig.Builder(), BuildConfig.RUDDERSTACK_DATA_PLANE_URL, false));
        Intrinsics.checkNotNullExpressionValue(rudderClient, "getInstance(...)");
    }

    @Override // com.moneyfarm.core.facilities.tracking.ITracker
    public void trackScreen(TrackableScreen screen, String screenId, String description, Map<String, ? extends Object> extras) {
        Intrinsics.checkNotNullParameter(screen, "screen");
        Pair<String, Map<String, Object>> trackableScreenParams = getTrackableScreenParams(screen, screenId, description, extras);
        String component1 = trackableScreenParams.component1();
        Map<String, Object> component2 = trackableScreenParams.component2();
        if (Intrinsics.areEqual(component1, this.lastScreen) && Intrinsics.areEqual(description, this.lastScreenDescription)) {
            return;
        }
        this.lastScreen = component1;
        this.lastScreenDescription = description;
        RudderClient rudderClient = this.client;
        RudderProperty rudderProperty = new RudderProperty();
        for (Map.Entry<String, Object> entry : component2.entrySet()) {
            rudderProperty.put(entry.getKey(), entry.getValue());
        }
        Unit unit = Unit.INSTANCE;
        rudderClient.screen(component1, rudderProperty);
    }

    @Override // com.moneyfarm.core.facilities.tracking.ITracker
    public void trackUser(UserEntity user, boolean isNew) {
        if (user == null) {
            return;
        }
        this.platform = user.getPlatform().name();
        Pair<String, Map<String, Object>> trackUserParams = getTrackUserParams(user, isNew);
        String component1 = trackUserParams.component1();
        Map<String, Object> component2 = trackUserParams.component2();
        if (isNew) {
            this.client.alias(component1);
        }
        RudderClient rudderClient = this.client;
        RudderTraits rudderTraits = new RudderTraits();
        for (Map.Entry<String, Object> entry : component2.entrySet()) {
            rudderTraits.put(entry.getKey(), entry.getValue());
        }
        if (FeatureProviders.INSTANCE.isEnabled(new Feature.MobileAccessibilityTracking())) {
            Object[] objArr = {this.application, this.preferencesManager};
            int i = 0;
            while (true) {
                if (i >= 2) {
                    List filterNotNull = ArraysKt.filterNotNull(objArr);
                    Object obj = filterNotNull.get(0);
                    Object obj2 = filterNotNull.get(1);
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type android.app.Application");
                    Application application = (Application) obj;
                    Configuration configuration = application.getResources().getConfiguration();
                    Intrinsics.checkNotNullExpressionValue(configuration, "getConfiguration(...)");
                    ContentResolver contentResolver = application.getContentResolver();
                    Intrinsics.checkNotNullExpressionValue(contentResolver, "getContentResolver(...)");
                    Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.moneyfarm.core.utils.PreferencesManager");
                    for (Map.Entry<String, Object> entry2 : getDeviceConfig(configuration, contentResolver, (PreferencesManager) obj2).entrySet()) {
                        rudderTraits.put(entry2.getKey(), entry2.getValue());
                    }
                } else if (objArr[i] == null) {
                    break;
                } else {
                    i++;
                }
            }
        }
        Unit unit = Unit.INSTANCE;
        rudderClient.identify(component1, rudderTraits, null);
    }

    private final Map<String, Object> getParams(Object... params) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int i = 0;
        int progressionLastElement = ProgressionUtilKt.getProgressionLastElement(0, params.length - 1, 2);
        if (progressionLastElement >= 0) {
            while (true) {
                Object obj = params[i];
                String str = obj instanceof String ? (String) obj : null;
                if (str == null) {
                    throw new IllegalArgumentException("Param key must be a String. Check your code!");
                }
                linkedHashMap.put(str, params[i + 1]);
                if (i == progressionLastElement) {
                    break;
                }
                i += 2;
            }
        }
        return linkedHashMap;
    }

    @Override // com.moneyfarm.core.facilities.tracking.ITracker
    public void trackEvent(ITrackableEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof TrackableEvent.Install) {
            track("app-install", "user-actions", "app-install", "User installed app on Android", getParams("version", String.valueOf(((TrackableEvent.Install) event).getVersion())));
            return;
        }
        if (event instanceof TrackableEvent.Update) {
            TrackableEvent.Update update = (TrackableEvent.Update) event;
            track("app-update", "user-actions", "app-update", "User updated app on Android", getParams("oldVersion", String.valueOf(update.getOldVersion()), "newVersion", String.valueOf(update.getNewVersion())));
            return;
        }
        if (event instanceof TrackableEvent.RegisteredForPushNotifications) {
            return;
        }
        Map<String, Object> map = null;
        if (event instanceof TrackableEvent.ResumeFromBackground) {
            trackEvent(new TrackableEvent.OpenFromService(null, null, 3, null));
            return;
        }
        String str = "";
        if (event instanceof TrackableEvent.OpenFromService) {
            TrackableEvent.OpenFromService openFromService = (TrackableEvent.OpenFromService) event;
            int i = WhenMappings.$EnumSwitchMapping$0[openFromService.getService().ordinal()];
            if (i == 1) {
                Unit unit = Unit.INSTANCE;
            } else if (i == 2) {
                map = getParams("openSource", "deepLink", "deeplink", openFromService.getUrl());
                Unit unit2 = Unit.INSTANCE;
                str = " a deep link";
            } else {
                if (i != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                map = getParams("openSource", "pushNotification");
                Unit unit3 = Unit.INSTANCE;
                str = " a push notification";
            }
            track("app-open", "user-actions", "app-open", "User opened app".concat(str), map);
            return;
        }
        if (event instanceof TrackableEvent.Back) {
            track$default(this, "back", "user-actions", "back", "User clicked back button on " + this.lastScreen, null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.IntroTryMoneyfarm) {
            track$default(this, "intro-try-mf", "intro", "intro-try-mf", "User tapped Try Moneyfarm", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.Signup) {
            TrackableEvent.Signup signup = (TrackableEvent.Signup) event;
            track("signup-" + this.platform, "authentication", "signup-" + this.platform, "User signed up", getParams("journey", signup.getJourney(), "intent", signup.getIntent()));
            return;
        }
        if (event instanceof TrackableEvent.Signout) {
            track$default(this, "signout", "authentication", "signout", "User signed out", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.Login) {
            track$default(this, "login-" + this.platform, "authentication", "login-" + this.platform, "User logged in", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.SelectCreatePortfolio) {
            TrackableEvent.SelectCreatePortfolio selectCreatePortfolio = (TrackableEvent.SelectCreatePortfolio) event;
            PortfolioType type = selectCreatePortfolio.getType();
            String str2 = "portfolio-" + (type != null ? trackingName(type) : null) + "-selected";
            PortfolioType type2 = selectCreatePortfolio.getType();
            String str3 = "portfolio-" + (type2 != null ? trackingName(type2) : null);
            PortfolioType type3 = selectCreatePortfolio.getType();
            track$default(this, str2, "portfolio-creation", str3, "User selected " + (type3 != null ? trackingName(type3) : null) + " portfolio", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.PortfolioApplicationCreated) {
            TrackableEvent.PortfolioApplicationCreated portfolioApplicationCreated = (TrackableEvent.PortfolioApplicationCreated) event;
            track$default(this, "portfolio-application-" + trackingName(portfolioApplicationCreated.getProduct()) + "-started", "onboarding", "portfolio-application-" + trackingName(portfolioApplicationCreated.getProduct()) + "-started", "User created a new " + trackingName(portfolioApplicationCreated.getProduct()) + " application", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.PortfolioApplicationStarted) {
            track$default(this, "application-started", "onboarding", "application-started", "User started an application: " + trackingName(((TrackableEvent.PortfolioApplicationStarted) event).getProduct()), null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.PortfolioPreviewFeeBracketsSelected) {
            track$default(this, "pf-preview-fee-brackets-selected", "user-actions", "pf-preview-fee-brackets-selected", "User clicked on the fee brackets on the portfolio preview", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.PortfolioPreviewFeeBreakdownSelected) {
            track$default(this, "pf-preview-fee-breakdown-selected", "user-actions", "pf-preview-fee-breakdown-selected", "User clicked on the fee breakdown on the portfolio preview", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.WizardEventAction) {
            TrackableEvent.WizardEventAction wizardEventAction = (TrackableEvent.WizardEventAction) event;
            String name = wizardEventAction.getEvent().getName();
            String str4 = name == null ? "" : name;
            String category = wizardEventAction.getEvent().getCategory();
            String str5 = category == null ? "" : category;
            String name2 = wizardEventAction.getEvent().getName();
            String str6 = name2 == null ? "" : name2;
            String label = wizardEventAction.getEvent().getLabel();
            track(str4, str5, str6, label == null ? "" : label, wizardEventAction.getEvent().getData());
            return;
        }
        if (event instanceof TrackableEvent.WizardEventGroup) {
            TrackableEvent.WizardEventGroup wizardEventGroup = (TrackableEvent.WizardEventGroup) event;
            String name3 = wizardEventGroup.getEvent().getName();
            String str7 = name3 == null ? "" : name3;
            String category2 = wizardEventGroup.getEvent().getCategory();
            String str8 = category2 == null ? "" : category2;
            String name4 = wizardEventGroup.getEvent().getName();
            String str9 = name4 == null ? "" : name4;
            String label2 = wizardEventGroup.getEvent().getLabel();
            track(str7, str8, str9, label2 == null ? "" : label2, wizardEventGroup.getEvent().getData());
            return;
        }
        if (event instanceof TrackableEvent.WizardEventStep) {
            TrackableEvent.WizardEventStep wizardEventStep = (TrackableEvent.WizardEventStep) event;
            String name5 = wizardEventStep.getEvent().getName();
            String str10 = name5 == null ? "" : name5;
            String category3 = wizardEventStep.getEvent().getCategory();
            String str11 = category3 == null ? "" : category3;
            String name6 = wizardEventStep.getEvent().getName();
            String str12 = name6 == null ? "" : name6;
            String label3 = wizardEventStep.getEvent().getLabel();
            track(str10, str11, str12, label3 == null ? "" : label3, wizardEventStep.getEvent().getData());
            return;
        }
        if (event instanceof TrackableEvent.WizardEventStoryViewed) {
            TrackableEvent.WizardEventStoryViewed wizardEventStoryViewed = (TrackableEvent.WizardEventStoryViewed) event;
            track$default(this, trackingName(wizardEventStoryViewed), "wizard-portfolioPreview-stories", trackingName(wizardEventStoryViewed), trackingLabel(wizardEventStoryViewed), null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.WizardLowFinancialKnowledge) {
            TrackableEvent.WizardLowFinancialKnowledge wizardLowFinancialKnowledge = (TrackableEvent.WizardLowFinancialKnowledge) event;
            track$default(this, wizardLowFinancialKnowledge.getWizardId() + "-low-financial-knowledge", wizardLowFinancialKnowledge.getWizardId(), wizardLowFinancialKnowledge.getWizardId() + "-low-financial-knowledge", wizardLowFinancialKnowledge.getWizardId() + "-low-financial-knowledge", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.WizardConsultantStarted) {
            TrackableEvent.WizardConsultantStarted wizardConsultantStarted = (TrackableEvent.WizardConsultantStarted) event;
            track$default(this, "wizard-" + wizardConsultantStarted.getContext() + "-consultant-started", "user-actions", "wizard-" + wizardConsultantStarted.getContext() + "-consultant-started", "User opened the consultant popup in the " + wizardConsultantStarted.getContext() + " wizard", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.BlogLink) {
            String url = ((TrackableEvent.BlogLink) event).getUrl();
            track$default(this, "blog-link", "user-actions", "blog-link", url == null ? "" : url, null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.BlogLinkShared) {
            track$default(this, "blog-link-shared", "user-actions", "blog-link-shared", "User pressed to share blog link " + ((TrackableEvent.BlogLinkShared) event).getUrl(), null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.DecreaseInvestment) {
            track$default(this, "decrease-investment-selected", "customer-actions", "decrease-investment-selected", "User click on decrease investment", null, 16, null);
            return;
        }
        if ((event instanceof TrackableEvent.DecreaseInvestmentConfirmed) || (event instanceof TrackableEvent.LiquidateInvestmentConfirmed)) {
            track$default(this, "decrease-investment-ok", "customer-actions", "decrease-investment-ok", "User confirm on decrease investment", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.EnabledTouchId) {
            TrackableEvent.EnabledTouchId enabledTouchId = (TrackableEvent.EnabledTouchId) event;
            track$default(this, (enabledTouchId.getEnabled() ? "enable" : "disable").concat("-touchid"), "user-actions", (enabledTouchId.getEnabled() ? "enable" : "disable").concat("-touchid"), "User " + (enabledTouchId.getEnabled() ? ReportManager.METADATA_GZIP_KEY_IS_ENABLED : ReportManager.LABEL_TYPE_DESTINATION_DISABLED) + " TouchID", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.EnabledPasscode) {
            TrackableEvent.EnabledPasscode enabledPasscode = (TrackableEvent.EnabledPasscode) event;
            track$default(this, (enabledPasscode.getEnabled() ? "enable" : "disable").concat("-passcode"), "user-actions", (enabledPasscode.getEnabled() ? "enable" : "disable").concat("-passcode"), "User " + (enabledPasscode.getEnabled() ? ReportManager.METADATA_GZIP_KEY_IS_ENABLED : ReportManager.LABEL_TYPE_DESTINATION_DISABLED) + " Passcode", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.PasscodeSetupPromptConfirmed) {
            track$default(this, "prompt-passcode-confirmed", "user-actions", "prompt-passcode-confirmed", "User confirmed passcode setup through the prompt", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.PasscodeSetupPromptSkipped) {
            track$default(this, "prompt-passcode-skipped", "user-actions", "prompt-passcode-skipped", "User skipped passcode setup through the prompt", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.PromoCodeInserted) {
            TrackableEvent.PromoCodeInserted promoCodeInserted = (TrackableEvent.PromoCodeInserted) event;
            track("promo-code-".concat(promoCodeInserted.getValid() ? "valid" : "invalid"), "terms-of-service", "promo-code-".concat(promoCodeInserted.getValid() ? "valid" : "invalid"), "User inserted a " + (promoCodeInserted.getValid() ? "valid" : "invalid") + " promo code", getParams("promocode", promoCodeInserted.getPromoCode()));
            return;
        }
        if (event instanceof TrackableEvent.ContactUs) {
            TrackableEvent.ContactUs contactUs = (TrackableEvent.ContactUs) event;
            track$default(this, trackingName(contactUs.getMode()), "support", trackingAction(contactUs.getMode()), trackingLabel(contactUs.getMode()), null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.RateApp) {
            track$default(this, "rate-app", "support", "rate-app", "User rated the app", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.Invite) {
            track$default(this, "invite-selected", "invite", "invite-selected", "User choose to invite friends", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.InviteSent) {
            String method = ((TrackableEvent.InviteSent) event).getMethod();
            if (method == null) {
                method = "unknown";
            }
            track("invite-ok", "invite", "invite-ok", "User sent an invite", getParams("method", method));
            return;
        }
        if (event instanceof TrackableEvent.NudgeFeesAddFundsCtaSelected) {
            track$default(this, "nudge-fees-add-funds-cta-selected", "nudges", "nudge-fees-add-funds-cta-selected", "Customer taps on the Add Funds cta", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.NudgeFeesAddFundsBreakdownCtaSelected) {
            track$default(this, "nudge-fees-add-funds-breakdown-cta-selected", "nudges", "nudge-fees-add-funds-breakdown-cta-selected", "Customer taps on the Add Funds cta from the breakdown fees page", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.NudgeFeesBillingRedirectCtaSelected) {
            track$default(this, "nudge-fees-billing-redirect-cta-selected", "nudges", "nudge-fees-billing-redirect-cta-selected", "Customer taps on the Show me how cta from the fees banner on the billing page", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.ActivityShowAll) {
            track$default(this, "activity-showAll-selected", "activity", "activity-showAll-selected", "Customer taps on show all button", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.ActivityFilterApplied) {
            TrackableEvent.ActivityFilterApplied activityFilterApplied = (TrackableEvent.ActivityFilterApplied) event;
            track$default(this, "activity-filter-applied-" + trackingName(activityFilterApplied), "activity", "activity-filter-applied-" + trackingName(activityFilterApplied), "Customer filtered activity list by " + trackingName(activityFilterApplied), null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.AdviceCentreConsultantStarted) {
            track$default(this, "advice-centre-consultant-started", "user-actions", "advice-centre-consultant-started", "User opened the consultant popup of the advice-centre page", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.ApplyPromoCodeSuccess) {
            TrackableEvent.ApplyPromoCodeSuccess applyPromoCodeSuccess = (TrackableEvent.ApplyPromoCodeSuccess) event;
            track$default(this, "apply-promocode-" + applyPromoCodeSuccess.getPromoCode() + "-success", "user-actions", "apply-promocode-" + applyPromoCodeSuccess.getPromoCode() + "-success", "User successfully applied the promo code " + applyPromoCodeSuccess.getPromoCode(), null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.ApplyPromoCodeFailure) {
            TrackableEvent.ApplyPromoCodeFailure applyPromoCodeFailure = (TrackableEvent.ApplyPromoCodeFailure) event;
            track$default(this, "apply-promocode-" + applyPromoCodeFailure.getPromoCode() + "-failure", "user-actions", "apply-promocode-" + applyPromoCodeFailure.getPromoCode() + "-failure", "User failed applying the promo code " + applyPromoCodeFailure.getPromoCode(), null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.CuratedContent) {
            TrackableEvent.CuratedContent curatedContent = (TrackableEvent.CuratedContent) event;
            track$default(this, "curated-content-" + trackingLabel(curatedContent), BookACallContext.KEY_DASHBOARD, "curated-content-" + trackingLabel(curatedContent), "User engaged with " + curatedContent.getContentID(), null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.DashboardPerformanceAlertSelected) {
            track$default(this, "dashboard-perf-alert-selected", BookACallContext.KEY_DASHBOARD, "dashboard-perf-alert-selected", "User clicked on the performance alert in the dashboard", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.DashboardPerformanceToggleSelected) {
            track$default(this, "dashboard-performanceToggle-selected", BookACallContext.KEY_DASHBOARD, "dashboard-performanceToggle-selected", "Customer taps on the dotted line below the performance", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.DashboardPerformanceToggleMoneyWeightedSelected) {
            track$default(this, "dashboard-performanceToggle-MW-selected", BookACallContext.KEY_DASHBOARD, "dashboard-performanceToggle-MW-selected", "Customer taps on the confirm button for switching to MW", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.DashboardPerformanceToggleTimeWeightedSelected) {
            track$default(this, "dashboard-performanceToggle-TW-selected", BookACallContext.KEY_DASHBOARD, "dashboard-performanceToggle-TW-selected", "Customer taps on the confirm button for switching to TW", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.DashboardTaxYearCountDownClicked) {
            track$default(this, "dashboard-taxyearcountdown-clicked", BookACallContext.KEY_DASHBOARD, "dashboard-taxyearcountdown-clicked", "User clicked ISA Banner to open add funds", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.DashboardTaxYearCountDownDismissed) {
            track$default(this, "dashboard-taxyearcountdown-dismissed", BookACallContext.KEY_DASHBOARD, "dashboard-taxyearcountdown-dismissed", "User clicked dismiss ISA banner", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.DashboardIsaCashBannerSelected) {
            track$default(this, "dashboard-isa-cash-banner-selected", BookACallContext.KEY_DASHBOARD, "dashboard-isa-cash-banner-selected", "User selected the ISA cash banner", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.DashboardIsaCashBannerDismissed) {
            track$default(this, "dashboard-isa-cash-banner-dismissed", BookACallContext.KEY_DASHBOARD, "dashboard-isa-cash-banner-dismissed", "User dismissed the ISA cash banner", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.DashboardJisaBannerDismissed) {
            track$default(this, "dashboard-jisa-card-dismissed", BookACallContext.KEY_DASHBOARD, "dashboard-jisa-card-dismissed", "User dismissed the JISA proposition card", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.DashboardJisaBannerSelected) {
            track$default(this, "dashboard-jisa-card-selected", BookACallContext.KEY_DASHBOARD, "dashboard-jisa-card-selected", "User selected the CTA to open the JISA proposition story", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.DashboardLiquidityPlusBannerDismissed) {
            track$default(this, "dashboard-liquidity-plus-banner-dismissed", BookACallContext.KEY_DASHBOARD, "dashboard-liquidity-plus-banner-dismissed", "User dismissed the Liquidity plus banner", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.DashboardLiquidityPlusBannerSelected) {
            track$default(this, "dashboard-liquidity-plus-banner-selected", BookACallContext.KEY_DASHBOARD, "dashboard-liquidity-plus-banner-selected", "User selected the Liquidity plus banner", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.DashboardEsgPropositionCardSelected) {
            track$default(this, "dashboard-esgProposition-card-selected", BookACallContext.KEY_DASHBOARD, "dashboard-esgProposition-card-selected", "User selected the CTA to open the ESG proposition story", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.DashboardEsgPropositionCardDismissed) {
            track$default(this, "dashboard-esgProposition-card-dismissed", BookACallContext.KEY_DASHBOARD, "dashboard-esgProposition-card-dismissed", "User dismissed the ESG proposition card", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.DashboardThematicInvestingBannerSelected) {
            track$default(this, "dashboard-thematics-banner-selected", BookACallContext.KEY_DASHBOARD, "dashboard-thematics-banner-selected", "User selected the Thematics banner", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.DashboardThematicInvestingBannerDismissed) {
            track$default(this, "dashboard-thematics-banner-dismissed", BookACallContext.KEY_DASHBOARD, "dashboard-thematics-banner-dismissed", "User dismissed the Thematics banner", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.DashboardInsuranceBannerSelected) {
            track$default(this, "dashboard-insurance-banner-selected", BookACallContext.KEY_DASHBOARD, "dashboard-insurance-banner-selected", "User selected the insurance banner in dashboard", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.DashboardInsuranceBannerDismissed) {
            track$default(this, "dashboard-insurance-banner-dismissed", BookACallContext.KEY_DASHBOARD, "dashboard-insurance-banner-dismissed", "User dismissed the insurance banner", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.DashboardShareInvestingBannerSelected) {
            track$default(this, "dashboard-share-investing-banner-selected", BookACallContext.KEY_DASHBOARD, "dashboard-share-investing-banner-selected", "User selected the share investing banner", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.DashboardShareInvestingBannerDismissed) {
            track$default(this, "dashboard-share-investing-banner-dismissed", BookACallContext.KEY_DASHBOARD, "dashboard-share-investing-banner-dismissed", "User dismissed the share investing banner", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.DashboardAdviceAndExecutionBannerSelected) {
            track$default(this, "dashboard-advice-execution-goldman-banner-selected", BookACallContext.KEY_DASHBOARD, "dashboard-advice-execution-goldman-banner-selected", "User selected the advice execution banner", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.DashboardAdviceAndExecutionBannerDismissed) {
            track$default(this, "dashboard-advice-execution-goldman-banner-dismissed", BookACallContext.KEY_DASHBOARD, "dashboard-advice-execution-goldman-banner-dismissed", "User dismissed the advice execution banner", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.DashboardOtherProductsSelected) {
            track$default(this, "dashboard-other-products-selected", BookACallContext.KEY_DASHBOARD, "dashboard-other-products-selected", "User clicked on the explore other products for you button", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.ExploreConsultantStarted) {
            track$default(this, "explore-consultant-started", "user-actions", "explore-consultant-started", "User opened the consultant popup of the explore page", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.ExploreFaqItemStarted) {
            TrackableEvent.ExploreFaqItemStarted exploreFaqItemStarted = (TrackableEvent.ExploreFaqItemStarted) event;
            track$default(this, "explore-faq-" + exploreFaqItemStarted.getIndex() + "-started", "user-actions", "explore-faq-" + exploreFaqItemStarted.getIndex() + "-started", "User opened FAQ number " + exploreFaqItemStarted.getIndex() + " in the explore page", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.ExploreFaqMoreStarted) {
            track$default(this, "explore-all-faqs-started", "user-actions", "explore-all-faqs-started", "User clicked to see all FAQs in the explore page", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.ExploreInvestmentOptionsSelected) {
            TrackableEvent.ExploreInvestmentOptionsSelected exploreInvestmentOptionsSelected = (TrackableEvent.ExploreInvestmentOptionsSelected) event;
            track$default(this, trackingName(exploreInvestmentOptionsSelected), "user-actions", trackingName(exploreInvestmentOptionsSelected), trackingLabel(exploreInvestmentOptionsSelected), null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.ExploreStoryViewed) {
            TrackableEvent.ExploreStoryViewed exploreStoryViewed = (TrackableEvent.ExploreStoryViewed) event;
            track$default(this, trackingName(exploreStoryViewed), "user-actions", trackingName(exploreStoryViewed), trackingLabel(exploreStoryViewed), null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.ProductDetailsConsultantStarted) {
            TrackableEvent.ProductDetailsConsultantStarted productDetailsConsultantStarted = (TrackableEvent.ProductDetailsConsultantStarted) event;
            track$default(this, trackingName(productDetailsConsultantStarted), "user-actions", trackingName(productDetailsConsultantStarted), trackingLabel(productDetailsConsultantStarted), null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.ProductDetailsFaqItemStarted) {
            TrackableEvent.ProductDetailsFaqItemStarted productDetailsFaqItemStarted = (TrackableEvent.ProductDetailsFaqItemStarted) event;
            track$default(this, trackingName(productDetailsFaqItemStarted), "user-actions", trackingName(productDetailsFaqItemStarted), trackingLabel(productDetailsFaqItemStarted), null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.ProductDetailsFaqMoreStarted) {
            TrackableEvent.ProductDetailsFaqMoreStarted productDetailsFaqMoreStarted = (TrackableEvent.ProductDetailsFaqMoreStarted) event;
            track$default(this, trackingName(productDetailsFaqMoreStarted), "user-actions", trackingName(productDetailsFaqMoreStarted), trackingLabel(productDetailsFaqMoreStarted), null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.ProductDetailsFeesView) {
            TrackableEvent.ProductDetailsFeesView productDetailsFeesView = (TrackableEvent.ProductDetailsFeesView) event;
            track$default(this, trackingName(productDetailsFeesView), "user-actions", trackingName(productDetailsFeesView), trackingLabel(productDetailsFeesView), null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.ProductDetailsPerformanceStarted) {
            TrackableEvent.ProductDetailsPerformanceStarted productDetailsPerformanceStarted = (TrackableEvent.ProductDetailsPerformanceStarted) event;
            track$default(this, trackingName(productDetailsPerformanceStarted), "user-actions", trackingName(productDetailsPerformanceStarted), trackingLabel(productDetailsPerformanceStarted), null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.ProductDetailsStarted) {
            TrackableEvent.ProductDetailsStarted productDetailsStarted = (TrackableEvent.ProductDetailsStarted) event;
            track$default(this, trackingName(productDetailsStarted), "user-actions", trackingName(productDetailsStarted), trackingLabel(productDetailsStarted), null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.ProductDetailsStoryView) {
            TrackableEvent.ProductDetailsStoryView productDetailsStoryView = (TrackableEvent.ProductDetailsStoryView) event;
            track$default(this, trackingName(productDetailsStoryView), "user-actions", trackingName(productDetailsStoryView), trackingLabel(productDetailsStoryView), null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.ProductListConsultantStarted) {
            TrackableEvent.ProductListConsultantStarted productListConsultantStarted = (TrackableEvent.ProductListConsultantStarted) event;
            track$default(this, trackingName(productListConsultantStarted), "user-actions", trackingName(productListConsultantStarted), trackingLabel(productListConsultantStarted), null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.ProductListFaqItemStarted) {
            TrackableEvent.ProductListFaqItemStarted productListFaqItemStarted = (TrackableEvent.ProductListFaqItemStarted) event;
            track$default(this, trackingName(productListFaqItemStarted), "user-actions", trackingName(productListFaqItemStarted), trackingLabel(productListFaqItemStarted), null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.ProductListFaqMoreStarted) {
            TrackableEvent.ProductListFaqMoreStarted productListFaqMoreStarted = (TrackableEvent.ProductListFaqMoreStarted) event;
            track$default(this, trackingName(productListFaqMoreStarted), "user-actions", trackingName(productListFaqMoreStarted), trackingLabel(productListFaqMoreStarted), null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.ProductListPerformanceStarted) {
            TrackableEvent.ProductListPerformanceStarted productListPerformanceStarted = (TrackableEvent.ProductListPerformanceStarted) event;
            track$default(this, trackingName(productListPerformanceStarted), "user-actions", trackingName(productListPerformanceStarted), trackingLabel(productListPerformanceStarted), null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.PortfolioDetailsAddFundsFastTrackSelected) {
            track$default(this, "portfolioDetails-addFunds-fastTrack-selected", "portfolioDetails", "portfolioDetails-addFunds-fastTrack-selected", ((TrackableEvent.PortfolioDetailsAddFundsFastTrackSelected) event).getType().getKey(), null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.PortfolioDetailsOverflowMenuSelected) {
            track$default(this, "portfolioDetails-actionsMenu-selected", "portfolioDetails", "portfolioDetails-actionsMenu-selected", "User opened the portfolio actions menu button from the portfolio detail", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.PortfolioDetailsSuitabilityCtaSelected) {
            track$default(this, "portfolioDetails-suitability-cta-selected", "portfolioDetails", "portfolioDetails-suitability-cta-selected", "Customer taps CTA to perform portfolio review", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.PortfolioDetailsPerformanceSectionSelected) {
            TrackableEvent.PortfolioDetailsPerformanceSectionSelected portfolioDetailsPerformanceSectionSelected = (TrackableEvent.PortfolioDetailsPerformanceSectionSelected) event;
            track$default(this, "performance-" + portfolioDetailsPerformanceSectionSelected.getSection() + "-selected", "user-actions", "performance-" + portfolioDetailsPerformanceSectionSelected.getSection() + "-selected", "User selected the " + portfolioDetailsPerformanceSectionSelected.getSection() + " section", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.PortfolioDetailsMarketValueBreakdownSelected) {
            track$default(this, "market-value-breakdown-viewed", "user-actions", "market-value-breakdown-viewed", "User selected the market value breakdown", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.DashboardRecurringInvestmentCardSelected) {
            track$default(this, "dashboard-recurringInvestment-card-selected", BookACallContext.KEY_DASHBOARD, "dashboard-recurringInvestment-card-selected", "User clicked the CTA to open the recurring investment education story", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.DashboardRecurringInvestmentCardDismissed) {
            track$default(this, "dashboard-recurringInvestment-card-dismissed", BookACallContext.KEY_DASHBOARD, "dashboard-recurringInvestment-card-dismissed", "User dismissed the recurring investment card", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.DashboardSignpostSelected) {
            TrackableEvent.DashboardSignpostSelected dashboardSignpostSelected = (TrackableEvent.DashboardSignpostSelected) event;
            String lowerCase = dashboardSignpostSelected.getProductType().getKey().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            String str13 = "dashboard-signpost-" + lowerCase + "-selected";
            String lowerCase2 = dashboardSignpostSelected.getProductType().getKey().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            track$default(this, str13, BookACallContext.KEY_DASHBOARD, "dashboard-signpost-" + lowerCase2 + "-selected", "User selected the " + dashboardSignpostSelected.getProductType() + " product from the dashboard", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.ProductInterestGsSelected) {
            track$default(this, "gs-intro-started", "gs", "gs-intro-started", "User viewed the GS intro page by clicking on a specific CTA to access the page", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.RateAppPrompt) {
            track$default(this, "prompt_rate_app_request", "dev", "prompt_rate_app_request", "Event fired during app review request", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.DashboardPrivateModeSelected) {
            TrackableEvent.DashboardPrivateModeSelected dashboardPrivateModeSelected = (TrackableEvent.DashboardPrivateModeSelected) event;
            String lowerCase3 = dashboardPrivateModeSelected.getMode().name().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
            String str14 = "dashboard-privateMode-" + lowerCase3 + "-selected";
            String lowerCase4 = dashboardPrivateModeSelected.getMode().name().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase4, "toLowerCase(...)");
            track$default(this, str14, BookACallContext.KEY_DASHBOARD, "dashboard-privateMode-" + lowerCase4 + "-selected", "User turned " + dashboardPrivateModeSelected.getMode() + " the private mode from the dashboard", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.SecurityPrivateModeSelected) {
            TrackableEvent.SecurityPrivateModeSelected securityPrivateModeSelected = (TrackableEvent.SecurityPrivateModeSelected) event;
            String lowerCase5 = securityPrivateModeSelected.getMode().name().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase5, "toLowerCase(...)");
            String str15 = "security-privateMode-" + lowerCase5 + "-selected";
            String lowerCase6 = securityPrivateModeSelected.getMode().name().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase6, "toLowerCase(...)");
            track$default(this, str15, "settings", "security-privateMode-" + lowerCase6 + "-selected", "User turned " + securityPrivateModeSelected.getMode() + " the private mode from the security page", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.StoryNextSelected) {
            TrackableEvent.StoryNextSelected storyNextSelected = (TrackableEvent.StoryNextSelected) event;
            track$default(this, "story-" + storyNextSelected.getStoryId() + "-next-selected", storyNextSelected.getStoryId(), "story-" + storyNextSelected.getStoryId() + "-next-selected", "Customer moves forward in the stories", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.StoryPreviousSelected) {
            TrackableEvent.StoryPreviousSelected storyPreviousSelected = (TrackableEvent.StoryPreviousSelected) event;
            track$default(this, "story-" + storyPreviousSelected.getStoryId() + "-previous-selected", storyPreviousSelected.getStoryId(), "story-" + storyPreviousSelected.getStoryId() + "-previous-selected", "Customer moves backwards in the stories", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.StoryCtaSelected) {
            TrackableEvent.StoryCtaSelected storyCtaSelected = (TrackableEvent.StoryCtaSelected) event;
            track$default(this, "story-" + storyCtaSelected.getStoryId() + "-cta-selected", storyCtaSelected.getStoryId(), "story-" + storyCtaSelected.getStoryId() + "-cta-selected", "Customer selects the " + storyCtaSelected.getType() + " button on the last story", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.StoryStep) {
            TrackableEvent.StoryStep storyStep = (TrackableEvent.StoryStep) event;
            track$default(this, "story-" + storyStep.getStoryId() + "-step" + storyStep.getStep(), storyStep.getStoryId(), "story-" + storyStep.getStoryId() + "-step" + storyStep.getStep(), "User started the story step", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.MfaEnrollmentStep) {
            TrackableEvent.MfaEnrollmentStep mfaEnrollmentStep = (TrackableEvent.MfaEnrollmentStep) event;
            track$default(this, "security-mfa-enrollment-step-" + mfaEnrollmentStep.getStep().getKey(), "security", "security-mfa-enrollment-step-" + mfaEnrollmentStep.getStep().getKey(), "Customer jumps to " + mfaEnrollmentStep.getStep() + " step", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.MfaDisenrollmentStep) {
            TrackableEvent.MfaDisenrollmentStep mfaDisenrollmentStep = (TrackableEvent.MfaDisenrollmentStep) event;
            track$default(this, "security-mfa-disenrollment-step-" + mfaDisenrollmentStep.getStep().getKey(), "security", "security-mfa-disenrollment-step-" + mfaDisenrollmentStep.getStep().getKey(), "Customer jumps to " + mfaDisenrollmentStep.getStep() + " step", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.MfaEnrollmentQRCode) {
            track$default(this, "security-mfa-enrollment-step-qrCode", "security", "security-mfa-enrollment-step-qrCode", "Customer scans the QR code to enroll the device", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.MfaDisenrollmentClosed) {
            track$default(this, "security-mfa-disenrollment-closed", "security", "security-mfa-disenrollment-closed", "Customer closes the disenrollment process", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.MfaEnrollmentClosed) {
            track$default(this, "security-mfa-enrollment-closed", "security", "security-mfa-enrollment-closed", "Customer closes the enrollment process", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.MfaSmsPromptStarted) {
            track$default(this, "prompt-mfa-sms-started", "onboarding", "prompt-mfa-sms-started", "User viewed SMS enrollment through the prompt", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.MfaSmsPromptSkipped) {
            track$default(this, "prompt-mfa-sms-skipped", "user-actions", "prompt-mfa-sms-skipped", "User skipped SMS enrollment through the prompt", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.MfaSmsPromptConfirmed) {
            track$default(this, "prompt-mfa-sms-confirmed", "user-actions", "prompt-mfa-sms-confirmed", "User completed SMS enrollment through the prompt", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.MfaEnrollmentReminderViewed) {
            track$default(this, "security-mfa-enrollment-reminder-viewed", "security", "security-mfa-enrollment-reminder-viewed", "User viewed the reminder to setup the device as MFA authenticator", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.MfaEnrollmentReminderSkipped) {
            track$default(this, "security-mfa-enrollment-reminder-skipped", "security", "security-mfa-enrollment-reminder-skipped", "User selected skip in the reminder to setup the device as MFA authenticator", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.MfaEnrollmentReminderConfirmed) {
            track$default(this, "security-mfa-enrollment-reminder-confirmed", "security", "security-mfa-enrollment-reminder-confirmed", "User selected confirm in the reminder to setup the device as MFA authenticator", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.ActionPanelMfaSelected) {
            track$default(this, "actionPanel-mfa-selected", "actionPanel", "actionPanel-mfa-selected", "actionPanel-mfa-selected", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.ActionPanelMfaViewed) {
            track$default(this, "actionPanel-mfa-viewed", "actionPanel", "actionPanel-mfa-viewed", "actionPanel-mfa-viewed", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.JisaThirdPartyContributions) {
            track$default(this, "jisa-third-party-contributions-selected", "jisa-third-party-contributions", "jisa-third-party-contributions-selected", "User choose to share the jisa bank transfer details", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.JisaThirdPartyContributionsShared) {
            String method2 = ((TrackableEvent.JisaThirdPartyContributionsShared) event).getMethod();
            if (method2 == null) {
                method2 = "unknown";
            }
            track("jisa-third-party-contributions-shared", "jisa-third-party-contributions", "jisa-third-party-contributions-shared", "User sent the jisa bank transfer details", getParams("method", method2));
            return;
        }
        if (event instanceof TrackableEvent.ProductInterestThematicSelected) {
            track$default(this, "thematic-intro-started", InvestmentStyleKt.THEMATIC_KEY, "thematic-intro-started", "User viewed the thematics intro page by clicking on a specific CTA to access the page", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.OpenThematicFlow) {
            track$default(this, "thematic-explore-selected", InvestmentStyleKt.THEMATIC_KEY, "thematic-explore-selected", "User clicked the CTA on the intro page to explore themes", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.OpenThemeDetails) {
            track$default(this, "thematic-detail-selected", InvestmentStyleKt.THEMATIC_KEY, "thematic-detail-selected", "User clicked the main CTA to get more details on the themes card", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.OpenPortfolioUnlock) {
            track("thematic-portfolio-unlock", InvestmentStyleKt.THEMATIC_KEY, "thematic-portfolio-unlock", "User clicked the CTA on the locked portfolio", getParams("isPortfolioSuitable", Boolean.valueOf(((TrackableEvent.OpenPortfolioUnlock) event).getIsPortfolioSuitable())));
            return;
        }
        if (event instanceof TrackableEvent.UnlockPortfolioToRecommendationReview) {
            track$default(this, "thematic-portfolio-review", InvestmentStyleKt.THEMATIC_KEY, "thematic-portfolio-review", "User clicked the CTA on the unlock portfolio page", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.RecommendationReviewToThematicFlow) {
            track$default(this, "thematic-portfolio-review-card", InvestmentStyleKt.THEMATIC_KEY, "thematic-portfolio-review-card", "User clicked the card to add themes while in the portfolio review page", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.ThematicPortfolioConfirmation) {
            track$default(this, "thematic-portfolio-confirmation", InvestmentStyleKt.THEMATIC_KEY, "thematic-portfolio-confirmation", "User clicked the CTA on the recap page to accept the recommendation", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.PortfolioGracePeriodStart) {
            track$default(this, "thematic-portfolio-graceperiod", InvestmentStyleKt.THEMATIC_KEY, "thematic-portfolio-graceperiod", "User accepted the recommendation and promised to add funds but the portfolio is still below threshold", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.ThemeSelectionConfirmation) {
            track("thematic-themes-selected", InvestmentStyleKt.THEMATIC_KEY, "thematic-themes-selected", "User clicked the CTA on the themes selection page", getParams("themes", ((TrackableEvent.ThemeSelectionConfirmation) event).getSelectedThemes()));
            return;
        }
        if (event instanceof TrackableEvent.ThematicPortfolioSelection) {
            track("thematic-portfolio-selected", InvestmentStyleKt.THEMATIC_KEY, "thematic-portfolio-selected", "User clicked the CTA on the chosen portfolio", getParams("aboveThreshold", Boolean.valueOf(((TrackableEvent.ThematicPortfolioSelection) event).getAboveThreshold())));
            return;
        }
        if (event instanceof TrackableEvent.ThematicPromisedAmountEvent) {
            track("thematic-topup-selected", "thematic-topup", "thematic-topup-selected", "User clicked the CTA on the themes selection page", getParams("insertedAmount", Boolean.valueOf(((TrackableEvent.ThematicPromisedAmountEvent) event).getInsertedAmount())));
            return;
        }
        if (event instanceof TrackableEvent.PortfolioDetailsToThematicFlow) {
            track$default(this, "thematic-detail-theme-selected", InvestmentStyleKt.THEMATIC_KEY, "thematic-detail-theme-selected", "User clicked the card to add themes while in the portfolio details page", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.QuickActionsPortfolioInsightsSelected) {
            track$default(this, "quick_actions_portfolio_insights_selected", BookACallContext.KEY_DASHBOARD, "quick_actions_portfolio_insights_selected", "User clicked on the portfolio insights button", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.QuickActionsInviteFriendSelected) {
            track$default(this, "quick_actions_invite_a_friend_selected", BookACallContext.KEY_DASHBOARD, "quick_actions_invite_a_friend_selected", "User clicked on the invite a friend button", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.InsuranceSubmissionStarted) {
            track$default(this, "insurance-submission-started", ProductIntroLifeInsurance.STORY_ID, "insurance-submission-started", "User viewed the insurance product page and clicked the CTA to start submission", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.InsuranceConsentSelected) {
            track$default(this, "insurance-consent-selected", ProductIntroLifeInsurance.STORY_ID, "insurance-consent-selected", "User clicked the CTA 'continue' on the consents page to proceed in the submission", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.InsurancePortfolioSelected) {
            track$default(this, "insurance-portfolio-selected", ProductIntroLifeInsurance.STORY_ID, "insurance-portfolio-selected", "User clicked the main CTA to confirm the portfolio name and continue the submission", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.InsuranceApplicationSelected) {
            track$default(this, "insurance-application-selected", ProductIntroLifeInsurance.STORY_ID, "insurance-application-selected", "User clicked the CTA on the chosen portfolio application", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.InsuranceQuestionnaireStarted) {
            track$default(this, "insurance-questionnaire-started", ProductIntroLifeInsurance.STORY_ID, "insurance-questionnaire-started", "User clicked the CTA to proceed with the questionnaire", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.InsuranceTypeformSelected) {
            track$default(this, "insurance-typeform-selected", ProductIntroLifeInsurance.STORY_ID, "insurance-typeform-selected", "User clicked the CTA to proceed to the typeform questionnaire", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.InsuranceQuestionnaireConfirmation) {
            track$default(this, "insurance-questionnaire-confirmation", ProductIntroLifeInsurance.STORY_ID, "insurance-questionnaire-confirmation", "User clicked the CTA after the questionnaire is completed", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.InsuranceQuestionnaireDashboard) {
            track$default(this, "insurance-questionnaire-dashboard", ProductIntroLifeInsurance.STORY_ID, "insurance-questionnaire-dashboard", "User clicked the CTA to return to the dashboard", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.InsuranceRecommendationSelected) {
            track$default(this, "insurance-recommendation-selected", ProductIntroLifeInsurance.STORY_ID, "insurance-recommendation-selected", "User clicked the CTA to download the personal recommendation doc", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.InsuranceSignatureStarted) {
            track$default(this, "insurance-signature-started", ProductIntroLifeInsurance.STORY_ID, "insurance-signature-started", "User clicked the CTA to start the digital signature flow", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.InsuranceLegalStarted) {
            track$default(this, "insurance-legal-started", ProductIntroLifeInsurance.STORY_ID, "insurance-legal-started", "User clicked the CTA to accept the legal requirements attachments and biometrics data", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.InsuranceMandateStarted) {
            track$default(this, "insurance-mandate-started", ProductIntroLifeInsurance.STORY_ID, "insurance-mandate-started", "User clicked the CTA to accept the brokerage mandate", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.InsuranceSignatureSelected) {
            track$default(this, "insurance-signature-selected", ProductIntroLifeInsurance.STORY_ID, "insurance-signature-selected", "User clicked the CTA to get the aggregator digital signature link", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.InsuranceSignatureConfirmation) {
            track$default(this, "insurance-signature-confirmation", ProductIntroLifeInsurance.STORY_ID, "insurance-signature-confirmation", "User clicked the CTA to continue after the digital signature", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.InsuranceTopUpStarted) {
            track$default(this, "insurance-topup-started", ProductIntroLifeInsurance.STORY_ID, "insurance-topup-started", "User clicked the CTA on the add funds page", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.InsuranceTopUpSelected) {
            track$default(this, "insurance-topup-selected", ProductIntroLifeInsurance.STORY_ID, "insurance-topup-selected", "User clicked the CTA to confirm the additional funds", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.InsuranceFundsSelected) {
            track$default(this, "insurance-funds-selected", ProductIntroLifeInsurance.STORY_ID, "insurance-funds-selected", "User clicked the CTA to add additional funds to the life insurance portfolio", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.InsuranceContactFundsSelected) {
            track$default(this, "insurance-contact-funds-selected", ProductIntroLifeInsurance.STORY_ID, "insurance-contact-funds-selected", "User asked for more information about life insurance additional funds", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.NotificationsPermissionPromptConfirmed) {
            track$default(this, "prompt-notifications-confirmed", "user-actions", "prompt-notifications-confirmed", "User confirmed notifications setup through the prompt", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.NotificationsPermissionPromptSkipped) {
            track$default(this, "prompt-notifications-skipped", "user-actions", "prompt-notifications-skipped", "User skipped notifications setup through the prompt", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.NotificationsPermissionGranted) {
            track$default(this, "push-enabled", "user-actions", "push-enabled", "User granted push notification permissions", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.NotificationsPermissionDenied) {
            track$default(this, "push-disabled", "user-actions", "push-disabled", "User denied push notification permissions", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.ShareInvestingSelectDiscoverInstruments) {
            track$default(this, "discover-selected", AppRoute.ModalRouteContactUs.CALL_REASON_XO, "discover-selected", "Track customers clicking on the Discover CTA", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.ShareInvestingViewDiscoverInstruments) {
            track$default(this, "discover-viewed", AppRoute.ModalRouteContactUs.CALL_REASON_XO, "discover-viewed", "Track customers looking at the list of available instruments", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.ShareInvestingNoInstrumentsFound) {
            track$default(this, "discover-search-no-results", AppRoute.ModalRouteContactUs.CALL_REASON_XO, "discover-search-no-results", "Customer search for " + ((TrackableEvent.ShareInvestingNoInstrumentsFound) event).getSearchQuery() + " returned no results", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.ShareInvestingInitiateTrade) {
            track$default(this, "tradeorder-started", AppRoute.ModalRouteContactUs.CALL_REASON_XO, "tradeorder-started", "Track the start of the trading journey", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.ShareInvestingInitiateBuy) {
            track$default(this, "tradeorder-buy", AppRoute.ModalRouteContactUs.CALL_REASON_XO, "tradeorder-buy", "Click on the buy button in the instrument details page", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.ShareInvestingInitiateSell) {
            track$default(this, "tradeorder-sell", AppRoute.ModalRouteContactUs.CALL_REASON_XO, "tradeorder-sell", "Click on the sell button in the instrument details page", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.ShareInvestingExitTrading) {
            track$default(this, "exit-trading", AppRoute.ModalRouteContactUs.CALL_REASON_XO, "exit-trading", "Back button inside the trading journey", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.ShareInvestingSetUpMarketOrderByQuantity) {
            track$default(this, "tradeorder-quantity-selected", AppRoute.ModalRouteContactUs.CALL_REASON_XO, "tradeorder-quantity-selected", "Track the set up of the market order by quantity", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.ShareInvestingSetUpMarketOrderByAmount) {
            track$default(this, "tradeorder-amount-selected", AppRoute.ModalRouteContactUs.CALL_REASON_XO, "tradeorder-amount-selected", "Track the set up of the market order by amount", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.ShareInvestingSetUpLimitOrder) {
            track$default(this, "tradeorder-limit-selected", AppRoute.ModalRouteContactUs.CALL_REASON_XO, "tradeorder-limit-selected", "Track the set up of the limit order", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.ShareInvestingSetUpRecurringOrder) {
            track$default(this, "tradeorder-recurring-selected", AppRoute.ModalRouteContactUs.CALL_REASON_XO, "tradeorder-recurring-selected", "Track the set up of the recurring order", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.ShareInvestingReviewOrder) {
            track$default(this, "tradeorder-review", AppRoute.ModalRouteContactUs.CALL_REASON_XO, "tradeorder-review", "Track customers viewing the review order page", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.ShareInvestingOrderConfirmed) {
            track$default(this, "tradeorder-confirmed", AppRoute.ModalRouteContactUs.CALL_REASON_XO, "tradeorder-confirmed", "Track customers seeing the confirmation step", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.ShareInvestingOrderSuccessful) {
            track$default(this, "tradeorder-completed", AppRoute.ModalRouteContactUs.CALL_REASON_XO, "tradeorder-completed", "Track executed trades", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.ShareInvestingOrderPending) {
            track$default(this, "tradeorder-pending", AppRoute.ModalRouteContactUs.CALL_REASON_XO, "tradeorder-pending", "Track pending trades", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.ShareInvestingOrderRejected) {
            track$default(this, "tradeorder-rejected", AppRoute.ModalRouteContactUs.CALL_REASON_XO, "tradeorder-rejected", "Track rejected trades", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.ShareInvestingUpdateOrderConfirmed) {
            track$default(this, "tradeorder-update-confirmed", AppRoute.ModalRouteContactUs.CALL_REASON_XO, "tradeorder-update-confirmed", "Track customers updating the recurring order", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.ShareInvestingUpdateOrderSuccessful) {
            track$default(this, "tradeorder-update-completed", AppRoute.ModalRouteContactUs.CALL_REASON_XO, "tradeorder-update-completed", "Track successful update on recurring orders", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.ShareInvestingUpdateOrderRejected) {
            track$default(this, "tradeorder-update-rejected", AppRoute.ModalRouteContactUs.CALL_REASON_XO, "tradeorder-update-rejected", "Track rejected update on recurring orders", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.ShareInvestingReviewRecurringOrder) {
            track$default(this, "recurring-order-review", AppRoute.ModalRouteContactUs.CALL_REASON_XO, "recurring-order-review", "Track customers viewing the review order page", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.ShareInvestingRecurringOrderConfirmed) {
            track$default(this, "recurring-order-confirmed", AppRoute.ModalRouteContactUs.CALL_REASON_XO, "recurring-order-confirmed", "Track customers seeing the confirmation step", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.ShareInvestingRecurringOrderSuccessful) {
            track$default(this, "recurring-order-completed", AppRoute.ModalRouteContactUs.CALL_REASON_XO, "recurring-order-completed", "Track executed recurring trades", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.ShareInvestingRecurringOrderRejected) {
            track$default(this, "recurring-order-rejected", AppRoute.ModalRouteContactUs.CALL_REASON_XO, "recurring-order-rejected", "Track rejected recurring trades", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.ShareInvestingViewRecurringEmptyNew) {
            track$default(this, "recurring-empty-new-viewed", AppRoute.ModalRouteContactUs.CALL_REASON_XO, "recurring-empty-new-viewed", "Track the view of the recurring page when empty and a new customers open it", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.ShareInvestingViewRecurringEmptyExisting) {
            track$default(this, "recurring-empty-existing-viewed", AppRoute.ModalRouteContactUs.CALL_REASON_XO, "recurring-empty-existing-viewed", "Track the view of the recurring page when empty and an existing customers open it", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.ShareInvestingViewRecurringDetails) {
            track$default(this, "recurring-details-viewed", AppRoute.ModalRouteContactUs.CALL_REASON_XO, "recurring-details-viewed", "Track the view of the recurring page details when there are items", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.ShareInvestingViewInstrumentDetails) {
            track$default(this, "instrument-viewed", AppRoute.ModalRouteContactUs.CALL_REASON_XO, "instrument-viewed", "Track the views on the instrument details page", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.ShareInvestingViewUSInstrumentDetails) {
            track$default(this, "us-instrument-viewed", AppRoute.ModalRouteContactUs.CALL_REASON_XO, "us-instrument-viewed", "Track the views on the US share instrument details page", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.ShareInvestingDiscoverAllSectorsViewed) {
            track$default(this, "discover_all_sectors_viewed", AppRoute.ModalRouteContactUs.CALL_REASON_XO, "discover_all_sectors_viewed", "Track the details page of sectors", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.ShareInvestingDiscoverAllGeoViewed) {
            track$default(this, "discover_all_geo_viewed", AppRoute.ModalRouteContactUs.CALL_REASON_XO, "discover_all_geo_viewed", "Track the details page of geographies", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.ShareInvestingDiscoverSectorCollectionViewed) {
            track$default(this, "discover_sector_collection_viewed", AppRoute.ModalRouteContactUs.CALL_REASON_XO, "discover_sector_collection_viewed", "Track the view of the " + ((TrackableEvent.ShareInvestingDiscoverSectorCollectionViewed) event).getName() + " sector collection", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.ShareInvestingDiscoverGeoCollectionViewed) {
            track$default(this, "discover_geo_collection_viewed", AppRoute.ModalRouteContactUs.CALL_REASON_XO, "discover_geo_collection_viewed", "Track the view of the " + ((TrackableEvent.ShareInvestingDiscoverGeoCollectionViewed) event).getName() + " geo collection", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.ShareInvestingDiscoverCuratedCollectionViewed) {
            track$default(this, "discover_curated_collection_viewed", AppRoute.ModalRouteContactUs.CALL_REASON_XO, "discover_curated_collection_viewed", "Track the view of the " + ((TrackableEvent.ShareInvestingDiscoverCuratedCollectionViewed) event).getName() + " collection", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.ShareInvestingDiscoverManuallyCollectionViewed) {
            track$default(this, "discover_manually_collection_viewed", AppRoute.ModalRouteContactUs.CALL_REASON_XO, "discover_manually_collection_viewed", "Track the view of the " + ((TrackableEvent.ShareInvestingDiscoverManuallyCollectionViewed) event).getName() + " collection", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.ShareInvestingDiscoverAllAssetsViewed) {
            track$default(this, "discover_all_assets_viewed", AppRoute.ModalRouteContactUs.CALL_REASON_XO, "discover_all_assets_viewed", "Track the tap on the browse all assets", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.ShareInvestingInitiateRecurringOrder) {
            track$default(this, "tradeorder-recurring-buy", AppRoute.ModalRouteContactUs.CALL_REASON_XO, "tradeorder-recurring-buy", "Click on the recurring order button in the instrument details page", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.PortfolioAnalyticsViewed) {
            track$default(this, "analytics-viewed", "portfolio-analytics", "analytics-viewed", "Track customers looking at the portfolio analytics", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.JourneyStepStarted) {
            TrackableEvent.JourneyStepStarted journeyStepStarted = (TrackableEvent.JourneyStepStarted) event;
            track$default(this, journeyStepStarted.getEntryPoint() + InstrumentUtils.INSTRUMENT_VALUE_PLACEHOLDER + journeyStepStarted.getStepId() + "-started", "onboarding", journeyStepStarted.getEntryPoint() + InstrumentUtils.INSTRUMENT_VALUE_PLACEHOLDER + journeyStepStarted.getStepId() + "-started", "User started the " + journeyStepStarted.getStepId() + " in Goal Journey", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.JourneyStepCompleted) {
            TrackableEvent.JourneyStepCompleted journeyStepCompleted = (TrackableEvent.JourneyStepCompleted) event;
            track$default(this, journeyStepCompleted.getEntryPoint() + InstrumentUtils.INSTRUMENT_VALUE_PLACEHOLDER + journeyStepCompleted.getStepId() + "-completed", "onboarding", journeyStepCompleted.getEntryPoint() + InstrumentUtils.INSTRUMENT_VALUE_PLACEHOLDER + journeyStepCompleted.getStepId() + "-completed", "User completed the " + journeyStepCompleted.getStepId() + " in Goal Journey", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.JourneyStepOptionSelected) {
            TrackableEvent.JourneyStepOptionSelected journeyStepOptionSelected = (TrackableEvent.JourneyStepOptionSelected) event;
            track$default(this, journeyStepOptionSelected.getEntryPoint() + InstrumentUtils.INSTRUMENT_VALUE_PLACEHOLDER + journeyStepOptionSelected.getStepId() + InstrumentUtils.INSTRUMENT_VALUE_PLACEHOLDER + journeyStepOptionSelected.getOptionId() + "-selected", "onboarding", journeyStepOptionSelected.getEntryPoint() + InstrumentUtils.INSTRUMENT_VALUE_PLACEHOLDER + journeyStepOptionSelected.getStepId() + InstrumentUtils.INSTRUMENT_VALUE_PLACEHOLDER + journeyStepOptionSelected.getOptionId() + "-selected", "User selected the " + journeyStepOptionSelected.getOptionId() + " in Goal Journey", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.AdviceAndExecutionProductDetailsFaqItemStarted) {
            TrackableEvent.AdviceAndExecutionProductDetailsFaqItemStarted adviceAndExecutionProductDetailsFaqItemStarted = (TrackableEvent.AdviceAndExecutionProductDetailsFaqItemStarted) event;
            track$default(this, trackingName(adviceAndExecutionProductDetailsFaqItemStarted), "user-actions", trackingName(adviceAndExecutionProductDetailsFaqItemStarted), trackingLabel(adviceAndExecutionProductDetailsFaqItemStarted), null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.AdviceAndExecutionProductDetailsFaqMoreStarted) {
            TrackableEvent.AdviceAndExecutionProductDetailsFaqMoreStarted adviceAndExecutionProductDetailsFaqMoreStarted = (TrackableEvent.AdviceAndExecutionProductDetailsFaqMoreStarted) event;
            track$default(this, trackingName(adviceAndExecutionProductDetailsFaqMoreStarted), "user-actions", trackingName(adviceAndExecutionProductDetailsFaqMoreStarted), trackingLabel(adviceAndExecutionProductDetailsFaqMoreStarted), null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.PensionFctExploreCtaSelected) {
            TrackableEvent.PensionFctExploreCtaSelected pensionFctExploreCtaSelected = (TrackableEvent.PensionFctExploreCtaSelected) event;
            track$default(this, pensionFctExploreCtaSelected.getEntryPoint() + "-application-cta-selected", "user-actions", pensionFctExploreCtaSelected.getEntryPoint() + "-application-cta-selected", "User clicked CTA to start the " + pensionFctExploreCtaSelected.getStepId() + " journey", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.PensionFctJourneyStarted) {
            TrackableEvent.PensionFctJourneyStarted pensionFctJourneyStarted = (TrackableEvent.PensionFctJourneyStarted) event;
            track$default(this, "fct-" + pensionFctJourneyStarted.getStepName() + "-started", "find-check-transfer", "fct-" + pensionFctJourneyStarted.getStepName() + "-started", "User viewed the " + pensionFctJourneyStarted.getTextContent() + " page", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.PensionFctJourneySelected) {
            TrackableEvent.PensionFctJourneySelected pensionFctJourneySelected = (TrackableEvent.PensionFctJourneySelected) event;
            track("fct-" + pensionFctJourneySelected.getStepName() + "-selected", "find-check-transfer", "fct-" + pensionFctJourneySelected.getStepName() + "-selected", "User clicked " + pensionFctJourneySelected.getTextContent() + " page", pensionFctJourneySelected.getCustomParams());
            return;
        }
        if (event instanceof TrackableEvent.RequiredActionSelected) {
            TrackableEvent.RequiredActionSelected requiredActionSelected = (TrackableEvent.RequiredActionSelected) event;
            track$default(this, "required-action-" + requiredActionSelected.getAction().getStepName() + "-selected", "required-actions", "required-action-" + requiredActionSelected.getAction().getStepName() + "-selected", "User clicked required action to " + requiredActionSelected.getAction().getTextContent(), null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.LoginInfoBarClicked) {
            track$default(this, "login-guide-profile-pensions-selected", "onboarding", "login-guide-profile-pensions-selected", "User clicked the login guide link for profile pensions client on login page", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.TransferIsaStarted) {
            track$default(this, "isatransfer-request-started", "transfer-isa", "isatransfer-request-started", "User started the Transfer Isa flow", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.TransferIsaFormCompleted) {
            track$default(this, "isatransfer-request-form-completed", "transfer-isa", "isatransfer-request-form-completed", "User completed the Transfer Isa form step", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.TransferIsaRecapCompleted) {
            track$default(this, "isatransfer-request-formreview-completed", "transfer-isa", "isatransfer-request-formreview-completed", "User completed the Transfer Isa recap step", null, 16, null);
            return;
        }
        if (event instanceof TrackableEvent.TransferIsaSignatureCompleted) {
            track$default(this, "isatransfer-request-signature-completed", "transfer-isa", "isatransfer-request-signature-completed", "User completed the Transfer Isa signature step", null, 16, null);
        } else if (event instanceof TrackableEvent.TransferIsaDocumentCompleted) {
            track$default(this, "isatransfer-request-docreview-completed", "transfer-isa", "isatransfer-request-docreview-completed", "User completed the Transfer Isa document step", null, 16, null);
        } else if (event instanceof TrackableEvent.TransferIsaCompleted) {
            track$default(this, "isatransfer-request-completed", "transfer-isa", "isatransfer-request-completed", "User completed the Transfer Isa flow", null, 16, null);
        }
    }

    @Override // com.moneyfarm.core.facilities.tracking.ITracker
    public void trackDeeplink(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Adjust.processDeeplink(new AdjustDeeplink(uri), this.application);
    }

    @Override // com.moneyfarm.core.facilities.tracking.ITracker
    public void reset() {
        this.client.reset(true);
    }

    static /* synthetic */ void track$default(RudderstackFacility rudderstackFacility, String str, String str2, String str3, String str4, Map map, int i, Object obj) {
        if ((i & 16) != 0) {
            map = null;
        }
        rudderstackFacility.track(str, str2, str3, str4, map);
    }

    private final void track(String event, String category, String action, String label, Map<String, ? extends Object> customParams) {
        RudderClient rudderClient = this.client;
        RudderProperty rudderProperty = new RudderProperty();
        rudderProperty.put("category", category);
        rudderProperty.put(UrlHandler.ACTION, action);
        rudderProperty.put("label", label);
        rudderProperty.put(MessageType.SCREEN, this.lastScreen);
        rudderProperty.put("platform", this.platform);
        rudderProperty.put("device", ProfileChunk.PLATFORM_ANDROID);
        String str = this.lastScreenDescription;
        if (str != null) {
            rudderProperty.put("screenTitle", str);
        }
        if (customParams != null) {
            for (Map.Entry<String, ? extends Object> entry : customParams.entrySet()) {
                rudderProperty.put(entry.getKey(), entry.getValue());
            }
        }
        Unit unit = Unit.INSTANCE;
        rudderClient.track(event, rudderProperty);
    }

    private final String trackingName(PortfolioType portfolioType) {
        switch (WhenMappings.$EnumSwitchMapping$1[portfolioType.ordinal()]) {
            case 1:
                return InvestmentTypeKt.GIA_KEY;
            case 2:
                return InvestmentTypeKt.ISA_KEY;
            case 3:
                return InvestmentTypeKt.JISA_KEY;
            case 4:
            case 5:
                return InvestmentTypeKt.SIPP_KEY;
            case 6:
                return InvestmentTypeKt.PIP_KEY;
            case 7:
                return "life-insurance";
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    private final String trackingName(TalkToUsMode talkToUsMode) {
        switch (talkToUsMode == null ? -1 : WhenMappings.$EnumSwitchMapping$2[talkToUsMode.ordinal()]) {
            case -1:
                return "support-contactus";
            case 0:
            default:
                throw new NoWhenBranchMatchedException();
            case 1:
                return "chat-with-us";
            case 2:
                return "call-us";
            case 3:
                return "email-us";
            case 4:
                return "book-a-call";
            case 5:
                return "book-group-session";
            case 6:
                return "faqs";
        }
    }

    private final String trackingAction(TalkToUsMode talkToUsMode) {
        return trackingName(talkToUsMode);
    }

    private final String trackingLabel(TalkToUsMode talkToUsMode) {
        switch (talkToUsMode == null ? -1 : WhenMappings.$EnumSwitchMapping$2[talkToUsMode.ordinal()]) {
            case -1:
                return "Contact us opened";
            case 0:
            default:
                throw new NoWhenBranchMatchedException();
            case 1:
                return "User requested chat";
            case 2:
                return "User called us";
            case 3:
                return "User choosed to send us an email";
            case 4:
                return "User chosed to book a call";
            case 5:
                return "User choosed to book a group session";
            case 6:
                return "User chosed to read the FAQs";
        }
    }

    private final String trackingLabel(TrackableEvent.CuratedContent curatedContent) {
        int i = WhenMappings.$EnumSwitchMapping$3[curatedContent.getType().ordinal()];
        if (i == 1) {
            return "viewed";
        }
        if (i == 2) {
            return "clicked";
        }
        if (i == 3) {
            return "snoozed";
        }
        if (i != 4) {
            throw new NoWhenBranchMatchedException();
        }
        return j.g;
    }

    private final String trackingName(TrackableEvent.ActivityFilterApplied activityFilterApplied) {
        int i = WhenMappings.$EnumSwitchMapping$4[activityFilterApplied.getType().ordinal()];
        if (i == 1) {
            return FirebaseAnalytics.Param.DESTINATION;
        }
        if (i == 2) {
            return "category";
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        return StringLookupFactory.KEY_DATE;
    }

    private final String label(TrackableEvent.ExploreInvestmentOptionsSelected.Type type) {
        int i = WhenMappings.$EnumSwitchMapping$5[type.ordinal()];
        if (i == 1) {
            return AppRoute.ModalRouteContactUs.CALL_REASON_DISCRETIONARY;
        }
        if (i == 2) {
            return AppRoute.ModalRouteContactUs.CALL_REASON_XO;
        }
        if (i == 3) {
            return "find-and-transfer-pension";
        }
        if (i == 4) {
            return "guided-journey";
        }
        if (i != 5) {
            throw new NoWhenBranchMatchedException();
        }
        return "isa-cash";
    }

    private final String trackingName(TrackableEvent.ExploreInvestmentOptionsSelected exploreInvestmentOptionsSelected) {
        return "explore-investment-options-" + label(exploreInvestmentOptionsSelected.getType()) + "-selected";
    }

    private final String trackingLabel(TrackableEvent.ExploreInvestmentOptionsSelected exploreInvestmentOptionsSelected) {
        return "User selected the " + label(exploreInvestmentOptionsSelected.getType()) + " option in the explore page";
    }

    private final String trackingName(TrackableEvent.ExploreStoryViewed exploreStoryViewed) {
        String str;
        switch (WhenMappings.$EnumSwitchMapping$6[exploreStoryViewed.getStory().ordinal()]) {
            case 1:
                str = InvestmentTypeKt.GIA_KEY;
                break;
            case 2:
                str = InvestmentTypeKt.ISA_KEY;
                break;
            case 3:
                str = InvestmentTypeKt.JISA_KEY;
                break;
            case 4:
                str = "mf";
                break;
            case 5:
                str = InvestmentTypeKt.PIP_KEY;
                break;
            case 6:
                str = InvestmentTypeKt.SIPP_KEY;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        return "explore-why-" + str + "-story" + exploreStoryViewed.getPage() + "-viewed";
    }

    private final String trackingLabel(TrackableEvent.ExploreStoryViewed exploreStoryViewed) {
        String str;
        switch (WhenMappings.$EnumSwitchMapping$6[exploreStoryViewed.getStory().ordinal()]) {
            case 1:
                str = "GIA";
                break;
            case 2:
                str = "ISA";
                break;
            case 3:
                str = "JISA";
                break;
            case 4:
                str = "Moneyfarm";
                break;
            case 5:
                str = "PIP";
                break;
            case 6:
                str = "SIPP";
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        return "User viewed page " + exploreStoryViewed.getPage() + " of the story Why " + str;
    }

    private final String trackingName(TrackableEvent.WizardEventStoryViewed wizardEventStoryViewed) {
        String str;
        switch (WhenMappings.$EnumSwitchMapping$7[wizardEventStoryViewed.getStory().ordinal()]) {
            case 1:
                str = InvestmentTypeKt.GIA_KEY;
                break;
            case 2:
                str = InvestmentTypeKt.ISA_KEY;
                break;
            case 3:
                str = InvestmentTypeKt.JISA_KEY;
                break;
            case 4:
                str = "mf";
                break;
            case 5:
                str = InvestmentTypeKt.PIP_KEY;
                break;
            case 6:
                str = InvestmentTypeKt.SIPP_KEY;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        return "portfolioPreview-why-" + str + "-story" + wizardEventStoryViewed.getPage() + "-viewed";
    }

    private final String trackingLabel(TrackableEvent.WizardEventStoryViewed wizardEventStoryViewed) {
        String str;
        switch (WhenMappings.$EnumSwitchMapping$7[wizardEventStoryViewed.getStory().ordinal()]) {
            case 1:
                str = "GIA";
                break;
            case 2:
                str = "ISA";
                break;
            case 3:
                str = "JISA";
                break;
            case 4:
                str = "Moneyfarm";
                break;
            case 5:
                str = "PIP";
                break;
            case 6:
                str = "SIPP";
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        return "User viewed page " + wizardEventStoryViewed.getPage() + " of the story Why " + str;
    }

    private final String trackingName(ProductEntity productEntity) {
        return productEntity.getKey();
    }

    private final String trackingKey(ProductIntroType productIntroType) {
        switch (WhenMappings.$EnumSwitchMapping$8[productIntroType.ordinal()]) {
            case 1:
                return "gia-discretionary";
            case 2:
                return "gia-execution-only";
            case 3:
                return "gia-advice-and-execution";
            case 4:
                return "isa-discretionary";
            case 5:
                return "isa-cash";
            case 6:
                return "isa-execution-only";
            case 7:
                return "jisa-discretionary";
            case 8:
                return "life-insurance-discretionary";
            case 9:
                return "pip-discretionary";
            case 10:
            case 11:
                return "sipp-discretionary";
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    private final String trackingKeyFaq(ProductIntroType productIntroType) {
        switch (WhenMappings.$EnumSwitchMapping$8[productIntroType.ordinal()]) {
            case 1:
                return "gia-discretionary";
            case 2:
                return "gia-execution-only";
            case 3:
                return "mercato-primario";
            case 4:
                return "isa-discretionary";
            case 5:
                return "isa-cash";
            case 6:
                return "isa-execution-only";
            case 7:
                return "jisa-discretionary";
            case 8:
                return "life-insurance-discretionary";
            case 9:
                return "pip-discretionary";
            case 10:
            case 11:
                return "sipp-discretionary";
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    private final String trackingKey(TrackableEvent.ProductListFaqItemStarted.Type type) {
        int i = WhenMappings.$EnumSwitchMapping$9[type.ordinal()];
        if (i == 1) {
            return AppRoute.ModalRouteContactUs.CALL_REASON_DISCRETIONARY;
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        return AppRoute.ModalRouteContactUs.CALL_REASON_XO;
    }

    private final String trackingKey(TrackableEvent.ProductListFaqMoreStarted.Type type) {
        int i = WhenMappings.$EnumSwitchMapping$10[type.ordinal()];
        if (i == 1) {
            return AppRoute.ModalRouteContactUs.CALL_REASON_DISCRETIONARY;
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        return AppRoute.ModalRouteContactUs.CALL_REASON_XO;
    }

    private final String trackingKey(DetailedInstrumentEntity.InstrumentProductType instrumentProductType) {
        int i = WhenMappings.$EnumSwitchMapping$11[instrumentProductType.ordinal()];
        if (i == 1) {
            return "income";
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        return "growth";
    }

    private final String trackingName(TrackableEvent.ProductDetailsConsultantStarted productDetailsConsultantStarted) {
        return "product-details-" + trackingKey(productDetailsConsultantStarted.getType()) + "-consultant-started";
    }

    private final String trackingLabel(TrackableEvent.ProductDetailsConsultantStarted productDetailsConsultantStarted) {
        return "User opened the consultant popup of " + trackingKey(productDetailsConsultantStarted.getType());
    }

    private final String trackingName(TrackableEvent.ProductDetailsFaqItemStarted productDetailsFaqItemStarted) {
        return "product-details-" + trackingKeyFaq(productDetailsFaqItemStarted.getType()) + "-faq-" + productDetailsFaqItemStarted.getIndex() + "-selected";
    }

    private final String trackingLabel(TrackableEvent.ProductDetailsFaqItemStarted productDetailsFaqItemStarted) {
        return "User opened FAQ number " + productDetailsFaqItemStarted.getIndex() + " of " + trackingKeyFaq(productDetailsFaqItemStarted.getType());
    }

    private final String trackingName(TrackableEvent.ProductDetailsFaqMoreStarted productDetailsFaqMoreStarted) {
        return "product-details-" + trackingKeyFaq(productDetailsFaqMoreStarted.getType()) + "-all-faqs-selected";
    }

    private final String trackingLabel(TrackableEvent.ProductDetailsFaqMoreStarted productDetailsFaqMoreStarted) {
        return "User clicked to see all FAQs of " + trackingKeyFaq(productDetailsFaqMoreStarted.getType());
    }

    private final String trackingName(TrackableEvent.ProductDetailsFeesView productDetailsFeesView) {
        return "product-details-" + trackingKey(productDetailsFeesView.getType()) + "-fees-started";
    }

    private final String trackingLabel(TrackableEvent.ProductDetailsFeesView productDetailsFeesView) {
        return "User opened the fees details of " + trackingKey(productDetailsFeesView.getType());
    }

    private final String trackingName(TrackableEvent.ProductDetailsPerformanceStarted productDetailsPerformanceStarted) {
        return "product-details-" + trackingKey(productDetailsPerformanceStarted.getType()) + "-performance-started";
    }

    private final String trackingLabel(TrackableEvent.ProductDetailsPerformanceStarted productDetailsPerformanceStarted) {
        return "User opened the performance of " + trackingKey(productDetailsPerformanceStarted.getType());
    }

    private final String trackingName(TrackableEvent.ProductDetailsStarted productDetailsStarted) {
        return "product-details-" + trackingKey(productDetailsStarted.getType()) + "-started";
    }

    private final String trackingLabel(TrackableEvent.ProductDetailsStarted productDetailsStarted) {
        return "User started " + trackingKey(productDetailsStarted.getType()) + " product details";
    }

    private final String trackingName(TrackableEvent.ProductDetailsStoryView productDetailsStoryView) {
        return "product-details-why-" + trackingKey(productDetailsStoryView.getType()) + "-story" + productDetailsStoryView.getPage() + "-started";
    }

    private final String trackingLabel(TrackableEvent.ProductDetailsStoryView productDetailsStoryView) {
        return "User viewed page " + productDetailsStoryView.getPage() + " of the story Why " + trackingKey(productDetailsStoryView.getType());
    }

    private final String trackingName(TrackableEvent.ProductListConsultantStarted productListConsultantStarted) {
        return "product-list-consultant-started";
    }

    private final String trackingLabel(TrackableEvent.ProductListConsultantStarted productListConsultantStarted) {
        return "User opened the consultant popup in the product list";
    }

    private final String trackingName(TrackableEvent.ProductListFaqItemStarted productListFaqItemStarted) {
        return "product-list-" + trackingKey(productListFaqItemStarted.getType()) + "-faq-" + productListFaqItemStarted.getIndex() + "-started";
    }

    private final String trackingLabel(TrackableEvent.ProductListFaqItemStarted productListFaqItemStarted) {
        return "User opened FAQ number " + productListFaqItemStarted.getIndex() + " of " + trackingKey(productListFaqItemStarted.getType());
    }

    private final String trackingName(TrackableEvent.ProductListFaqMoreStarted productListFaqMoreStarted) {
        return "product-list-" + trackingKey(productListFaqMoreStarted.getType()) + "-all-faqs-started";
    }

    private final String trackingLabel(TrackableEvent.ProductListFaqMoreStarted productListFaqMoreStarted) {
        return "User clicked to see all FAQs of " + trackingKey(productListFaqMoreStarted.getType());
    }

    private final String trackingName(TrackableEvent.ProductListPerformanceStarted productListPerformanceStarted) {
        return "product-list-performance-started";
    }

    private final String trackingLabel(TrackableEvent.ProductListPerformanceStarted productListPerformanceStarted) {
        return "User opened the performance page in the product list";
    }

    private final String trackingName(TrackableEvent.AdviceAndExecutionProductDetailsFaqItemStarted adviceAndExecutionProductDetailsFaqItemStarted) {
        return "product-details-mercato-primario-" + trackingKey(adviceAndExecutionProductDetailsFaqItemStarted.getType()) + "-faq-" + (adviceAndExecutionProductDetailsFaqItemStarted.getIndex() + 1) + "-selected";
    }

    private final String trackingName(TrackableEvent.AdviceAndExecutionProductDetailsFaqMoreStarted adviceAndExecutionProductDetailsFaqMoreStarted) {
        return "product-details-mercato-primario-" + trackingKey(adviceAndExecutionProductDetailsFaqMoreStarted.getType()) + "-all-faqs-selected";
    }

    private final String trackingLabel(TrackableEvent.AdviceAndExecutionProductDetailsFaqItemStarted adviceAndExecutionProductDetailsFaqItemStarted) {
        return "User opened FAQ number " + (adviceAndExecutionProductDetailsFaqItemStarted.getIndex() + 1) + " for the Goldman Sachs " + trackingKey(adviceAndExecutionProductDetailsFaqItemStarted.getType()) + " product";
    }

    private final String trackingLabel(TrackableEvent.AdviceAndExecutionProductDetailsFaqMoreStarted adviceAndExecutionProductDetailsFaqMoreStarted) {
        return "User clicked to see all FAQs in the Goldman Sachs " + trackingKey(adviceAndExecutionProductDetailsFaqMoreStarted.getType()) + " product page";
    }
}
