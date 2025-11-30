package com.moneyfarm.sections.pension.add;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.facilities.tracking.TrackableEvent;
import com.moneyfarm.domain.entities.BookACallContext;
import com.moneyfarm.sections.pension.add.AddPensionState;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AddPensionState.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u0012\u0010\u0004\u001a\u00020\u0005*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\f\u0010\u0006\u001a\u0004\u0018\u00010\u0007*\u00020\u0001¨\u0006\b"}, d2 = {"updatePension", "Lcom/moneyfarm/sections/pension/add/AddPensionState;", BookACallContext.KEY_PENSION, "Lcom/moneyfarm/sections/pension/add/Pension;", "removeValue", "", "getTrackingData", "Lcom/moneyfarm/core/facilities/tracking/TrackableEvent$PensionFctJourneyStarted;", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class AddPensionStateKt {
    public static final AddPensionState updatePension(AddPensionState addPensionState, Pension pension) {
        Intrinsics.checkNotNullParameter(addPensionState, "<this>");
        Intrinsics.checkNotNullParameter(pension, "pension");
        return addPensionState instanceof AddPensionState.PensionProviderSelect ? AddPensionState.PensionProviderSelect.copy$default((AddPensionState.PensionProviderSelect) addPensionState, pension, false, 2, null) : addPensionState instanceof AddPensionState.PensionProviderManual ? AddPensionState.PensionProviderManual.copy$default((AddPensionState.PensionProviderManual) addPensionState, pension, false, 2, null) : addPensionState instanceof AddPensionState.PensionProviderPolicyNumber ? AddPensionState.PensionProviderPolicyNumber.copy$default((AddPensionState.PensionProviderPolicyNumber) addPensionState, pension, false, 2, null) : addPensionState instanceof AddPensionState.PensionEstimatedValue ? AddPensionState.PensionEstimatedValue.copy$default((AddPensionState.PensionEstimatedValue) addPensionState, pension, false, 2, null) : addPensionState instanceof AddPensionState.PensionOldProvider ? AddPensionState.PensionOldProvider.copy$default((AddPensionState.PensionOldProvider) addPensionState, pension, false, 2, null) : addPensionState instanceof AddPensionState.EmployerName ? AddPensionState.EmployerName.copy$default((AddPensionState.EmployerName) addPensionState, pension, false, false, 6, null) : addPensionState instanceof AddPensionState.EmployerLocation ? AddPensionState.EmployerLocation.copy$default((AddPensionState.EmployerLocation) addPensionState, pension, false, 2, null) : addPensionState instanceof AddPensionState.EmployerIndustry ? AddPensionState.EmployerIndustry.copy$default((AddPensionState.EmployerIndustry) addPensionState, pension, false, 2, null) : addPensionState instanceof AddPensionState.EmploymentTime ? AddPensionState.EmploymentTime.copy$default((AddPensionState.EmploymentTime) addPensionState, pension, false, 2, null) : addPensionState instanceof AddPensionState.EmployerCurrentContribution ? AddPensionState.EmployerCurrentContribution.copy$default((AddPensionState.EmployerCurrentContribution) addPensionState, pension, false, 2, null) : addPensionState;
    }

    public static final void removeValue(AddPensionState addPensionState, Pension pension) {
        Intrinsics.checkNotNullParameter(addPensionState, "<this>");
        Intrinsics.checkNotNullParameter(pension, "pension");
        if (addPensionState instanceof AddPensionState.Loading) {
            return;
        }
        if (addPensionState instanceof AddPensionState.PensionProviderSelect) {
            pension.setProvider(null);
            return;
        }
        if (addPensionState instanceof AddPensionState.PensionProviderManual) {
            pension.setProvider(null);
            return;
        }
        if (addPensionState instanceof AddPensionState.PensionProviderPolicyNumber) {
            pension.setPolicyNumber(null);
            return;
        }
        if (addPensionState instanceof AddPensionState.PensionEstimatedValue) {
            pension.setEstimatedValue(null);
            return;
        }
        if (addPensionState instanceof AddPensionState.PensionOldProvider) {
            pension.setOldProvider(null);
            return;
        }
        if (addPensionState instanceof AddPensionState.EmployerName) {
            pension.setEmployerName(null);
            return;
        }
        if (addPensionState instanceof AddPensionState.EmployerLocation) {
            pension.setEmployerLocation(null);
            return;
        }
        if (addPensionState instanceof AddPensionState.EmployerIndustry) {
            pension.setEmployerIndustry(null);
            return;
        }
        if (addPensionState instanceof AddPensionState.EmploymentTime) {
            pension.setEmployedFrom(null);
            pension.setEmployedTo(null);
        } else if (addPensionState instanceof AddPensionState.EmployerCurrentContribution) {
            pension.setEmployerCurrentlyContributing(null);
        }
    }

    public static final TrackableEvent.PensionFctJourneyStarted getTrackingData(AddPensionState addPensionState) {
        Intrinsics.checkNotNullParameter(addPensionState, "<this>");
        if (addPensionState instanceof AddPensionState.EmployerCurrentContribution) {
            return new TrackableEvent.PensionFctJourneyStarted("contributing", "contributing");
        }
        if (addPensionState instanceof AddPensionState.EmployerIndustry) {
            return new TrackableEvent.PensionFctJourneyStarted("employment-industry", "employment industry");
        }
        if (addPensionState instanceof AddPensionState.EmployerLocation) {
            return new TrackableEvent.PensionFctJourneyStarted("employment-location", "employment location");
        }
        if (addPensionState instanceof AddPensionState.EmployerName) {
            return new TrackableEvent.PensionFctJourneyStarted("employer-name", "employer name");
        }
        if (addPensionState instanceof AddPensionState.EmploymentTime) {
            return new TrackableEvent.PensionFctJourneyStarted("employment-dates", "employment dates");
        }
        if (addPensionState instanceof AddPensionState.MoreInfoNeeded) {
            return new TrackableEvent.PensionFctJourneyStarted("employer-unknown", "employer unknown");
        }
        if (addPensionState instanceof AddPensionState.PensionEstimatedValue) {
            return new TrackableEvent.PensionFctJourneyStarted(LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT);
        }
        if (addPensionState instanceof AddPensionState.PensionOldProvider) {
            return new TrackableEvent.PensionFctJourneyStarted("old-employer", "old employer");
        }
        if (addPensionState instanceof AddPensionState.PensionProviderManual) {
            return new TrackableEvent.PensionFctJourneyStarted("manual-pension-provider", "manual pension provider");
        }
        if (addPensionState instanceof AddPensionState.PensionProviderPolicyNumber) {
            return new TrackableEvent.PensionFctJourneyStarted("policy", "policy");
        }
        if (addPensionState instanceof AddPensionState.PensionProviderSelect) {
            return new TrackableEvent.PensionFctJourneyStarted("pension-provider", "pension provider");
        }
        if (addPensionState instanceof AddPensionState.Review) {
            return new TrackableEvent.PensionFctJourneyStarted("review", "review");
        }
        if ((addPensionState instanceof AddPensionState.TransferInProgressNoSIPP) || (addPensionState instanceof AddPensionState.TransferInProgressSIPP)) {
            return new TrackableEvent.PensionFctJourneyStarted("confirmation", "confirmation");
        }
        return null;
    }
}
