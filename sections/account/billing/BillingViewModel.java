package com.moneyfarm.sections.account.billing;

import android.app.Activity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ViewModelKt;
import com.moneyfarm.MfViewModel;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.core.facilities.featureproviding.Feature;
import com.moneyfarm.core.facilities.featureproviding.FeatureProviders;
import com.moneyfarm.data.network.client.MfClientManager;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.payment.InvoiceEntity;
import com.moneyfarm.domain.repository.PaymentRepository;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import io.sentry.protocol.Request;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okhttp3.ResponseBody;

/* compiled from: BillingViewModel.kt */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0002./B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\u001a\u001a\u00020\u001bJ$\u0010\u001c\u001a\u00020\u001d2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00170\u001f2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00190\u001fH\u0002J\u000e\u0010!\u001a\u00020\u001b2\u0006\u0010\"\u001a\u00020\u0019J(\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010&2\u0006\u0010'\u001a\u00020(2\u000e\u0010)\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010+0*J(\u0010,\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010&2\u0006\u0010-\u001a\u00020(2\u000e\u0010)\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010+0*R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\b\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\u0016X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00060"}, d2 = {"Lcom/moneyfarm/sections/account/billing/BillingViewModel;", "Lcom/moneyfarm/MfViewModel;", "paymentRepository", "Lcom/moneyfarm/domain/repository/PaymentRepository;", "datamanager", "Lcom/moneyfarm/core/Datamanager;", "<init>", "(Lcom/moneyfarm/domain/repository/PaymentRepository;Lcom/moneyfarm/core/Datamanager;)V", "inviteAFriendFeatureActive", "", "getInviteAFriendFeatureActive", "()Z", "inviteAFriendFeatureActive$delegate", "Lkotlin/Lazy;", "_viewState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/moneyfarm/sections/account/billing/BillingViewModel$BillingViewState;", "viewState", "Lkotlinx/coroutines/flow/StateFlow;", "getViewState", "()Lkotlinx/coroutines/flow/StateFlow;", "mFetchedInvoices", "", "Lcom/moneyfarm/domain/entities/payment/InvoiceEntity;", "mFilterYears", "", "loadInvoices", "Lkotlinx/coroutines/Job;", "createBillingState", "Lcom/moneyfarm/sections/account/billing/BillingViewModel$BillingViewState$BillingState;", "invoices", "", "years", "changeFilter", "year", "getInvoiceFile", "", "activity", "Landroid/app/Activity;", "invoiceId", "", "callback", "Lcom/moneyfarm/data/network/client/MfClientManager$MFCallback;", "Lokhttp3/ResponseBody;", "getChargedDiscrepancyFile", "discrepancyId", "BillingItem", "BillingViewState", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class BillingViewModel extends MfViewModel {
    public static final int $stable = 8;
    private final MutableStateFlow<BillingViewState> _viewState;
    private final Datamanager datamanager;

    /* renamed from: inviteAFriendFeatureActive$delegate, reason: from kotlin metadata */
    private final Lazy inviteAFriendFeatureActive;
    private final List<InvoiceEntity> mFetchedInvoices;
    private final List<Integer> mFilterYears;
    private final PaymentRepository paymentRepository;
    private final StateFlow<BillingViewState> viewState;

    public BillingViewModel(PaymentRepository paymentRepository, Datamanager datamanager) {
        Intrinsics.checkNotNullParameter(paymentRepository, "paymentRepository");
        Intrinsics.checkNotNullParameter(datamanager, "datamanager");
        this.paymentRepository = paymentRepository;
        this.datamanager = datamanager;
        this.inviteAFriendFeatureActive = LazyKt.lazy(new Function0() { // from class: com.moneyfarm.sections.account.billing.BillingViewModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                boolean inviteAFriendFeatureActive_delegate$lambda$0;
                inviteAFriendFeatureActive_delegate$lambda$0 = BillingViewModel.inviteAFriendFeatureActive_delegate$lambda$0();
                return Boolean.valueOf(inviteAFriendFeatureActive_delegate$lambda$0);
            }
        });
        MutableStateFlow<BillingViewState> MutableStateFlow = StateFlowKt.MutableStateFlow(BillingViewState.Loading.INSTANCE);
        this._viewState = MutableStateFlow;
        this.viewState = FlowKt.asStateFlow(MutableStateFlow);
        this.mFetchedInvoices = new ArrayList();
        this.mFilterYears = new ArrayList();
    }

    private final boolean getInviteAFriendFeatureActive() {
        return ((Boolean) this.inviteAFriendFeatureActive.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean inviteAFriendFeatureActive_delegate$lambda$0() {
        return FeatureProviders.INSTANCE.isEnabled(new Feature.InviteAFriendInvoicePage());
    }

    public final StateFlow<BillingViewState> getViewState() {
        return this.viewState;
    }

    public final Job loadInvoices() {
        Job launch$default;
        launch$default = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new BillingViewModel$loadInvoices$1(this, null), 3, null);
        return launch$default;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final BillingViewState.BillingState createBillingState(List<InvoiceEntity> invoices, List<Integer> years) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        boolean z = true;
        if (invoices.isEmpty()) {
            arrayList.add(BillingItem.EmptyList.INSTANCE);
        } else {
            Iterator<T> it = years.iterator();
            while (it.hasNext()) {
                int intValue = ((Number) it.next()).intValue();
                arrayList.add(new BillingItem.DateHeader(String.valueOf(intValue)));
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : invoices) {
                    Calendar calendar = Calendar.getInstance();
                    Date parseServerDate = MfStringUtils.INSTANCE.parseServerDate(((InvoiceEntity) obj).getIssuedAt());
                    if (parseServerDate != null) {
                        calendar.setTime(parseServerDate);
                        if (calendar.get(z ? 1 : 0) == intValue) {
                            arrayList2.add(obj);
                        }
                    }
                }
                ArrayList<InvoiceEntity> arrayList3 = arrayList2;
                ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
                for (InvoiceEntity invoiceEntity : arrayList3) {
                    String formatDateLongMonthYear = MfStringUtils.INSTANCE.formatDateLongMonthYear(invoiceEntity.getIssuedAt(), z);
                    String formatAmount$default = MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, invoiceEntity.getAmountToPay().doubleValue(), false, false, (String) null, false, 30, (Object) null);
                    List<InvoiceEntity.Discrepancy> discrepancies = invoiceEntity.getDiscrepancies();
                    ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(discrepancies, 10));
                    for (InvoiceEntity.Discrepancy discrepancy : discrepancies) {
                        arrayList5.add(new BillingItem.Invoice.Discrepancy(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12724getAccountBillingDiscrepancyJxLJQgU(), new MfSParam[i]), MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, discrepancy.getAmountToPay().doubleValue(), false, false, (String) null, false, 30, (Object) null), MfStringUtils.INSTANCE.formatDateLong(discrepancy.getIssuedAt()), discrepancy));
                        i = 0;
                    }
                    arrayList4.add(new BillingItem.Invoice(formatDateLongMonthYear, formatAmount$default, arrayList5, invoiceEntity));
                    i = 0;
                    z = true;
                }
                arrayList.addAll(arrayList4);
                i = 0;
                z = true;
            }
        }
        return new BillingViewState.BillingState(arrayList, this.mFilterYears, !arrayList.contains(BillingItem.EmptyList.INSTANCE) && getInviteAFriendFeatureActive());
    }

    public final Job changeFilter(int year) {
        Job launch$default;
        launch$default = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new BillingViewModel$changeFilter$1(this, year, null), 3, null);
        return launch$default;
    }

    public final void getInvoiceFile(Activity activity, String invoiceId, MfClientManager.MFCallback<? super ResponseBody> callback) {
        Intrinsics.checkNotNullParameter(invoiceId, "invoiceId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.datamanager.getInvoiceFile(activity, invoiceId, callback);
    }

    public final void getChargedDiscrepancyFile(Activity activity, String discrepancyId, MfClientManager.MFCallback<? super ResponseBody> callback) {
        Intrinsics.checkNotNullParameter(discrepancyId, "discrepancyId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.datamanager.getChargedDiscrepancyFile(activity, discrepancyId, callback);
    }

    /* compiled from: BillingViewModel.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bw\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/account/billing/BillingViewModel$BillingItem;", "", "DateHeader", "EmptyList", "Invoice", "Lcom/moneyfarm/sections/account/billing/BillingViewModel$BillingItem$DateHeader;", "Lcom/moneyfarm/sections/account/billing/BillingViewModel$BillingItem$EmptyList;", "Lcom/moneyfarm/sections/account/billing/BillingViewModel$BillingItem$Invoice;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public interface BillingItem {

        /* compiled from: BillingViewModel.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/sections/account/billing/BillingViewModel$BillingItem$DateHeader;", "Lcom/moneyfarm/sections/account/billing/BillingViewModel$BillingItem;", "label", "", "<init>", "(Ljava/lang/String;)V", "getLabel", "()Ljava/lang/String;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class DateHeader implements BillingItem {
            public static final int $stable = 0;
            private final String label;

            public DateHeader(String label) {
                Intrinsics.checkNotNullParameter(label, "label");
                this.label = label;
            }

            public final String getLabel() {
                return this.label;
            }
        }

        /* compiled from: BillingViewModel.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/sections/account/billing/BillingViewModel$BillingItem$EmptyList;", "Lcom/moneyfarm/sections/account/billing/BillingViewModel$BillingItem;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class EmptyList implements BillingItem {
            public static final int $stable = 0;
            public static final EmptyList INSTANCE = new EmptyList();

            private EmptyList() {
            }
        }

        /* compiled from: BillingViewModel.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0013B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/sections/account/billing/BillingViewModel$BillingItem$Invoice;", "Lcom/moneyfarm/sections/account/billing/BillingViewModel$BillingItem;", "title", "", "text", "discrepancies", "", "Lcom/moneyfarm/sections/account/billing/BillingViewModel$BillingItem$Invoice$Discrepancy;", "ref", "Lcom/moneyfarm/domain/entities/payment/InvoiceEntity;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/moneyfarm/domain/entities/payment/InvoiceEntity;)V", "getTitle", "()Ljava/lang/String;", "getText", "getDiscrepancies", "()Ljava/util/List;", "getRef", "()Lcom/moneyfarm/domain/entities/payment/InvoiceEntity;", "Discrepancy", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Invoice implements BillingItem {
            public static final int $stable = 0;
            private final List<Discrepancy> discrepancies;
            private final InvoiceEntity ref;
            private final String text;
            private final String title;

            public Invoice(String str, String text, List<Discrepancy> discrepancies, InvoiceEntity ref) {
                Intrinsics.checkNotNullParameter(text, "text");
                Intrinsics.checkNotNullParameter(discrepancies, "discrepancies");
                Intrinsics.checkNotNullParameter(ref, "ref");
                this.title = str;
                this.text = text;
                this.discrepancies = discrepancies;
                this.ref = ref;
            }

            public final List<Discrepancy> getDiscrepancies() {
                return this.discrepancies;
            }

            public final InvoiceEntity getRef() {
                return this.ref;
            }

            public final String getText() {
                return this.text;
            }

            public final String getTitle() {
                return this.title;
            }

            /* compiled from: BillingViewModel.kt */
            @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/moneyfarm/sections/account/billing/BillingViewModel$BillingItem$Invoice$Discrepancy;", "", "title", "", "text", "footer", "ref", "Lcom/moneyfarm/domain/entities/payment/InvoiceEntity$Discrepancy;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/domain/entities/payment/InvoiceEntity$Discrepancy;)V", "getTitle", "()Ljava/lang/String;", "getText", "getFooter", "getRef", "()Lcom/moneyfarm/domain/entities/payment/InvoiceEntity$Discrepancy;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes10.dex */
            public static final class Discrepancy {
                public static final int $stable = 8;
                private final String footer;
                private final InvoiceEntity.Discrepancy ref;
                private final String text;
                private final String title;

                public Discrepancy(String title, String text, String str, InvoiceEntity.Discrepancy ref) {
                    Intrinsics.checkNotNullParameter(title, "title");
                    Intrinsics.checkNotNullParameter(text, "text");
                    Intrinsics.checkNotNullParameter(ref, "ref");
                    this.title = title;
                    this.text = text;
                    this.footer = str;
                    this.ref = ref;
                }

                public final String getFooter() {
                    return this.footer;
                }

                public final InvoiceEntity.Discrepancy getRef() {
                    return this.ref;
                }

                public final String getText() {
                    return this.text;
                }

                public final String getTitle() {
                    return this.title;
                }
            }
        }
    }

    /* compiled from: BillingViewModel.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bw\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/account/billing/BillingViewModel$BillingViewState;", "", "Loading", "BillingState", "Error", "Lcom/moneyfarm/sections/account/billing/BillingViewModel$BillingViewState$BillingState;", "Lcom/moneyfarm/sections/account/billing/BillingViewModel$BillingViewState$Error;", "Lcom/moneyfarm/sections/account/billing/BillingViewModel$BillingViewState$Loading;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public interface BillingViewState {

        /* compiled from: BillingViewModel.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/account/billing/BillingViewModel$BillingViewState$Loading;", "Lcom/moneyfarm/sections/account/billing/BillingViewModel$BillingViewState;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class Loading implements BillingViewState {
            public static final int $stable = 0;
            public static final Loading INSTANCE = new Loading();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Loading)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return 516666933;
            }

            public String toString() {
                return "Loading";
            }

            private Loading() {
            }
        }

        /* compiled from: BillingViewModel.kt */
        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B+\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/moneyfarm/sections/account/billing/BillingViewModel$BillingViewState$BillingState;", "Lcom/moneyfarm/sections/account/billing/BillingViewModel$BillingViewState;", "billingItems", "", "Lcom/moneyfarm/sections/account/billing/BillingViewModel$BillingItem;", "years", "", "showInviteAFriend", "", "<init>", "(Ljava/util/List;Ljava/util/List;Z)V", "getBillingItems", "()Ljava/util/List;", "getYears", "getShowInviteAFriend", "()Z", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class BillingState implements BillingViewState {
            public static final int $stable = 0;
            private final List<BillingItem> billingItems;
            private final boolean showInviteAFriend;
            private final List<Integer> years;

            /* JADX WARN: Multi-variable type inference failed */
            public BillingState(List<? extends BillingItem> billingItems, List<Integer> years, boolean z) {
                Intrinsics.checkNotNullParameter(billingItems, "billingItems");
                Intrinsics.checkNotNullParameter(years, "years");
                this.billingItems = billingItems;
                this.years = years;
                this.showInviteAFriend = z;
            }

            public final List<BillingItem> getBillingItems() {
                return this.billingItems;
            }

            public final boolean getShowInviteAFriend() {
                return this.showInviteAFriend;
            }

            public final List<Integer> getYears() {
                return this.years;
            }
        }

        /* compiled from: BillingViewModel.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/sections/account/billing/BillingViewModel$BillingViewState$Error;", "Lcom/moneyfarm/sections/account/billing/BillingViewModel$BillingViewState;", "error", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "<init>", "(Lcom/moneyfarm/domain/entities/error/MfErrorEntity;)V", "getError", "()Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class Error implements BillingViewState {
            public static final int $stable = 0;
            private final MfErrorEntity error;

            public static /* synthetic */ Error copy$default(Error error, MfErrorEntity mfErrorEntity, int i, Object obj) {
                if ((i & 1) != 0) {
                    mfErrorEntity = error.error;
                }
                return error.copy(mfErrorEntity);
            }

            /* renamed from: component1, reason: from getter */
            public final MfErrorEntity getError() {
                return this.error;
            }

            public final Error copy(MfErrorEntity error) {
                Intrinsics.checkNotNullParameter(error, "error");
                return new Error(error);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Error) && Intrinsics.areEqual(this.error, ((Error) other).error);
            }

            public int hashCode() {
                return this.error.hashCode();
            }

            public String toString() {
                return "Error(error=" + this.error + ")";
            }

            public Error(MfErrorEntity error) {
                Intrinsics.checkNotNullParameter(error, "error");
                this.error = error;
            }

            public final MfErrorEntity getError() {
                return this.error;
            }
        }
    }
}
