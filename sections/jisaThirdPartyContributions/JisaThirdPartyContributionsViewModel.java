package com.moneyfarm.sections.jisaThirdPartyContributions;

import android.content.Context;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.adjust.sdk.Constants;
import com.moneyfarm.MfViewModel;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.core.facilities.tracking.TrackableEvent;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.core.utils.CommonUtils;
import com.moneyfarm.data.publicApi.PayeeDetails;
import com.moneyfarm.data.publicApi.PaymentReferenceResponse;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* compiled from: JisaThirdPartyContributionsViewModel.kt */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u00014B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020\tJ\u0016\u00100\u001a\u00020.2\u0006\u00101\u001a\u0002022\u0006\u00103\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\b\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u000e\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u000bR\u0011\u0010\u0010\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000bR\u0011\u0010\u0012\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u000bR\u0011\u0010\u0014\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u000bR\u0011\u0010\u0016\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u000bR\u0011\u0010\u0018\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u000bR\u0011\u0010\u001a\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u000bR\u0011\u0010\u001c\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u000bR\u0011\u0010\u001e\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u000bR\u0011\u0010 \u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b!\u0010\u000bR\u001a\u0010\"\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0$0#X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010&\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0$0'8F¢\u0006\u0006\u001a\u0004\b(\u0010)R\u0014\u0010*\u001a\b\u0012\u0004\u0012\u00020%0#X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010+\u001a\b\u0012\u0004\u0012\u00020%0'8F¢\u0006\u0006\u001a\u0004\b,\u0010)¨\u00065"}, d2 = {"Lcom/moneyfarm/sections/jisaThirdPartyContributions/JisaThirdPartyContributionsViewModel;", "Lcom/moneyfarm/MfViewModel;", "datamanager", "Lcom/moneyfarm/core/Datamanager;", Constants.ADJUST_PREINSTALL_CONTENT_URI_PATH, "Lcom/moneyfarm/core/facilities/tracking/Trackers;", "<init>", "(Lcom/moneyfarm/core/Datamanager;Lcom/moneyfarm/core/facilities/tracking/Trackers;)V", "screenTitle", "", "getScreenTitle", "()Ljava/lang/String;", "headerTitle", "getHeaderTitle", "headerMarkdown", "getHeaderMarkdown", "contentDetailsText", "getContentDetailsText", "contentDetailsTitle", "getContentDetailsTitle", "contentDetailsReferenceLabel", "getContentDetailsReferenceLabel", "contentDetailsPayeeNameLabel", "getContentDetailsPayeeNameLabel", "contentDetailsSortCodeLabel", "getContentDetailsSortCodeLabel", "contentDetailsAccountNumberLabel", "getContentDetailsAccountNumberLabel", "sharePaymentDetailsCta", "getSharePaymentDetailsCta", "intentChooserTitle", "getIntentChooserTitle", "sharePaymentDetailsSubject", "getSharePaymentDetailsSubject", "mPaymentDetails", "Landroidx/lifecycle/MutableLiveData;", "Lcom/moneyfarm/domain/entities/LiveDataResult;", "Lcom/moneyfarm/sections/jisaThirdPartyContributions/JisaThirdPartyContributionsViewModel$PortfolioDetails;", "paymentDetailsLiveData", "Landroidx/lifecycle/LiveData;", "getPaymentDetailsLiveData", "()Landroidx/lifecycle/LiveData;", "mPaymentsCoordinatesLiveData", "paymentsCoordinatesLiveData", "getPaymentsCoordinatesLiveData", "getPaymentsCoordinates", "", "portfolioId", "shareBankTransferDetails", "context", "Landroid/content/Context;", "sharePaymentDetailsBody", "PortfolioDetails", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class JisaThirdPartyContributionsViewModel extends MfViewModel {
    public static final int $stable = 8;
    private final Datamanager datamanager;
    private final MutableLiveData<LiveDataResult<PortfolioDetails>> mPaymentDetails;
    private final MutableLiveData<PortfolioDetails> mPaymentsCoordinatesLiveData;
    private final Trackers trackers;

    public JisaThirdPartyContributionsViewModel(Datamanager datamanager, Trackers trackers) {
        Intrinsics.checkNotNullParameter(datamanager, "datamanager");
        Intrinsics.checkNotNullParameter(trackers, "trackers");
        this.datamanager = datamanager;
        this.trackers = trackers;
        this.mPaymentDetails = new MutableLiveData<>();
        this.mPaymentsCoordinatesLiveData = new MutableLiveData<>();
    }

    /* compiled from: JisaThirdPartyContributionsViewModel.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/sections/jisaThirdPartyContributions/JisaThirdPartyContributionsViewModel$PortfolioDetails;", "", "paymentCoordinates", "Lcom/moneyfarm/data/publicApi/PayeeDetails;", "paymentReference", "Lcom/moneyfarm/data/publicApi/PaymentReferenceResponse;", "<init>", "(Lcom/moneyfarm/data/publicApi/PayeeDetails;Lcom/moneyfarm/data/publicApi/PaymentReferenceResponse;)V", "getPaymentCoordinates", "()Lcom/moneyfarm/data/publicApi/PayeeDetails;", "getPaymentReference", "()Lcom/moneyfarm/data/publicApi/PaymentReferenceResponse;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class PortfolioDetails {
        public static final int $stable = 8;
        private final PayeeDetails paymentCoordinates;
        private final PaymentReferenceResponse paymentReference;

        public static /* synthetic */ PortfolioDetails copy$default(PortfolioDetails portfolioDetails, PayeeDetails payeeDetails, PaymentReferenceResponse paymentReferenceResponse, int i, Object obj) {
            if ((i & 1) != 0) {
                payeeDetails = portfolioDetails.paymentCoordinates;
            }
            if ((i & 2) != 0) {
                paymentReferenceResponse = portfolioDetails.paymentReference;
            }
            return portfolioDetails.copy(payeeDetails, paymentReferenceResponse);
        }

        /* renamed from: component1, reason: from getter */
        public final PayeeDetails getPaymentCoordinates() {
            return this.paymentCoordinates;
        }

        /* renamed from: component2, reason: from getter */
        public final PaymentReferenceResponse getPaymentReference() {
            return this.paymentReference;
        }

        public final PortfolioDetails copy(PayeeDetails paymentCoordinates, PaymentReferenceResponse paymentReference) {
            Intrinsics.checkNotNullParameter(paymentCoordinates, "paymentCoordinates");
            Intrinsics.checkNotNullParameter(paymentReference, "paymentReference");
            return new PortfolioDetails(paymentCoordinates, paymentReference);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PortfolioDetails)) {
                return false;
            }
            PortfolioDetails portfolioDetails = (PortfolioDetails) other;
            return Intrinsics.areEqual(this.paymentCoordinates, portfolioDetails.paymentCoordinates) && Intrinsics.areEqual(this.paymentReference, portfolioDetails.paymentReference);
        }

        public int hashCode() {
            return (this.paymentCoordinates.hashCode() * 31) + this.paymentReference.hashCode();
        }

        public String toString() {
            return "PortfolioDetails(paymentCoordinates=" + this.paymentCoordinates + ", paymentReference=" + this.paymentReference + ")";
        }

        public PortfolioDetails(PayeeDetails paymentCoordinates, PaymentReferenceResponse paymentReference) {
            Intrinsics.checkNotNullParameter(paymentCoordinates, "paymentCoordinates");
            Intrinsics.checkNotNullParameter(paymentReference, "paymentReference");
            this.paymentCoordinates = paymentCoordinates;
            this.paymentReference = paymentReference;
        }

        public final PayeeDetails getPaymentCoordinates() {
            return this.paymentCoordinates;
        }

        public final PaymentReferenceResponse getPaymentReference() {
            return this.paymentReference;
        }
    }

    public final String getScreenTitle() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14143getJisaThirdPartyContributionsTitleJxLJQgU(), new MfSParam[0]);
    }

    public final String getHeaderTitle() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14140getJisaThirdPartyContributionsHeaderTitleJxLJQgU(), new MfSParam[0]);
    }

    public final String getHeaderMarkdown() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14139getJisaThirdPartyContributionsHeaderMarkdownJxLJQgU(), new MfSParam[0]);
    }

    public final String getContentDetailsText() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14137getJisaThirdPartyContributionsContentDetailsTextJxLJQgU(), new MfSParam[0]);
    }

    public final String getContentDetailsTitle() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14138getJisaThirdPartyContributionsContentDetailsTitleJxLJQgU(), new MfSParam[0]);
    }

    public final String getContentDetailsReferenceLabel() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14134xd05b0439(), new MfSParam[0]);
    }

    public final String getContentDetailsPayeeNameLabel() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14133x956d1691(), new MfSParam[0]);
    }

    public final String getContentDetailsSortCodeLabel() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14136x43472e45(), new MfSParam[0]);
    }

    public final String getContentDetailsAccountNumberLabel() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14132xdcbf1c8e(), new MfSParam[0]);
    }

    public final String getSharePaymentDetailsCta() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14131getJisaThirdPartyContributionsContentCtaShareJxLJQgU(), new MfSParam[0]);
    }

    public final String getIntentChooserTitle() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14142getJisaThirdPartyContributionsShareSubjectJxLJQgU(), new MfSParam[0]);
    }

    public final String getSharePaymentDetailsSubject() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14142getJisaThirdPartyContributionsShareSubjectJxLJQgU(), new MfSParam[0]);
    }

    public final LiveData<LiveDataResult<PortfolioDetails>> getPaymentDetailsLiveData() {
        return this.mPaymentDetails;
    }

    public final LiveData<PortfolioDetails> getPaymentsCoordinatesLiveData() {
        return this.mPaymentsCoordinatesLiveData;
    }

    public final void getPaymentsCoordinates(String portfolioId) {
        Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new JisaThirdPartyContributionsViewModel$getPaymentsCoordinates$1(this, portfolioId, null), 3, null);
    }

    public final void shareBankTransferDetails(Context context, String sharePaymentDetailsBody) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharePaymentDetailsBody, "sharePaymentDetailsBody");
        this.trackers.trackEvent(new TrackableEvent.JisaThirdPartyContributions());
        CommonUtils.INSTANCE.startActivityShareThirdPartyContributionsPaymentDetails(context, getIntentChooserTitle(), getSharePaymentDetailsSubject(), sharePaymentDetailsBody);
    }
}
