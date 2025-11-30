package com.moneyfarm.sections.paymentorder;

import android.content.Context;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import arrow.core.Either;
import com.moneyfarm.MfViewModel;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.data.p002enum.Platform;
import com.moneyfarm.data.publicApi.PayeeDetails;
import com.moneyfarm.data.publicApi.payment.PaymentOrder;
import com.moneyfarm.data.publicApi.payment.PaymentOrderFrequencyType;
import com.moneyfarm.data.publicApi.payment.PaymentOrderStatus;
import com.moneyfarm.data.utils.ApiResult;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.account.AccountEntity;
import com.moneyfarm.domain.entities.account.AccountProductEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioDefinition;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.instrument.InstrumentUtils;
import io.sentry.protocol.Request;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* compiled from: PaymentOrderDetailViewModel.kt */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0003LMNB\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0014\u0010.\u001a\u0004\u0018\u00010)2\b\u0010/\u001a\u0004\u0018\u00010(H\u0007J\u0018\u00100\u001a\u00020\u00172\b\u0010/\u001a\u0004\u0018\u00010(H\u0087@¢\u0006\u0002\u00101J4\u00102\u001a \u0012\u0004\u0012\u00020\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u001d\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\u001d0\u001b2\u0006\u00103\u001a\u00020\u001cH\u0082@¢\u0006\u0002\u00104J\u001a\u00105\u001a\u0004\u0018\u00010(2\b\u00106\u001a\u0004\u0018\u00010(H\u0087@¢\u0006\u0002\u00101J\u000e\u00107\u001a\u00020\u00172\u0006\u00108\u001a\u00020(J\u000e\u00109\u001a\u00020\u00172\u0006\u00108\u001a\u00020(J\u000e\u0010:\u001a\u00020\u00172\u0006\u00108\u001a\u00020(J\u0006\u0010;\u001a\u00020(J\u0010\u0010<\u001a\u0004\u0018\u00010(2\u0006\u0010=\u001a\u00020\u001cJ\u0010\u0010>\u001a\u0004\u0018\u00010(2\u0006\u0010=\u001a\u00020\u001cJ\u0006\u0010?\u001a\u00020(J\u0006\u0010@\u001a\u00020(J\u0006\u0010A\u001a\u00020(J\u0006\u0010B\u001a\u00020(J\u0006\u0010C\u001a\u00020(J\u0006\u0010D\u001a\u00020(J\u0006\u0010E\u001a\u00020(J\u001c\u0010F\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d2\u0006\u0010=\u001a\u00020\u001cH\u0087@¢\u0006\u0002\u00104J\u0016\u0010G\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001d2\u0006\u0010=\u001a\u00020\u001cH\u0007J\u000e\u0010H\u001a\u00020\u00172\u0006\u0010=\u001a\u00020\u001cJ\u000e\u0010I\u001a\u00020\u00172\u0006\u0010J\u001a\u00020KR\u0013\u0010\u0002\u001a\u00020\u00038G¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u00020\u00058G¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u00128F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00160\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00160\u00128F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0014R2\u0010\u001a\u001a&\u0012\"\u0012 \u0012\u0004\u0012\u00020\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u001d\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\u001d0\u001b0\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R5\u0010 \u001a&\u0012\"\u0012 \u0012\u0004\u0012\u00020\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u001d\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\u001d0\u001b0\u00128F¢\u0006\u0006\u001a\u0004\b!\u0010\u0014R\u0014\u0010\"\u001a\b\u0012\u0004\u0012\u00020#0\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\u00128F¢\u0006\u0006\u001a\u0004\b%\u0010\u0014R(\u0010&\u001a\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020)0'8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b*\u0010+\u001a\u0004\b,\u0010-¨\u0006O"}, d2 = {"Lcom/moneyfarm/sections/paymentorder/PaymentOrderDetailViewModel;", "Lcom/moneyfarm/MfViewModel;", "datamanager", "Lcom/moneyfarm/core/Datamanager;", "userDataSource", "Lcom/moneyfarm/domain/datasource/UserDataSource;", "appRouter", "Lcom/moneyfarm/ds/delegators/AppRouter;", "<init>", "(Lcom/moneyfarm/core/Datamanager;Lcom/moneyfarm/domain/datasource/UserDataSource;Lcom/moneyfarm/ds/delegators/AppRouter;)V", "getDatamanager", "()Lcom/moneyfarm/core/Datamanager;", "getUserDataSource", "()Lcom/moneyfarm/domain/datasource/UserDataSource;", "mLoadingLiveData", "Landroidx/lifecycle/MutableLiveData;", "", "loadingLiveData", "Landroidx/lifecycle/LiveData;", "getLoadingLiveData", "()Landroidx/lifecycle/LiveData;", "mErrorRetryLiveData", "Lkotlin/Function0;", "", "errorRetryLiveData", "getErrorRetryLiveData", "mPaymentOrderDetailLiveData", "Lkotlin/Triple;", "Lcom/moneyfarm/data/publicApi/payment/PaymentOrder;", "", "Lcom/moneyfarm/sections/paymentorder/PaymentOrderDetailViewModel$SummaryEntry;", "Lcom/moneyfarm/sections/paymentorder/PaymentOrderDetailViewModel$TimelineEntry;", "paymentOrderDetailLiveData", "getPaymentOrderDetailLiveData", "mCancelPaymentOrderLiveData", "Lcom/moneyfarm/sections/paymentorder/PaymentOrderDetailViewModel$CancelPaymentOrderData;", "cancelPaymentOrderLiveData", "getCancelPaymentOrderLiveData", "mPayeeDetails", "", "", "Lcom/moneyfarm/data/publicApi/PayeeDetails;", "getMPayeeDetails$annotations", "()V", "getMPayeeDetails", "()Ljava/util/Map;", "getPayeeDetails", "productId", "persistPayeeDetails", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getDetails", "entry", "(Lcom/moneyfarm/data/publicApi/payment/PaymentOrder;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getProductId", "portfolioId", "getPaymentOrder", "paymentOrderId", "cancelPaymentOrder", "confirmPaymentOrder", "getDetailPageTitle", "getDetailTitle", "paymentOrder", "getDetailSubtitle", "getDetailSummaryTitle", "getDetailTimelineTitle", "getDetailTimelineFooter", "getDetailCtaCancel", "getDetailCtaConfirm", "getDetailCtaGotoDashboard", "getDetailCtaLater", "getDetailSummary", "getDetailTimeline", "onCtaCancel", "onCtaGotoDashboard", "context", "Landroid/content/Context;", "SummaryEntry", "TimelineEntry", "CancelPaymentOrderData", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class PaymentOrderDetailViewModel extends MfViewModel {
    public static final int $stable = 8;
    private final AppRouter appRouter;
    private final Datamanager datamanager;
    private final MutableLiveData<CancelPaymentOrderData> mCancelPaymentOrderLiveData;
    private final MutableLiveData<Function0<Unit>> mErrorRetryLiveData;
    private final MutableLiveData<Boolean> mLoadingLiveData;
    private final Map<String, PayeeDetails> mPayeeDetails;
    private final MutableLiveData<Triple<PaymentOrder, List<SummaryEntry>, List<TimelineEntry>>> mPaymentOrderDetailLiveData;
    private final UserDataSource userDataSource;

    /* compiled from: PaymentOrderDetailViewModel.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;

        static {
            int[] iArr = new int[PaymentOrderStatus.values().length];
            try {
                iArr[PaymentOrderStatus.Confirmed.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PaymentOrderStatus.Draft.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[Platform.values().length];
            try {
                iArr2[Platform.IT.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[Platform.UK.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[PaymentOrderFrequencyType.values().length];
            try {
                iArr3[PaymentOrderFrequencyType.Monthly.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr3[PaymentOrderFrequencyType.OneOff.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$2 = iArr3;
        }
    }

    public static /* synthetic */ void getMPayeeDetails$annotations() {
    }

    public PaymentOrderDetailViewModel(Datamanager datamanager, UserDataSource userDataSource, AppRouter appRouter) {
        Intrinsics.checkNotNullParameter(datamanager, "datamanager");
        Intrinsics.checkNotNullParameter(userDataSource, "userDataSource");
        Intrinsics.checkNotNullParameter(appRouter, "appRouter");
        this.datamanager = datamanager;
        this.userDataSource = userDataSource;
        this.appRouter = appRouter;
        this.mLoadingLiveData = new MutableLiveData<>();
        this.mErrorRetryLiveData = new MutableLiveData<>();
        this.mPaymentOrderDetailLiveData = new MutableLiveData<>();
        this.mCancelPaymentOrderLiveData = new MutableLiveData<>();
        this.mPayeeDetails = new LinkedHashMap();
    }

    public final Datamanager getDatamanager() {
        return this.datamanager;
    }

    public final UserDataSource getUserDataSource() {
        return this.userDataSource;
    }

    /* compiled from: PaymentOrderDetailViewModel.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/moneyfarm/sections/paymentorder/PaymentOrderDetailViewModel$SummaryEntry;", "", "title", "", "text", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getText", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class SummaryEntry {
        public static final int $stable = 0;
        private final String text;
        private final String title;

        public static /* synthetic */ SummaryEntry copy$default(SummaryEntry summaryEntry, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = summaryEntry.title;
            }
            if ((i & 2) != 0) {
                str2 = summaryEntry.text;
            }
            return summaryEntry.copy(str, str2);
        }

        /* renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* renamed from: component2, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public final SummaryEntry copy(String title, String text) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(text, "text");
            return new SummaryEntry(title, text);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SummaryEntry)) {
                return false;
            }
            SummaryEntry summaryEntry = (SummaryEntry) other;
            return Intrinsics.areEqual(this.title, summaryEntry.title) && Intrinsics.areEqual(this.text, summaryEntry.text);
        }

        public int hashCode() {
            return (this.title.hashCode() * 31) + this.text.hashCode();
        }

        public String toString() {
            return "SummaryEntry(title=" + this.title + ", text=" + this.text + ")";
        }

        public SummaryEntry(String title, String text) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(text, "text");
            this.title = title;
            this.text = text;
        }

        public final String getText() {
            return this.text;
        }

        public final String getTitle() {
            return this.title;
        }
    }

    /* compiled from: PaymentOrderDetailViewModel.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0003JE\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001f"}, d2 = {"Lcom/moneyfarm/sections/paymentorder/PaymentOrderDetailViewModel$TimelineEntry;", "", "header", "", "title", "subtitle", "cta", "ctaCallback", "Lkotlin/Function0;", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "getHeader", "()Ljava/lang/String;", "getTitle", "getSubtitle", "getCta", "getCtaCallback", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class TimelineEntry {
        public static final int $stable = 0;
        private final String cta;
        private final Function0<Unit> ctaCallback;
        private final String header;
        private final String subtitle;
        private final String title;

        public static /* synthetic */ TimelineEntry copy$default(TimelineEntry timelineEntry, String str, String str2, String str3, String str4, Function0 function0, int i, Object obj) {
            if ((i & 1) != 0) {
                str = timelineEntry.header;
            }
            if ((i & 2) != 0) {
                str2 = timelineEntry.title;
            }
            if ((i & 4) != 0) {
                str3 = timelineEntry.subtitle;
            }
            if ((i & 8) != 0) {
                str4 = timelineEntry.cta;
            }
            if ((i & 16) != 0) {
                function0 = timelineEntry.ctaCallback;
            }
            Function0 function02 = function0;
            String str5 = str3;
            return timelineEntry.copy(str, str2, str5, str4, function02);
        }

        /* renamed from: component1, reason: from getter */
        public final String getHeader() {
            return this.header;
        }

        /* renamed from: component2, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* renamed from: component3, reason: from getter */
        public final String getSubtitle() {
            return this.subtitle;
        }

        /* renamed from: component4, reason: from getter */
        public final String getCta() {
            return this.cta;
        }

        public final Function0<Unit> component5() {
            return this.ctaCallback;
        }

        public final TimelineEntry copy(String header, String title, String subtitle, String cta, Function0<Unit> ctaCallback) {
            Intrinsics.checkNotNullParameter(header, "header");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(subtitle, "subtitle");
            return new TimelineEntry(header, title, subtitle, cta, ctaCallback);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TimelineEntry)) {
                return false;
            }
            TimelineEntry timelineEntry = (TimelineEntry) other;
            return Intrinsics.areEqual(this.header, timelineEntry.header) && Intrinsics.areEqual(this.title, timelineEntry.title) && Intrinsics.areEqual(this.subtitle, timelineEntry.subtitle) && Intrinsics.areEqual(this.cta, timelineEntry.cta) && Intrinsics.areEqual(this.ctaCallback, timelineEntry.ctaCallback);
        }

        public int hashCode() {
            int hashCode = ((((this.header.hashCode() * 31) + this.title.hashCode()) * 31) + this.subtitle.hashCode()) * 31;
            String str = this.cta;
            int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
            Function0<Unit> function0 = this.ctaCallback;
            return hashCode2 + (function0 != null ? function0.hashCode() : 0);
        }

        public String toString() {
            return "TimelineEntry(header=" + this.header + ", title=" + this.title + ", subtitle=" + this.subtitle + ", cta=" + this.cta + ", ctaCallback=" + this.ctaCallback + ")";
        }

        public TimelineEntry(String header, String title, String subtitle, String str, Function0<Unit> function0) {
            Intrinsics.checkNotNullParameter(header, "header");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(subtitle, "subtitle");
            this.header = header;
            this.title = title;
            this.subtitle = subtitle;
            this.cta = str;
            this.ctaCallback = function0;
        }

        public /* synthetic */ TimelineEntry(String str, String str2, String str3, String str4, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : function0);
        }

        public final String getCta() {
            return this.cta;
        }

        public final Function0<Unit> getCtaCallback() {
            return this.ctaCallback;
        }

        public final String getHeader() {
            return this.header;
        }

        public final String getSubtitle() {
            return this.subtitle;
        }

        public final String getTitle() {
            return this.title;
        }
    }

    /* compiled from: PaymentOrderDetailViewModel.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J;\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000e¨\u0006\u001e"}, d2 = {"Lcom/moneyfarm/sections/paymentorder/PaymentOrderDetailViewModel$CancelPaymentOrderData;", "", "paymentOrder", "Lcom/moneyfarm/data/publicApi/payment/PaymentOrder;", "title", "", "subtitle", "ctaConfirm", "ctaAbort", "<init>", "(Lcom/moneyfarm/data/publicApi/payment/PaymentOrder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getPaymentOrder", "()Lcom/moneyfarm/data/publicApi/payment/PaymentOrder;", "getTitle", "()Ljava/lang/String;", "getSubtitle", "getCtaConfirm", "getCtaAbort", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class CancelPaymentOrderData {
        public static final int $stable = 8;
        private final String ctaAbort;
        private final String ctaConfirm;
        private final PaymentOrder paymentOrder;
        private final String subtitle;
        private final String title;

        public static /* synthetic */ CancelPaymentOrderData copy$default(CancelPaymentOrderData cancelPaymentOrderData, PaymentOrder paymentOrder, String str, String str2, String str3, String str4, int i, Object obj) {
            if ((i & 1) != 0) {
                paymentOrder = cancelPaymentOrderData.paymentOrder;
            }
            if ((i & 2) != 0) {
                str = cancelPaymentOrderData.title;
            }
            if ((i & 4) != 0) {
                str2 = cancelPaymentOrderData.subtitle;
            }
            if ((i & 8) != 0) {
                str3 = cancelPaymentOrderData.ctaConfirm;
            }
            if ((i & 16) != 0) {
                str4 = cancelPaymentOrderData.ctaAbort;
            }
            String str5 = str4;
            String str6 = str2;
            return cancelPaymentOrderData.copy(paymentOrder, str, str6, str3, str5);
        }

        /* renamed from: component1, reason: from getter */
        public final PaymentOrder getPaymentOrder() {
            return this.paymentOrder;
        }

        /* renamed from: component2, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* renamed from: component3, reason: from getter */
        public final String getSubtitle() {
            return this.subtitle;
        }

        /* renamed from: component4, reason: from getter */
        public final String getCtaConfirm() {
            return this.ctaConfirm;
        }

        /* renamed from: component5, reason: from getter */
        public final String getCtaAbort() {
            return this.ctaAbort;
        }

        public final CancelPaymentOrderData copy(PaymentOrder paymentOrder, String title, String subtitle, String ctaConfirm, String ctaAbort) {
            Intrinsics.checkNotNullParameter(paymentOrder, "paymentOrder");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(subtitle, "subtitle");
            Intrinsics.checkNotNullParameter(ctaConfirm, "ctaConfirm");
            Intrinsics.checkNotNullParameter(ctaAbort, "ctaAbort");
            return new CancelPaymentOrderData(paymentOrder, title, subtitle, ctaConfirm, ctaAbort);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CancelPaymentOrderData)) {
                return false;
            }
            CancelPaymentOrderData cancelPaymentOrderData = (CancelPaymentOrderData) other;
            return Intrinsics.areEqual(this.paymentOrder, cancelPaymentOrderData.paymentOrder) && Intrinsics.areEqual(this.title, cancelPaymentOrderData.title) && Intrinsics.areEqual(this.subtitle, cancelPaymentOrderData.subtitle) && Intrinsics.areEqual(this.ctaConfirm, cancelPaymentOrderData.ctaConfirm) && Intrinsics.areEqual(this.ctaAbort, cancelPaymentOrderData.ctaAbort);
        }

        public int hashCode() {
            return (((((((this.paymentOrder.hashCode() * 31) + this.title.hashCode()) * 31) + this.subtitle.hashCode()) * 31) + this.ctaConfirm.hashCode()) * 31) + this.ctaAbort.hashCode();
        }

        public String toString() {
            return "CancelPaymentOrderData(paymentOrder=" + this.paymentOrder + ", title=" + this.title + ", subtitle=" + this.subtitle + ", ctaConfirm=" + this.ctaConfirm + ", ctaAbort=" + this.ctaAbort + ")";
        }

        public CancelPaymentOrderData(PaymentOrder paymentOrder, String title, String subtitle, String ctaConfirm, String ctaAbort) {
            Intrinsics.checkNotNullParameter(paymentOrder, "paymentOrder");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(subtitle, "subtitle");
            Intrinsics.checkNotNullParameter(ctaConfirm, "ctaConfirm");
            Intrinsics.checkNotNullParameter(ctaAbort, "ctaAbort");
            this.paymentOrder = paymentOrder;
            this.title = title;
            this.subtitle = subtitle;
            this.ctaConfirm = ctaConfirm;
            this.ctaAbort = ctaAbort;
        }

        public final String getCtaAbort() {
            return this.ctaAbort;
        }

        public final String getCtaConfirm() {
            return this.ctaConfirm;
        }

        public final PaymentOrder getPaymentOrder() {
            return this.paymentOrder;
        }

        public final String getSubtitle() {
            return this.subtitle;
        }

        public final String getTitle() {
            return this.title;
        }
    }

    public final LiveData<Boolean> getLoadingLiveData() {
        return this.mLoadingLiveData;
    }

    public final LiveData<Function0<Unit>> getErrorRetryLiveData() {
        return this.mErrorRetryLiveData;
    }

    public final LiveData<Triple<PaymentOrder, List<SummaryEntry>, List<TimelineEntry>>> getPaymentOrderDetailLiveData() {
        return this.mPaymentOrderDetailLiveData;
    }

    public final LiveData<CancelPaymentOrderData> getCancelPaymentOrderLiveData() {
        return this.mCancelPaymentOrderLiveData;
    }

    public final Map<String, PayeeDetails> getMPayeeDetails() {
        return this.mPayeeDetails;
    }

    public final PayeeDetails getPayeeDetails(String productId) {
        Map<String, PayeeDetails> map = this.mPayeeDetails;
        if (productId == null) {
            productId = "unknown";
        }
        return map.get(productId);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object persistPayeeDetails(String str, Continuation<? super Unit> continuation) {
        PaymentOrderDetailViewModel$persistPayeeDetails$1 paymentOrderDetailViewModel$persistPayeeDetails$1;
        int i;
        String str2;
        PaymentOrderDetailViewModel paymentOrderDetailViewModel;
        ApiResult.Success success;
        PayeeDetails payeeDetails;
        if (continuation instanceof PaymentOrderDetailViewModel$persistPayeeDetails$1) {
            paymentOrderDetailViewModel$persistPayeeDetails$1 = (PaymentOrderDetailViewModel$persistPayeeDetails$1) continuation;
            if ((paymentOrderDetailViewModel$persistPayeeDetails$1.label & Integer.MIN_VALUE) != 0) {
                paymentOrderDetailViewModel$persistPayeeDetails$1.label -= Integer.MIN_VALUE;
                Object obj = paymentOrderDetailViewModel$persistPayeeDetails$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = paymentOrderDetailViewModel$persistPayeeDetails$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    if (getPayeeDetails(str) == null) {
                        Datamanager datamanager = this.datamanager;
                        paymentOrderDetailViewModel$persistPayeeDetails$1.L$0 = str;
                        paymentOrderDetailViewModel$persistPayeeDetails$1.L$1 = this;
                        paymentOrderDetailViewModel$persistPayeeDetails$1.I$0 = 0;
                        paymentOrderDetailViewModel$persistPayeeDetails$1.label = 1;
                        obj = datamanager.getPaymentsCoordinates(str, paymentOrderDetailViewModel$persistPayeeDetails$1);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        str2 = str;
                        paymentOrderDetailViewModel = this;
                    }
                    return Unit.INSTANCE;
                }
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int i2 = paymentOrderDetailViewModel$persistPayeeDetails$1.I$0;
                paymentOrderDetailViewModel = (PaymentOrderDetailViewModel) paymentOrderDetailViewModel$persistPayeeDetails$1.L$1;
                str2 = (String) paymentOrderDetailViewModel$persistPayeeDetails$1.L$0;
                ResultKt.throwOnFailure(obj);
                success = !(obj instanceof ApiResult.Success) ? (ApiResult.Success) obj : null;
                if (success != null && (payeeDetails = (PayeeDetails) success.getValue()) != null) {
                    Map<String, PayeeDetails> map = paymentOrderDetailViewModel.mPayeeDetails;
                    if (str2 == null) {
                        str2 = "unknown";
                    }
                    map.put(str2, payeeDetails);
                    Unit unit = Unit.INSTANCE;
                }
                return Unit.INSTANCE;
            }
        }
        paymentOrderDetailViewModel$persistPayeeDetails$1 = new PaymentOrderDetailViewModel$persistPayeeDetails$1(this, continuation);
        Object obj2 = paymentOrderDetailViewModel$persistPayeeDetails$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = paymentOrderDetailViewModel$persistPayeeDetails$1.label;
        if (i != 0) {
        }
        if (!(obj2 instanceof ApiResult.Success)) {
        }
        if (success != null) {
            Map<String, PayeeDetails> map2 = paymentOrderDetailViewModel.mPayeeDetails;
            if (str2 == null) {
            }
            map2.put(str2, payeeDetails);
            Unit unit2 = Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:15:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getDetails(PaymentOrder paymentOrder, Continuation<? super Triple<PaymentOrder, ? extends List<SummaryEntry>, ? extends List<TimelineEntry>>> continuation) {
        PaymentOrderDetailViewModel$getDetails$1 paymentOrderDetailViewModel$getDetails$1;
        int i;
        PaymentOrder paymentOrder2;
        if (continuation instanceof PaymentOrderDetailViewModel$getDetails$1) {
            paymentOrderDetailViewModel$getDetails$1 = (PaymentOrderDetailViewModel$getDetails$1) continuation;
            if ((paymentOrderDetailViewModel$getDetails$1.label & Integer.MIN_VALUE) != 0) {
                paymentOrderDetailViewModel$getDetails$1.label -= Integer.MIN_VALUE;
                Object obj = paymentOrderDetailViewModel$getDetails$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = paymentOrderDetailViewModel$getDetails$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    paymentOrderDetailViewModel$getDetails$1.L$0 = paymentOrder;
                    paymentOrderDetailViewModel$getDetails$1.L$1 = paymentOrder;
                    paymentOrderDetailViewModel$getDetails$1.label = 1;
                    obj = getDetailSummary(paymentOrder, paymentOrderDetailViewModel$getDetails$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    paymentOrder2 = paymentOrder;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    paymentOrder = (PaymentOrder) paymentOrderDetailViewModel$getDetails$1.L$1;
                    paymentOrder2 = (PaymentOrder) paymentOrderDetailViewModel$getDetails$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                return new Triple(paymentOrder, obj, getDetailTimeline(paymentOrder2));
            }
        }
        paymentOrderDetailViewModel$getDetails$1 = new PaymentOrderDetailViewModel$getDetails$1(this, continuation);
        Object obj2 = paymentOrderDetailViewModel$getDetails$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = paymentOrderDetailViewModel$getDetails$1.label;
        if (i != 0) {
        }
        return new Triple(paymentOrder, obj2, getDetailTimeline(paymentOrder2));
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getProductId(String str, Continuation<? super String> continuation) {
        PaymentOrderDetailViewModel$getProductId$1 paymentOrderDetailViewModel$getProductId$1;
        int i;
        List list;
        Object obj;
        AccountProductEntity product;
        if (continuation instanceof PaymentOrderDetailViewModel$getProductId$1) {
            paymentOrderDetailViewModel$getProductId$1 = (PaymentOrderDetailViewModel$getProductId$1) continuation;
            if ((paymentOrderDetailViewModel$getProductId$1.label & Integer.MIN_VALUE) != 0) {
                paymentOrderDetailViewModel$getProductId$1.label -= Integer.MIN_VALUE;
                Object obj2 = paymentOrderDetailViewModel$getProductId$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = paymentOrderDetailViewModel$getProductId$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj2);
                    if (str != null) {
                        UserDataSource userDataSource = this.userDataSource;
                        paymentOrderDetailViewModel$getProductId$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                        paymentOrderDetailViewModel$getProductId$1.L$1 = str;
                        paymentOrderDetailViewModel$getProductId$1.I$0 = 0;
                        paymentOrderDetailViewModel$getProductId$1.label = 1;
                        obj2 = userDataSource.getAccounts(paymentOrderDetailViewModel$getProductId$1);
                        if (obj2 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    return null;
                }
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int i2 = paymentOrderDetailViewModel$getProductId$1.I$0;
                str = (String) paymentOrderDetailViewModel$getProductId$1.L$1;
                ResultKt.throwOnFailure(obj2);
                list = (List) ((Either) obj2).getOrNull();
                if (list != null) {
                    Iterator it = list.iterator();
                    loop0: while (true) {
                        if (!it.hasNext()) {
                            obj = null;
                            break;
                        }
                        obj = it.next();
                        List<AccountEntity.PortfolioPreview> portfolioPreviews = ((AccountEntity) obj).getPortfolioPreviews();
                        if (!(portfolioPreviews instanceof Collection) || !portfolioPreviews.isEmpty()) {
                            Iterator<T> it2 = portfolioPreviews.iterator();
                            while (it2.hasNext()) {
                                if (Intrinsics.areEqual(((AccountEntity.PortfolioPreview) it2.next()).getId(), str)) {
                                    break loop0;
                                }
                            }
                        }
                    }
                    AccountEntity accountEntity = (AccountEntity) obj;
                    if (accountEntity != null && (product = accountEntity.getProduct()) != null) {
                        return product.getId();
                    }
                }
                return null;
            }
        }
        paymentOrderDetailViewModel$getProductId$1 = new PaymentOrderDetailViewModel$getProductId$1(this, continuation);
        Object obj22 = paymentOrderDetailViewModel$getProductId$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = paymentOrderDetailViewModel$getProductId$1.label;
        if (i != 0) {
        }
        list = (List) ((Either) obj22).getOrNull();
        if (list != null) {
        }
        return null;
    }

    public final void getPaymentOrder(String paymentOrderId) {
        Intrinsics.checkNotNullParameter(paymentOrderId, "paymentOrderId");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new PaymentOrderDetailViewModel$getPaymentOrder$1(this, paymentOrderId, null), 3, null);
    }

    public final void cancelPaymentOrder(String paymentOrderId) {
        Intrinsics.checkNotNullParameter(paymentOrderId, "paymentOrderId");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new PaymentOrderDetailViewModel$cancelPaymentOrder$1(this, paymentOrderId, null), 3, null);
    }

    public final void confirmPaymentOrder(String paymentOrderId) {
        Intrinsics.checkNotNullParameter(paymentOrderId, "paymentOrderId");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new PaymentOrderDetailViewModel$confirmPaymentOrder$1(this, paymentOrderId, null), 3, null);
    }

    public final String getDetailPageTitle() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14551getPaymentOrderDetailsPageTitleJxLJQgU(), new MfSParam[0]);
    }

    public final String getDetailTitle(PaymentOrder paymentOrder) {
        Intrinsics.checkNotNullParameter(paymentOrder, "paymentOrder");
        int i = WhenMappings.$EnumSwitchMapping$0[paymentOrder.getStatus().ordinal()];
        if (i == 1) {
            return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14543getPaymentOrderDetailsBankTransferConfirmedTitleJxLJQgU(), new MfSParam[0]);
        }
        if (i != 2) {
            return null;
        }
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14545getPaymentOrderDetailsBankTransferDraftTitleJxLJQgU(), new MfSParam[0]);
    }

    public final String getDetailSubtitle(PaymentOrder paymentOrder) {
        Intrinsics.checkNotNullParameter(paymentOrder, "paymentOrder");
        int i = WhenMappings.$EnumSwitchMapping$0[paymentOrder.getStatus().ordinal()];
        if (i == 1) {
            return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14542getPaymentOrderDetailsBankTransferConfirmedSubtitleJxLJQgU(), new MfSParam[0]);
        }
        if (i != 2) {
            return null;
        }
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14544getPaymentOrderDetailsBankTransferDraftSubtitleJxLJQgU(), new MfSParam[0]);
    }

    public final String getDetailSummaryTitle() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14564getPaymentOrderDetailsSummaryTitleJxLJQgU(), new MfSParam[0]);
    }

    public final String getDetailTimelineTitle() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14577getPaymentOrderDetailsTimelineTitleJxLJQgU(), new MfSParam[0]);
    }

    public final String getDetailTimelineFooter() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14546getPaymentOrderDetailsConfirmedFooterJxLJQgU(), new MfSParam[0]);
    }

    public final String getDetailCtaCancel() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14547getPaymentOrderDetailsCtaCancelJxLJQgU(), new MfSParam[0]);
    }

    public final String getDetailCtaConfirm() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14548getPaymentOrderDetailsCtaConfirmJxLJQgU(), new MfSParam[0]);
    }

    public final String getDetailCtaGotoDashboard() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14549getPaymentOrderDetailsCtaGotoDashboardJxLJQgU(), new MfSParam[0]);
    }

    public final String getDetailCtaLater() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14550getPaymentOrderDetailsCtaLaterJxLJQgU(), new MfSParam[0]);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x007d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getDetailSummary(PaymentOrder paymentOrder, Continuation<? super List<SummaryEntry>> continuation) {
        PaymentOrderDetailViewModel$getDetailSummary$1 paymentOrderDetailViewModel$getDetailSummary$1;
        int i;
        PaymentOrder paymentOrder2;
        PaymentOrderDetailViewModel paymentOrderDetailViewModel;
        List list;
        int i2;
        List list2;
        PayeeDetails payeeDetails;
        int i3;
        String str;
        String paymentReference;
        int i4;
        String str2;
        String m12700smithersCeaDx_A;
        String portfolioId;
        List list3;
        String str3;
        PaymentOrder paymentOrder3;
        List list4;
        String str4;
        String str5;
        PortfolioDefinition portfolioDefinition;
        String name;
        if (continuation instanceof PaymentOrderDetailViewModel$getDetailSummary$1) {
            paymentOrderDetailViewModel$getDetailSummary$1 = (PaymentOrderDetailViewModel$getDetailSummary$1) continuation;
            if ((paymentOrderDetailViewModel$getDetailSummary$1.label & Integer.MIN_VALUE) != 0) {
                paymentOrderDetailViewModel$getDetailSummary$1.label -= Integer.MIN_VALUE;
                Object obj = paymentOrderDetailViewModel$getDetailSummary$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = paymentOrderDetailViewModel$getDetailSummary$1.label;
                String str6 = InstrumentUtils.INSTRUMENT_VALUE_PLACEHOLDER;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    ArrayList arrayList = new ArrayList();
                    String portfolioId2 = paymentOrder.getDestination().getPortfolioId();
                    paymentOrder2 = paymentOrder;
                    paymentOrderDetailViewModel$getDetailSummary$1.L$0 = paymentOrder2;
                    paymentOrderDetailViewModel$getDetailSummary$1.L$1 = arrayList;
                    paymentOrderDetailViewModel$getDetailSummary$1.L$2 = arrayList;
                    paymentOrderDetailViewModel$getDetailSummary$1.L$3 = this;
                    paymentOrderDetailViewModel$getDetailSummary$1.I$0 = 0;
                    paymentOrderDetailViewModel$getDetailSummary$1.label = 1;
                    Object productId = getProductId(portfolioId2, paymentOrderDetailViewModel$getDetailSummary$1);
                    if (productId != coroutine_suspended) {
                        paymentOrderDetailViewModel = this;
                        list = arrayList;
                        i2 = 0;
                        obj = productId;
                        list2 = list;
                    }
                    return coroutine_suspended;
                }
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i5 = paymentOrderDetailViewModel$getDetailSummary$1.I$1;
                    int i6 = paymentOrderDetailViewModel$getDetailSummary$1.I$0;
                    str3 = (String) paymentOrderDetailViewModel$getDetailSummary$1.L$6;
                    list2 = (List) paymentOrderDetailViewModel$getDetailSummary$1.L$3;
                    list3 = (List) paymentOrderDetailViewModel$getDetailSummary$1.L$2;
                    list4 = (List) paymentOrderDetailViewModel$getDetailSummary$1.L$1;
                    paymentOrder3 = (PaymentOrder) paymentOrderDetailViewModel$getDetailSummary$1.L$0;
                    ResultKt.throwOnFailure(obj);
                    portfolioDefinition = (PortfolioDefinition) ((Either) obj).getOrNull();
                    if (portfolioDefinition != null && (name = portfolioDefinition.getName()) != null) {
                        str6 = name;
                    }
                    paymentOrder2 = paymentOrder3;
                    list = list4;
                    m12700smithersCeaDx_A = str3;
                    list2.add(new SummaryEntry(m12700smithersCeaDx_A, str6));
                    list3.add(new SummaryEntry(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14552getPaymentOrderDetailsSummaryOrderAmountJxLJQgU(), new MfSParam[0]), MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, paymentOrder2.getAmount(), false, null, 6, null)));
                    return list;
                }
                int i7 = paymentOrderDetailViewModel$getDetailSummary$1.I$0;
                PaymentOrderDetailViewModel paymentOrderDetailViewModel2 = (PaymentOrderDetailViewModel) paymentOrderDetailViewModel$getDetailSummary$1.L$3;
                List list5 = (List) paymentOrderDetailViewModel$getDetailSummary$1.L$2;
                list = (List) paymentOrderDetailViewModel$getDetailSummary$1.L$1;
                PaymentOrder paymentOrder4 = (PaymentOrder) paymentOrderDetailViewModel$getDetailSummary$1.L$0;
                ResultKt.throwOnFailure(obj);
                i2 = i7;
                list2 = list5;
                paymentOrderDetailViewModel = paymentOrderDetailViewModel2;
                paymentOrder2 = paymentOrder4;
                payeeDetails = paymentOrderDetailViewModel.getPayeeDetails((String) obj);
                String m12700smithersCeaDx_A2 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14560getPaymentOrderDetailsSummaryPayeeJxLJQgU(), new MfSParam[0]);
                if (payeeDetails != null || (r14 = payeeDetails.getPayeeName()) == null) {
                    String str7 = InstrumentUtils.INSTRUMENT_VALUE_PLACEHOLDER;
                }
                list2.add(new SummaryEntry(m12700smithersCeaDx_A2, str7));
                i3 = WhenMappings.$EnumSwitchMapping$1[this.datamanager.getPlatform().ordinal()];
                if (i3 != 1) {
                    String m12700smithersCeaDx_A3 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14562getPaymentOrderDetailsSummaryPayeeIbanJxLJQgU(), new MfSParam[0]);
                    PayeeDetails.AccountNumber accountNumber = payeeDetails != null ? payeeDetails.getAccountNumber() : null;
                    PayeeDetails.AccountNumber.Iban iban = accountNumber instanceof PayeeDetails.AccountNumber.Iban ? (PayeeDetails.AccountNumber.Iban) accountNumber : null;
                    if (iban == null || (str = iban.getIban()) == null) {
                        str = InstrumentUtils.INSTRUMENT_VALUE_PLACEHOLDER;
                    }
                    list2.add(new SummaryEntry(m12700smithersCeaDx_A3, str));
                } else {
                    if (i3 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    String m12700smithersCeaDx_A4 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14561getPaymentOrderDetailsSummaryPayeeAccountNumberJxLJQgU(), new MfSParam[0]);
                    PayeeDetails.AccountNumber accountNumber2 = payeeDetails != null ? payeeDetails.getAccountNumber() : null;
                    PayeeDetails.AccountNumber.SortCodeAccountNumber sortCodeAccountNumber = accountNumber2 instanceof PayeeDetails.AccountNumber.SortCodeAccountNumber ? (PayeeDetails.AccountNumber.SortCodeAccountNumber) accountNumber2 : null;
                    if (sortCodeAccountNumber == null || (str4 = sortCodeAccountNumber.getAccountNumber()) == null) {
                        str4 = InstrumentUtils.INSTRUMENT_VALUE_PLACEHOLDER;
                    }
                    list2.add(new SummaryEntry(m12700smithersCeaDx_A4, str4));
                    String m12700smithersCeaDx_A5 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14563getPaymentOrderDetailsSummaryPayeeSortCodeJxLJQgU(), new MfSParam[0]);
                    PayeeDetails.AccountNumber accountNumber3 = payeeDetails != null ? payeeDetails.getAccountNumber() : null;
                    PayeeDetails.AccountNumber.SortCodeAccountNumber sortCodeAccountNumber2 = accountNumber3 instanceof PayeeDetails.AccountNumber.SortCodeAccountNumber ? (PayeeDetails.AccountNumber.SortCodeAccountNumber) accountNumber3 : null;
                    if (sortCodeAccountNumber2 == null || (str5 = sortCodeAccountNumber2.getSortCode()) == null) {
                        str5 = InstrumentUtils.INSTRUMENT_VALUE_PLACEHOLDER;
                    }
                    list2.add(new SummaryEntry(m12700smithersCeaDx_A5, str5));
                }
                String m12700smithersCeaDx_A6 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14559getPaymentOrderDetailsSummaryOrderUniqueReferenceJxLJQgU(), new MfSParam[0]);
                paymentReference = paymentOrder2.getPaymentMethod().getDetails().getPaymentReference();
                if (paymentReference == null) {
                    paymentReference = "";
                }
                list2.add(new SummaryEntry(m12700smithersCeaDx_A6, paymentReference));
                i4 = WhenMappings.$EnumSwitchMapping$2[paymentOrder2.getFrequency().getType().ordinal()];
                if (i4 != 1) {
                    list2.add(new SummaryEntry(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14555getPaymentOrderDetailsSummaryOrderFrequencyJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14556getPaymentOrderDetailsSummaryOrderMonthlyJxLJQgU(), new MfSParam[0])));
                    String m12700smithersCeaDx_A7 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14557getPaymentOrderDetailsSummaryOrderMonthlyDayOfMonthJxLJQgU(), new MfSParam[0]);
                    Integer day = paymentOrder2.getFrequency().getDay();
                    if (day == null || (str2 = day.toString()) == null) {
                        str2 = InstrumentUtils.INSTRUMENT_VALUE_PLACEHOLDER;
                    }
                    list2.add(new SummaryEntry(m12700smithersCeaDx_A7, str2));
                } else {
                    if (i4 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    list2.add(new SummaryEntry(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14555getPaymentOrderDetailsSummaryOrderFrequencyJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14558getPaymentOrderDetailsSummaryOrderOneOffJxLJQgU(), new MfSParam[0])));
                }
                m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14554getPaymentOrderDetailsSummaryOrderDestinationJxLJQgU(), new MfSParam[0]);
                portfolioId = paymentOrder2.getDestination().getPortfolioId();
                if (portfolioId == null) {
                    UserDataSource userDataSource = this.userDataSource;
                    paymentOrderDetailViewModel$getDetailSummary$1.L$0 = paymentOrder2;
                    paymentOrderDetailViewModel$getDetailSummary$1.L$1 = list;
                    paymentOrderDetailViewModel$getDetailSummary$1.L$2 = list2;
                    paymentOrderDetailViewModel$getDetailSummary$1.L$3 = list2;
                    paymentOrderDetailViewModel$getDetailSummary$1.L$4 = SpillingKt.nullOutSpilledVariable(payeeDetails);
                    paymentOrderDetailViewModel$getDetailSummary$1.L$5 = SpillingKt.nullOutSpilledVariable(portfolioId);
                    paymentOrderDetailViewModel$getDetailSummary$1.L$6 = m12700smithersCeaDx_A;
                    paymentOrderDetailViewModel$getDetailSummary$1.I$0 = i2;
                    paymentOrderDetailViewModel$getDetailSummary$1.I$1 = 0;
                    paymentOrderDetailViewModel$getDetailSummary$1.label = 2;
                    obj = userDataSource.getPortfolioDetail(portfolioId, paymentOrderDetailViewModel$getDetailSummary$1);
                    if (obj != coroutine_suspended) {
                        list3 = list2;
                        str3 = m12700smithersCeaDx_A;
                        paymentOrder3 = paymentOrder2;
                        list4 = list;
                        portfolioDefinition = (PortfolioDefinition) ((Either) obj).getOrNull();
                        if (portfolioDefinition != null) {
                            str6 = name;
                        }
                        paymentOrder2 = paymentOrder3;
                        list = list4;
                        m12700smithersCeaDx_A = str3;
                        list2.add(new SummaryEntry(m12700smithersCeaDx_A, str6));
                        list3.add(new SummaryEntry(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14552getPaymentOrderDetailsSummaryOrderAmountJxLJQgU(), new MfSParam[0]), MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, paymentOrder2.getAmount(), false, null, 6, null)));
                        return list;
                    }
                    return coroutine_suspended;
                }
                str6 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14553getPaymentOrderDetailsSummaryOrderAvailableCashJxLJQgU(), new MfSParam[0]);
                list3 = list2;
                list2.add(new SummaryEntry(m12700smithersCeaDx_A, str6));
                list3.add(new SummaryEntry(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14552getPaymentOrderDetailsSummaryOrderAmountJxLJQgU(), new MfSParam[0]), MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, paymentOrder2.getAmount(), false, null, 6, null)));
                return list;
            }
        }
        paymentOrderDetailViewModel$getDetailSummary$1 = new PaymentOrderDetailViewModel$getDetailSummary$1(this, continuation);
        Object obj2 = paymentOrderDetailViewModel$getDetailSummary$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = paymentOrderDetailViewModel$getDetailSummary$1.label;
        String str62 = InstrumentUtils.INSTRUMENT_VALUE_PLACEHOLDER;
        if (i != 0) {
        }
        payeeDetails = paymentOrderDetailViewModel.getPayeeDetails((String) obj2);
        String m12700smithersCeaDx_A22 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14560getPaymentOrderDetailsSummaryPayeeJxLJQgU(), new MfSParam[0]);
        if (payeeDetails != null) {
        }
        String str72 = InstrumentUtils.INSTRUMENT_VALUE_PLACEHOLDER;
        list2.add(new SummaryEntry(m12700smithersCeaDx_A22, str72));
        i3 = WhenMappings.$EnumSwitchMapping$1[this.datamanager.getPlatform().ordinal()];
        if (i3 != 1) {
        }
        String m12700smithersCeaDx_A62 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14559getPaymentOrderDetailsSummaryOrderUniqueReferenceJxLJQgU(), new MfSParam[0]);
        paymentReference = paymentOrder2.getPaymentMethod().getDetails().getPaymentReference();
        if (paymentReference == null) {
        }
        list2.add(new SummaryEntry(m12700smithersCeaDx_A62, paymentReference));
        i4 = WhenMappings.$EnumSwitchMapping$2[paymentOrder2.getFrequency().getType().ordinal()];
        if (i4 != 1) {
        }
        m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14554getPaymentOrderDetailsSummaryOrderDestinationJxLJQgU(), new MfSParam[0]);
        portfolioId = paymentOrder2.getDestination().getPortfolioId();
        if (portfolioId == null) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final List<TimelineEntry> getDetailTimeline(final PaymentOrder paymentOrder) {
        Intrinsics.checkNotNullParameter(paymentOrder, "paymentOrder");
        ArrayList arrayList = new ArrayList();
        String formatDateLongDayMonthYear = MfStringUtils.INSTANCE.formatDateLongDayMonthYear(paymentOrder.getConfirmedAt());
        if (formatDateLongDayMonthYear == null) {
            formatDateLongDayMonthYear = InstrumentUtils.INSTRUMENT_VALUE_PLACEHOLDER;
        }
        arrayList.add(new TimelineEntry(formatDateLongDayMonthYear, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14576getPaymentOrderDetailsTimelineSetupTitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14575getPaymentOrderDetailsTimelineSetupFooterJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14574getPaymentOrderDetailsTimelineSetupCtaCancelJxLJQgU(), new MfSParam[0]), new Function0() { // from class: com.moneyfarm.sections.paymentorder.PaymentOrderDetailViewModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit detailTimeline$lambda$8$lambda$7;
                detailTimeline$lambda$8$lambda$7 = PaymentOrderDetailViewModel.getDetailTimeline$lambda$8$lambda$7(PaymentOrderDetailViewModel.this, paymentOrder);
                return detailTimeline$lambda$8$lambda$7;
            }
        }));
        arrayList.add(new TimelineEntry(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14572getPaymentOrderDetailsTimelineReceivedHeaderJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14573getPaymentOrderDetailsTimelineReceivedTitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14571getPaymentOrderDetailsTimelineReceivedFooterJxLJQgU(), new MfSParam[0]), null, null, 24, null));
        Object[] objArr = 0 == true ? 1 : 0;
        arrayList.add(new TimelineEntry(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14566getPaymentOrderDetailsTimelineInvestedHeaderJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14567getPaymentOrderDetailsTimelineInvestedTitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14565getPaymentOrderDetailsTimelineInvestedFooterJxLJQgU(), new MfSParam[0]), objArr, null, 24, null));
        if (paymentOrder.getFrequency().getType() == PaymentOrderFrequencyType.Monthly) {
            arrayList.add(new TimelineEntry(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14569getPaymentOrderDetailsTimelineMonthlyHeaderJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14570getPaymentOrderDetailsTimelineMonthlyTitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14568getPaymentOrderDetailsTimelineMonthlyFooterJxLJQgU(), new MfSParam[0]), null, null, 24, null));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getDetailTimeline$lambda$8$lambda$7(PaymentOrderDetailViewModel paymentOrderDetailViewModel, PaymentOrder paymentOrder) {
        paymentOrderDetailViewModel.onCtaCancel(paymentOrder);
        return Unit.INSTANCE;
    }

    public final void onCtaCancel(PaymentOrder paymentOrder) {
        Intrinsics.checkNotNullParameter(paymentOrder, "paymentOrder");
        this.mCancelPaymentOrderLiveData.setValue(new CancelPaymentOrderData(paymentOrder, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14541getPaymentOrderDetailsBankTransferCancelTitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14540getPaymentOrderDetailsBankTransferCancelSubtitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14539getPaymentOrderDetailsBankTransferCancelCtaConfirmJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14538getPaymentOrderDetailsBankTransferCancelCtaAbortJxLJQgU(), new MfSParam[0])));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void onCtaGotoDashboard(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        AppRouter.navigateTo$default(this.appRouter, context, new AppRoute.RouteToDashboard(null, 1, 0 == true ? 1 : 0), false, 4, null);
    }
}
