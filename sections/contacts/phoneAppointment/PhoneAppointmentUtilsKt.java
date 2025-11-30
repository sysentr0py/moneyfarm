package com.moneyfarm.sections.contacts.phoneAppointment;

import android.content.Context;
import android.net.Uri;
import androidx.autofill.HintConstants;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.ViewCompositionStrategy;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.profileinstaller.ProfileVerifier;
import com.moneyfarm.R;
import com.moneyfarm.data.mappers.appointment.AppointmentCategoryTypeMapper;
import com.moneyfarm.dialogs.BottomSheetDialog;
import com.moneyfarm.domain.entities.appointment.AppointmentEntity;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.i18n.I18n;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.sections.contacts.ContactUsBookCallActivity;
import com.moneyfarm.sections.contacts.ContactUsUtilsKt;
import com.moneyfarm.sections.contacts.composables.AppointmentDeleteConfirmationKt;
import com.moneyfarm.sections.contacts.models.AppointmentRecapCardUiState;
import com.moneyfarm.sections.contacts.models.CallType;
import com.moneyfarm.utils.MfTimeUtil;
import io.sentry.protocol.Request;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.text.lookup.StringLookupFactory;

/* compiled from: PhoneAppointmentUtils.kt */
@Metadata(d1 = {"\u0000J\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0014\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001H\u0007\u001a\u0014\u0010\u0013\u001a\u0004\u0018\u00010\u00012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0011H\u0007\u001a\u0010\u0010\u0015\u001a\u00020\u00012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001\u001a\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017\u001a\u0006\u0010\u001a\u001a\u00020\u001b\u001a$\u0010\u001c\u001a\u00020\u001b*\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u00012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001\u001a\u001c\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020!0%\u001a\u0016\u0010&\u001a\u00020!2\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\u0018\u001a.\u0010*\u001a\u00020!2\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\u00182\u0006\u0010\"\u001a\u00020#2\u000e\u0010+\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010%\"\u0011\u0010\u0000\u001a\u00020\u00018F¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003\"\u0011\u0010\u0004\u001a\u00020\u00018F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0003\"\u0011\u0010\u0006\u001a\u00020\u00018F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0003\"\u0011\u0010\b\u001a\u00020\u00018F¢\u0006\u0006\u001a\u0004\b\t\u0010\u0003\"\u0011\u0010\n\u001a\u00020\u00018F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0003\"\u0011\u0010\f\u001a\u00020\u00018F¢\u0006\u0006\u001a\u0004\b\r\u0010\u0003\"\u0011\u0010\u000e\u001a\u00020\u00018F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0003¨\u0006,"}, d2 = {"appointmentRecapTitle", "", "getAppointmentRecapTitle", "()Ljava/lang/String;", "appointmentRecapCtaEdit", "getAppointmentRecapCtaEdit", "appointmentRecapCtaDelete", "getAppointmentRecapCtaDelete", "appointmentRecapAlertDeleteTitle", "getAppointmentRecapAlertDeleteTitle", "appointmentRecapAlertDeleteCtaConfirm", "getAppointmentRecapAlertDeleteCtaConfirm", "appointmentRecapAlertDeleteCtaCancel", "getAppointmentRecapAlertDeleteCtaCancel", "appointmentTypeVideo", "getAppointmentTypeVideo", "getSlotDate", "Ljava/util/Date;", "slot", "getTime", StringLookupFactory.KEY_DATE, "getWhenText", "getNextAppointments", "", "Lcom/moneyfarm/domain/entities/appointment/AppointmentEntity;", "appointments", "getAppointmentRecapCardUiState", "Lcom/moneyfarm/sections/contacts/models/AppointmentRecapCardUiState;", "edit", "callType", "Lcom/moneyfarm/sections/contacts/models/CallType;", HintConstants.AUTOFILL_HINT_PHONE_NUMBER, "showDeleteAppointmentSheet", "", Request.JsonKeys.FRAGMENT, "Landroidx/fragment/app/Fragment;", "onDeleteConfirm", "Lkotlin/Function0;", "onEditAppointmentRequest", "context", "Landroid/content/Context;", "appointment", "onDeleteAppointmentRequest", "deleteAppointment", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class PhoneAppointmentUtilsKt {

    /* compiled from: PhoneAppointmentUtils.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CallType.values().length];
            try {
                iArr[CallType.Phone.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CallType.Video.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final String getAppointmentRecapTitle() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14865getPhoneAppointmentRecapTitleJxLJQgU(), new MfSParam[0]);
    }

    public static final String getAppointmentRecapCtaEdit() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14864getPhoneAppointmentRecapCtaEditJxLJQgU(), new MfSParam[0]);
    }

    public static final String getAppointmentRecapCtaDelete() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14863getPhoneAppointmentRecapCtaDeleteJxLJQgU(), new MfSParam[0]);
    }

    public static final String getAppointmentRecapAlertDeleteTitle() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14852getPhoneAppointmentCancelTitleJxLJQgU(), new MfSParam[0]);
    }

    public static final String getAppointmentRecapAlertDeleteCtaConfirm() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14851getPhoneAppointmentCancelCtaConfirmJxLJQgU(), new MfSParam[0]);
    }

    public static final String getAppointmentRecapAlertDeleteCtaCancel() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14850getPhoneAppointmentCancelCtaAbortJxLJQgU(), new MfSParam[0]);
    }

    public static final String getAppointmentTypeVideo() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14867getPhoneAppointmentSummaryCallTypeVideoJxLJQgU(), new MfSParam[0]);
    }

    public static final Date getSlotDate(String str) {
        return MfTimeUtil.INSTANCE.getDateWithServerTimeStamp(str);
    }

    public static final String getTime(Date date) {
        if (date == null) {
            return null;
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("HH:mm", I18n.INSTANCE.getPlatformData().getLocale());
        simpleDateFormat.setTimeZone(I18n.INSTANCE.getPlatformData().getTimeZone());
        return simpleDateFormat.format(date);
    }

    public static final String getWhenText(String str) {
        Date slotDate = getSlotDate(str);
        return MfStringUtils.INSTANCE.formatDateLong(slotDate) + " - " + getTime(slotDate);
    }

    public static final List<AppointmentEntity> getNextAppointments(List<AppointmentEntity> appointments) {
        Intrinsics.checkNotNullParameter(appointments, "appointments");
        Date time = Calendar.getInstance().getTime();
        ArrayList arrayList = new ArrayList();
        for (Object obj : appointments) {
            Date dateWithServerTimeStamp = MfTimeUtil.INSTANCE.getDateWithServerTimeStamp(((AppointmentEntity) obj).getSlot());
            if (dateWithServerTimeStamp != null && dateWithServerTimeStamp.after(time)) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: com.moneyfarm.sections.contacts.phoneAppointment.PhoneAppointmentUtilsKt$getNextAppointments$lambda$5$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(((AppointmentEntity) t).getSlot(), ((AppointmentEntity) t2).getSlot());
            }
        });
    }

    public static final AppointmentRecapCardUiState getAppointmentRecapCardUiState() {
        return new AppointmentRecapCardUiState(getAppointmentRecapTitle(), HugeIcons.INSTANCE.getIcon("calendar-03"), new AppointmentRecapCardUiState.Entry(HugeIcons.INSTANCE.getIcon("call-02"), ""), new AppointmentRecapCardUiState.Entry(HugeIcons.INSTANCE.getIcon("clock-01"), ""), new AppointmentRecapCardUiState.Entry(HugeIcons.INSTANCE.getIcon("pencil-edit-02"), getAppointmentRecapCtaEdit()), new AppointmentRecapCardUiState.Entry(HugeIcons.INSTANCE.getIcon("delete-02"), getAppointmentRecapCtaDelete()));
    }

    public static final AppointmentRecapCardUiState edit(AppointmentRecapCardUiState appointmentRecapCardUiState, CallType callType, String phoneNumber, String str) {
        HugeIcons icon;
        String str2;
        Intrinsics.checkNotNullParameter(appointmentRecapCardUiState, "<this>");
        Intrinsics.checkNotNullParameter(callType, "callType");
        Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
        AppointmentRecapCardUiState.Entry how = appointmentRecapCardUiState.getHow();
        int i = WhenMappings.$EnumSwitchMapping$0[callType.ordinal()];
        if (i == 1) {
            icon = HugeIcons.INSTANCE.getIcon("call-02");
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            icon = HugeIcons.INSTANCE.getIcon("video-01");
        }
        HugeIcons hugeIcons = icon;
        int i2 = WhenMappings.$EnumSwitchMapping$0[callType.ordinal()];
        if (i2 == 1) {
            str2 = phoneNumber;
        } else {
            if (i2 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            str2 = getAppointmentTypeVideo();
        }
        return AppointmentRecapCardUiState.copy$default(appointmentRecapCardUiState, null, null, how.copy(hugeIcons, str2), AppointmentRecapCardUiState.Entry.copy$default(appointmentRecapCardUiState.getWhen(), null, getWhenText(str), 1, null), null, null, 51, null);
    }

    public static final void showDeleteAppointmentSheet(Fragment fragment, final Function0<Unit> onDeleteConfirm) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(onDeleteConfirm, "onDeleteConfirm");
        final BottomSheetDialog showEmpty = new BottomSheetDialog().showEmpty(fragment);
        Context requireContext = fragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
        ComposeView composeView = new ComposeView(requireContext, null, 0, 6, null);
        composeView.setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed.INSTANCE);
        composeView.setContent(ComposableLambdaKt.composableLambdaInstance(1660491503, true, new Function2() { // from class: com.moneyfarm.sections.contacts.phoneAppointment.PhoneAppointmentUtilsKt$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit showDeleteAppointmentSheet$lambda$12$lambda$11;
                showDeleteAppointmentSheet$lambda$12$lambda$11 = PhoneAppointmentUtilsKt.showDeleteAppointmentSheet$lambda$12$lambda$11(BottomSheetDialog.this, onDeleteConfirm, (Composer) obj, ((Integer) obj2).intValue());
                return showDeleteAppointmentSheet$lambda$12$lambda$11;
            }
        }));
        showEmpty.setCustomView(composeView, Integer.valueOf(R.dimen.CommonMargin0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showDeleteAppointmentSheet$lambda$12$lambda$11(final BottomSheetDialog bottomSheetDialog, final Function0 function0, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C112@4299L540,112@4284L555:PhoneAppointmentUtils.kt#f5e4up");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1660491503, i, -1, "com.moneyfarm.sections.contacts.phoneAppointment.showDeleteAppointmentSheet.<anonymous>.<anonymous> (PhoneAppointmentUtils.kt:112)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(962268779, true, new Function2() { // from class: com.moneyfarm.sections.contacts.phoneAppointment.PhoneAppointmentUtilsKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit showDeleteAppointmentSheet$lambda$12$lambda$11$lambda$10;
                    showDeleteAppointmentSheet$lambda$12$lambda$11$lambda$10 = PhoneAppointmentUtilsKt.showDeleteAppointmentSheet$lambda$12$lambda$11$lambda$10(BottomSheetDialog.this, function0, (Composer) obj, ((Integer) obj2).intValue());
                    return showDeleteAppointmentSheet$lambda$12$lambda$11$lambda$10;
                }
            }, composer, 54), composer, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showDeleteAppointmentSheet$lambda$12$lambda$11$lambda$10(final BottomSheetDialog bottomSheetDialog, final Function0 function0, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C118@4648L106,122@4787L20,113@4317L508:PhoneAppointmentUtils.kt#f5e4up");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(962268779, i, -1, "com.moneyfarm.sections.contacts.phoneAppointment.showDeleteAppointmentSheet.<anonymous>.<anonymous>.<anonymous> (PhoneAppointmentUtils.kt:113)");
            }
            String appointmentRecapAlertDeleteTitle = getAppointmentRecapAlertDeleteTitle();
            String appointmentRecapAlertDeleteCtaConfirm = getAppointmentRecapAlertDeleteCtaConfirm();
            String appointmentRecapAlertDeleteCtaCancel = getAppointmentRecapAlertDeleteCtaCancel();
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composer, 1322339253, "CC(remember):PhoneAppointmentUtils.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(bottomSheetDialog) | composer.changed(function0);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.contacts.phoneAppointment.PhoneAppointmentUtilsKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit showDeleteAppointmentSheet$lambda$12$lambda$11$lambda$10$lambda$7$lambda$6;
                        showDeleteAppointmentSheet$lambda$12$lambda$11$lambda$10$lambda$7$lambda$6 = PhoneAppointmentUtilsKt.showDeleteAppointmentSheet$lambda$12$lambda$11$lambda$10$lambda$7$lambda$6(BottomSheetDialog.this, function0);
                        return showDeleteAppointmentSheet$lambda$12$lambda$11$lambda$10$lambda$7$lambda$6;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            Function0 function02 = (Function0) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 1322343615, "CC(remember):PhoneAppointmentUtils.kt#9igjgp");
            boolean changedInstance2 = composer.changedInstance(bottomSheetDialog);
            Object rememberedValue2 = composer.rememberedValue();
            if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.contacts.phoneAppointment.PhoneAppointmentUtilsKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit showDeleteAppointmentSheet$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8;
                        showDeleteAppointmentSheet$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8 = PhoneAppointmentUtilsKt.showDeleteAppointmentSheet$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8(BottomSheetDialog.this);
                        return showDeleteAppointmentSheet$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            AppointmentDeleteConfirmationKt.AppointmentDeleteConfirmation(appointmentRecapAlertDeleteTitle, appointmentRecapAlertDeleteCtaConfirm, appointmentRecapAlertDeleteCtaCancel, function02, (Function0) rememberedValue2, fillMaxWidth$default, composer, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showDeleteAppointmentSheet$lambda$12$lambda$11$lambda$10$lambda$7$lambda$6(BottomSheetDialog bottomSheetDialog, Function0 function0) {
        bottomSheetDialog.dismiss();
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showDeleteAppointmentSheet$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8(BottomSheetDialog bottomSheetDialog) {
        bottomSheetDialog.dismiss();
        return Unit.INSTANCE;
    }

    public static final void onEditAppointmentRequest(Context context, AppointmentEntity appointment) {
        String reschedulingUrl;
        Uri parse;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appointment, "appointment");
        AppointmentEntity.Actions actions = appointment.getActions();
        if (actions != null && (reschedulingUrl = actions.getReschedulingUrl()) != null && (parse = Uri.parse(reschedulingUrl)) != null) {
            ContactUsUtilsKt.openContactsChromeTab(context, parse);
        } else {
            ContactUsBookCallActivity.INSTANCE.launch(context, new AppointmentCategoryTypeMapper().mapTo(appointment.getCategory()), appointment.getReason(), true);
        }
    }

    public static final void onDeleteAppointmentRequest(Context context, AppointmentEntity appointment, Fragment fragment, Function0<Unit> function0) {
        String cancellationUrl;
        Uri parse;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appointment, "appointment");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        AppointmentEntity.Actions actions = appointment.getActions();
        if (actions != null && (cancellationUrl = actions.getCancellationUrl()) != null && (parse = Uri.parse(cancellationUrl)) != null) {
            ContactUsUtilsKt.openContactsChromeTab(context, parse);
        } else {
            if (function0 == null) {
                return;
            }
            showDeleteAppointmentSheet(fragment, function0);
        }
    }
}
