package com.moneyfarm.sections.wizard.components;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.ViewCompositionStrategy;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.Observer;
import com.moneyfarm.R;
import com.moneyfarm.core.utils.MfAlertUtils;
import com.moneyfarm.databinding.UiComponentSimpleContainerBinding;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.appointment.AppointmentEntity;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.IconInterface;
import com.moneyfarm.ds.components.NotificationView;
import com.moneyfarm.ds.components.models.NotificationType;
import com.moneyfarm.ds.composables.CardSimpleKt;
import com.moneyfarm.ds.composables.models.CardBorder;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.sections.contacts.ContactUsContentKt;
import com.moneyfarm.sections.contacts.UiState;
import com.moneyfarm.sections.contacts.phoneAppointment.PhoneAppointmentUtilsKt;
import com.moneyfarm.sections.wizard.pages.MultiComponentPageDelegate;
import com.moneyfarm.sections.wizard.viewmodels.VMComponent;
import com.moneyfarm.sections.wizard.viewmodels.components.VMPhoneAppointment;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.CellFormItem;
import com.moneyfarm.ui.CellFormItemInputPhone;
import com.moneyfarm.ui.CellNotification;
import com.moneyfarm.ui.CellPhoneAppointment;
import com.moneyfarm.ui.CellSelectionDetailed;
import com.moneyfarm.ui.HeaderSimple;
import defpackage.isNotAttached;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KFunction;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.apache.commons.lang3.StringUtils;

/* compiled from: PhoneAppointmentComponent.kt */
@Metadata(d1 = {"\u0000\u0093\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u001b\b\u0007\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010.\u001a\u00020'H\u0016J\u0010\u0010/\u001a\u00020,2\u0006\u00100\u001a\u000201H\u0016J \u00102\u001a\u00020,2\u0006\u00100\u001a\u0002032\u0006\u00104\u001a\u00020'2\u0006\u00105\u001a\u00020'H\u0007J \u00106\u001a\u00020,2\u0006\u00100\u001a\u0002032\u0006\u00104\u001a\u00020'2\u0006\u00105\u001a\u00020'H\u0002J\u0010\u00107\u001a\u00020,2\u0006\u00100\u001a\u000203H\u0007J \u00108\u001a\u00020,2\u0006\u00109\u001a\u00020\u00112\u0006\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020'H\u0002J\u0018\u0010=\u001a\u00020,2\u0006\u00100\u001a\u0002032\u0006\u00104\u001a\u00020'H\u0002J\u0010\u0010>\u001a\u00020,2\u0006\u00100\u001a\u000203H\u0002J\u0018\u0010?\u001a\u00020,2\u0006\u00100\u001a\u0002032\u0006\u0010@\u001a\u00020'H\u0002J\u0010\u0010A\u001a\u00020,2\u0006\u00100\u001a\u000203H\u0002J\u0010\u0010B\u001a\u00020,2\u0006\u00100\u001a\u000203H\u0002J\u0010\u0010C\u001a\u00020,2\u0006\u00100\u001a\u000203H\u0002J\u0010\u0010D\u001a\u00020,2\u0006\u0010E\u001a\u00020FH\u0002J\u0010\u0010G\u001a\u00020,2\u0006\u0010E\u001a\u00020FH\u0002R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001cR\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020$X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010%\u001a\b\u0012\u0004\u0012\u00020'0&X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010(\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020*0)0&X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010+\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020,0)0&X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010-\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020,0)0&X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006H"}, d2 = {"Lcom/moneyfarm/sections/wizard/components/PhoneAppointmentComponent;", "Lcom/moneyfarm/sections/wizard/components/AbsComponent;", "viewGroup", "Landroid/view/ViewGroup;", "binding", "Lcom/moneyfarm/databinding/UiComponentSimpleContainerBinding;", "multiPageComponent", "Lcom/moneyfarm/sections/wizard/pages/MultiComponentPageDelegate;", "<init>", "(Landroid/view/ViewGroup;Lcom/moneyfarm/databinding/UiComponentSimpleContainerBinding;Lcom/moneyfarm/sections/wizard/pages/MultiComponentPageDelegate;)V", "getBinding", "()Lcom/moneyfarm/databinding/UiComponentSimpleContainerBinding;", "context", "Landroid/content/Context;", "mHeaderMode", "Lcom/moneyfarm/ui/HeaderSimple;", "mCellImmediateCallback", "Lcom/moneyfarm/ui/CellSelectionDetailed;", "mCellBookAppointment", "mFooterMode", "mHeaderCallType", "mCellCallTypePhone", "mCellCallTypeVideo", "mCallTypeNotification", "Lcom/moneyfarm/ds/components/NotificationView;", "mHeaderPhoneNumber", "mCellPhoneNumber", "com/moneyfarm/sections/wizard/components/PhoneAppointmentComponent$mCellPhoneNumber$1", "Lcom/moneyfarm/sections/wizard/components/PhoneAppointmentComponent$mCellPhoneNumber$1;", "mCellAppointment", "Lcom/moneyfarm/ui/CellPhoneAppointment;", "mImmediateInProgress", "Lcom/moneyfarm/ui/CellNotification;", "mFluidDivider", "Landroid/view/View;", "mCTA", "Lcom/moneyfarm/ui/ButtonSimple;", "mValidationObserver", "Landroidx/lifecycle/Observer;", "", "mAppointmentTypesObserver", "Lcom/moneyfarm/domain/entities/LiveDataResult;", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPhoneAppointment$AppointmentTypes;", "mBookAppointmentObserver", "", "mBookImmediateCallbackObserver", "singleComponentModeEnabled", "setupComponent", "component", "Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent;", "continueSetup", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPhoneAppointment;", "videoCallsAvailable", "immediateCallbacksAvailable", "setupMode", "showImmediateInProgress", "setSelected", "cell", "icon", "Lcom/moneyfarm/ds/IconInterface;", "selected", "onBookAppointment", "onImmediateCallback", "showTypeSelector", "show", "onPhoneCall", "onVideoCall", "setupDedicatedConsultant", "onEditRequest", "appointment", "Lcom/moneyfarm/domain/entities/appointment/AppointmentEntity;", "onDeleteRequest", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class PhoneAppointmentComponent extends AbsComponent {
    public static final int $stable = 8;
    private final UiComponentSimpleContainerBinding binding;
    private final Context context;
    private final Observer<LiveDataResult<VMPhoneAppointment.AppointmentTypes>> mAppointmentTypesObserver;
    private final Observer<LiveDataResult<Unit>> mBookAppointmentObserver;
    private final Observer<LiveDataResult<Unit>> mBookImmediateCallbackObserver;
    private final ButtonSimple mCTA;
    private final NotificationView mCallTypeNotification;
    private final CellPhoneAppointment mCellAppointment;
    private final CellSelectionDetailed mCellBookAppointment;
    private final CellSelectionDetailed mCellCallTypePhone;
    private final CellSelectionDetailed mCellCallTypeVideo;
    private final CellSelectionDetailed mCellImmediateCallback;
    private final PhoneAppointmentComponent$mCellPhoneNumber$1 mCellPhoneNumber;
    private final View mFluidDivider;
    private final HeaderSimple mFooterMode;
    private final HeaderSimple mHeaderCallType;
    private final HeaderSimple mHeaderMode;
    private final HeaderSimple mHeaderPhoneNumber;
    private final CellNotification mImmediateInProgress;
    private final Observer<Boolean> mValidationObserver;

    /* compiled from: PhoneAppointmentComponent.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[VMPhoneAppointment.Mode.values().length];
            try {
                iArr[VMPhoneAppointment.Mode.Book.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[VMPhoneAppointment.Mode.ImmediateInProgress.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[VMPhoneAppointment.AppointmentType.values().length];
            try {
                iArr2[VMPhoneAppointment.AppointmentType.Phone.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[VMPhoneAppointment.AppointmentType.Video.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    @Override // com.moneyfarm.sections.wizard.components.AbsComponent
    public boolean singleComponentModeEnabled() {
        return true;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ PhoneAppointmentComponent(ViewGroup viewGroup, UiComponentSimpleContainerBinding uiComponentSimpleContainerBinding, MultiComponentPageDelegate multiComponentPageDelegate, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(viewGroup, uiComponentSimpleContainerBinding, multiComponentPageDelegate);
        if ((i & 2) != 0) {
            uiComponentSimpleContainerBinding = UiComponentSimpleContainerBinding.inflate(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
            Intrinsics.checkNotNullExpressionValue(uiComponentSimpleContainerBinding, "inflate(...)");
        }
    }

    public final UiComponentSimpleContainerBinding getBinding() {
        return this.binding;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Type inference failed for: r5v1, types: [com.moneyfarm.sections.wizard.components.PhoneAppointmentComponent$mCellPhoneNumber$1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public PhoneAppointmentComponent(ViewGroup viewGroup, UiComponentSimpleContainerBinding binding, MultiComponentPageDelegate multiPageComponent) {
        super(r3, multiPageComponent);
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(multiPageComponent, "multiPageComponent");
        LinearLayout root = binding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        this.binding = binding;
        final Context context = binding.getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.context = context;
        HeaderSimple headerSimple = new HeaderSimple(context, null, 0, 6, null);
        this.mHeaderMode = headerSimple;
        CellSelectionDetailed cellSelectionDetailed = new CellSelectionDetailed(context);
        this.mCellImmediateCallback = cellSelectionDetailed;
        CellSelectionDetailed cellSelectionDetailed2 = new CellSelectionDetailed(context);
        this.mCellBookAppointment = cellSelectionDetailed2;
        HeaderSimple headerSimple2 = new HeaderSimple(context, null, 0, 6, null);
        this.mFooterMode = headerSimple2;
        HeaderSimple headerSimple3 = new HeaderSimple(context, null, 0, 6, null);
        this.mHeaderCallType = headerSimple3;
        CellSelectionDetailed cellSelectionDetailed3 = new CellSelectionDetailed(context);
        this.mCellCallTypePhone = cellSelectionDetailed3;
        CellSelectionDetailed cellSelectionDetailed4 = new CellSelectionDetailed(context);
        this.mCellCallTypeVideo = cellSelectionDetailed4;
        NotificationView notificationView = new NotificationView(context, null, 0, 6, null);
        this.mCallTypeNotification = notificationView;
        HeaderSimple headerSimple4 = new HeaderSimple(context, null, 0, 6, null);
        this.mHeaderPhoneNumber = headerSimple4;
        ?? r5 = new CellFormItemInputPhone(context) { // from class: com.moneyfarm.sections.wizard.components.PhoneAppointmentComponent$mCellPhoneNumber$1
            @Override // com.moneyfarm.ui.CellFormItemInputPhone
            /* renamed from: onGetFragment */
            public Fragment get$fragment() {
                return PhoneAppointmentComponent.this.getParent().getPageFragment();
            }
        };
        this.mCellPhoneNumber = r5;
        CellPhoneAppointment cellPhoneAppointment = new CellPhoneAppointment(context);
        this.mCellAppointment = cellPhoneAppointment;
        CellNotification cellNotification = new CellNotification(context);
        this.mImmediateInProgress = cellNotification;
        View view = new View(context);
        view.setLayoutParams(new LinearLayout.LayoutParams(-1, 0));
        this.mFluidDivider = view;
        ButtonSimple buttonSimple = new ButtonSimple(context, null, 0, 6, null);
        this.mCTA = buttonSimple;
        this.mValidationObserver = new Observer() { // from class: com.moneyfarm.sections.wizard.components.PhoneAppointmentComponent$$ExternalSyntheticLambda15
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                PhoneAppointmentComponent.mValidationObserver$lambda$1(PhoneAppointmentComponent.this, ((Boolean) obj).booleanValue());
            }
        };
        this.mAppointmentTypesObserver = new Observer() { // from class: com.moneyfarm.sections.wizard.components.PhoneAppointmentComponent$$ExternalSyntheticLambda16
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                PhoneAppointmentComponent.mAppointmentTypesObserver$lambda$3(PhoneAppointmentComponent.this, (LiveDataResult) obj);
            }
        };
        this.mBookAppointmentObserver = new Observer() { // from class: com.moneyfarm.sections.wizard.components.PhoneAppointmentComponent$$ExternalSyntheticLambda17
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                PhoneAppointmentComponent.mBookAppointmentObserver$lambda$6(PhoneAppointmentComponent.this, (LiveDataResult) obj);
            }
        };
        this.mBookImmediateCallbackObserver = new Observer() { // from class: com.moneyfarm.sections.wizard.components.PhoneAppointmentComponent$$ExternalSyntheticLambda18
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                PhoneAppointmentComponent.mBookImmediateCallbackObserver$lambda$8(PhoneAppointmentComponent.this, (LiveDataResult) obj);
            }
        };
        this.itemView.setId(R.id.wizard_phone_appointment_component);
        setup(headerSimple);
        HeaderSimple.setPaddingRes$default(headerSimple, null, Integer.valueOf(R.dimen.CommonMargin8), null, Integer.valueOf(R.dimen.CommonMargin8), 5, null);
        LinearLayout linearLayout = binding.contentWrapper;
        headerSimple.setId(R.id.wizard_phone_appointment_component_mode_header);
        linearLayout.addView(headerSimple);
        LinearLayout linearLayout2 = binding.contentWrapper;
        cellSelectionDetailed.setId(R.id.wizard_phone_appointment_component_mode_immediate);
        linearLayout2.addView(cellSelectionDetailed);
        LinearLayout linearLayout3 = binding.contentWrapper;
        cellSelectionDetailed2.setId(R.id.wizard_phone_appointment_component_mode_book);
        linearLayout3.addView(cellSelectionDetailed2);
        setup(headerSimple2);
        HeaderSimple.setPaddingRes$default(headerSimple2, null, null, null, Integer.valueOf(R.dimen.CommonMargin8), 7, null);
        LinearLayout linearLayout4 = binding.contentWrapper;
        headerSimple2.setId(R.id.wizard_phone_appointment_component_mode_footer);
        linearLayout4.addView(headerSimple2);
        setup(headerSimple3);
        HeaderSimple.setPaddingRes$default(headerSimple3, null, Integer.valueOf(R.dimen.CommonMargin8), null, Integer.valueOf(R.dimen.CommonMargin8), 5, null);
        LinearLayout linearLayout5 = binding.contentWrapper;
        headerSimple3.setId(R.id.wizard_phone_appointment_component_callType_header);
        linearLayout5.addView(headerSimple3);
        LinearLayout linearLayout6 = binding.contentWrapper;
        cellSelectionDetailed3.setId(R.id.wizard_phone_appointment_component_callType_phone);
        linearLayout6.addView(cellSelectionDetailed3);
        LinearLayout linearLayout7 = binding.contentWrapper;
        cellSelectionDetailed4.setId(R.id.wizard_phone_appointment_component_callType_video);
        linearLayout7.addView(cellSelectionDetailed4);
        LinearLayout linearLayout8 = binding.contentWrapper;
        notificationView.setId(R.id.wizard_phone_appointment_component_callType_notification);
        linearLayout8.addView(notificationView);
        isNotAttached.setupMargins$default(notificationView, Integer.valueOf(R.dimen.CommonMargin16), Integer.valueOf(R.dimen.CommonMargin12), Integer.valueOf(R.dimen.CommonMargin16), null, 8, null);
        HeaderSimple.setPaddingRes$default(cellPhoneAppointment.getDaysHeader(), null, Integer.valueOf(R.dimen.CommonMargin16), null, Integer.valueOf(R.dimen.CommonMargin12), 5, null);
        HeaderSimple.setPaddingRes$default(cellPhoneAppointment.getTimeHeader(), null, Integer.valueOf(R.dimen.CommonMargin16), null, Integer.valueOf(R.dimen.CommonMargin12), 5, null);
        isNotAttached.setPaddingRes$default(cellPhoneAppointment, null, null, null, Integer.valueOf(R.dimen.CommonMargin12), 7, null);
        LinearLayout linearLayout9 = binding.contentWrapper;
        cellPhoneAppointment.setId(R.id.wizard_phone_appointment_component_bookAppointment_cell);
        linearLayout9.addView(cellPhoneAppointment);
        setup(headerSimple4);
        HeaderSimple.setPaddingRes$default(headerSimple4, null, Integer.valueOf(R.dimen.CommonMargin8), null, Integer.valueOf(R.dimen.CommonMargin8), 5, null);
        LinearLayout linearLayout10 = binding.contentWrapper;
        headerSimple4.setId(R.id.wizard_phone_appointment_component_phoneNumber_header);
        linearLayout10.addView(headerSimple4);
        r5.collapseTopIfEmpty(true);
        CellFormItem.collapseBottomIfEmpty$default((CellFormItem) r5, true, false, false, 6, null);
        r5.setEditorActionNext(null);
        LinearLayout linearLayout11 = binding.contentWrapper;
        r5.setId(R.id.wizard_phone_appointment_component_phoneNumber_cell);
        linearLayout11.addView((View) r5);
        cellNotification.setStyle(NotificationType.Loader.INSTANCE);
        cellNotification.setVisibility(8);
        LinearLayout linearLayout12 = binding.contentWrapper;
        cellNotification.setId(R.id.wizard_phone_appointment_component_immediateInProgress);
        linearLayout12.addView(cellNotification);
        binding.contentWrapper.addView(view);
        LinearLayout linearLayout13 = binding.contentWrapper;
        buttonSimple.setId(R.id.wizard_phone_appointment_component_cta);
        linearLayout13.addView(buttonSimple);
        int i = R.dimen.CommonMargin16;
        int i2 = R.dimen.CommonMargin16;
        buttonSimple.setMarginRes(Integer.valueOf(i), Integer.valueOf(R.dimen.CommonMargin12), Integer.valueOf(i2), Integer.valueOf(R.dimen.CommonMargin4));
        buttonSimple.setEnabled(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void mValidationObserver$lambda$1(PhoneAppointmentComponent phoneAppointmentComponent, boolean z) {
        phoneAppointmentComponent.mCTA.setEnabled(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void mAppointmentTypesObserver$lambda$3(PhoneAppointmentComponent phoneAppointmentComponent, LiveDataResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (result instanceof LiveDataResult.Loading) {
            phoneAppointmentComponent.getParent().setLoading(((LiveDataResult.Loading) result).getLoading());
            return;
        }
        if ((result instanceof LiveDataResult.ErrorException) || (result instanceof LiveDataResult.Failure)) {
            phoneAppointmentComponent.getParent().setLoading(false);
            MfAlertUtils.Companion companion = MfAlertUtils.INSTANCE;
            View pageFragmentVew = phoneAppointmentComponent.getParent().getPageFragmentVew();
            companion.showError(pageFragmentVew != null ? pageFragmentVew.getContext() : null, MfErrorEntity.EmptyError.INSTANCE);
            return;
        }
        if (!(result instanceof LiveDataResult.Success)) {
            throw new NoWhenBranchMatchedException();
        }
        VMComponent mComponent = phoneAppointmentComponent.getMComponent();
        VMPhoneAppointment vMPhoneAppointment = mComponent instanceof VMPhoneAppointment ? (VMPhoneAppointment) mComponent : null;
        if (vMPhoneAppointment != null) {
            LiveDataResult.Success success = (LiveDataResult.Success) result;
            phoneAppointmentComponent.continueSetup(vMPhoneAppointment, ((VMPhoneAppointment.AppointmentTypes) success.getData()).getTypes().contains(VMPhoneAppointment.AppointmentType.Video), ((VMPhoneAppointment.AppointmentTypes) success.getData()).getImmediateCallbackAvailable());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void mBookAppointmentObserver$lambda$6(PhoneAppointmentComponent phoneAppointmentComponent, LiveDataResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (result instanceof LiveDataResult.Loading) {
            phoneAppointmentComponent.getParent().setLoading(((LiveDataResult.Loading) result).getLoading());
            return;
        }
        if ((result instanceof LiveDataResult.ErrorException) || (result instanceof LiveDataResult.Failure)) {
            phoneAppointmentComponent.getParent().setLoading(false);
            MfAlertUtils.Companion companion = MfAlertUtils.INSTANCE;
            View pageFragmentVew = phoneAppointmentComponent.getParent().getPageFragmentVew();
            companion.showError(pageFragmentVew != null ? pageFragmentVew.getContext() : null, MfErrorEntity.EmptyError.INSTANCE);
            return;
        }
        if (!(result instanceof LiveDataResult.Success)) {
            throw new NoWhenBranchMatchedException();
        }
        VMComponent mComponent = phoneAppointmentComponent.getMComponent();
        VMPhoneAppointment vMPhoneAppointment = mComponent instanceof VMPhoneAppointment ? (VMPhoneAppointment) mComponent : null;
        if (vMPhoneAppointment != null) {
            phoneAppointmentComponent.getParent().setLoading(false);
            String nextStep = vMPhoneAppointment.getNextStep();
            if (nextStep != null) {
                MultiComponentPageDelegate.onLoad$default(phoneAppointmentComponent.getParent(), nextStep, null, null, null, null, 30, null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void mBookImmediateCallbackObserver$lambda$8(PhoneAppointmentComponent phoneAppointmentComponent, LiveDataResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (result instanceof LiveDataResult.Loading) {
            phoneAppointmentComponent.getParent().setLoading(((LiveDataResult.Loading) result).getLoading());
            return;
        }
        if ((result instanceof LiveDataResult.ErrorException) || (result instanceof LiveDataResult.Failure)) {
            phoneAppointmentComponent.getParent().setLoading(false);
            MfAlertUtils.Companion companion = MfAlertUtils.INSTANCE;
            View pageFragmentVew = phoneAppointmentComponent.getParent().getPageFragmentVew();
            companion.showError(pageFragmentVew != null ? pageFragmentVew.getContext() : null, MfErrorEntity.EmptyError.INSTANCE);
            return;
        }
        if (!(result instanceof LiveDataResult.Success)) {
            throw new NoWhenBranchMatchedException();
        }
        phoneAppointmentComponent.getParent().setLoading(false);
        VMComponent mComponent = phoneAppointmentComponent.getMComponent();
        VMPhoneAppointment vMPhoneAppointment = mComponent instanceof VMPhoneAppointment ? (VMPhoneAppointment) mComponent : null;
        if (vMPhoneAppointment != null) {
            phoneAppointmentComponent.showImmediateInProgress(vMPhoneAppointment);
        }
    }

    @Override // com.moneyfarm.sections.wizard.components.AbsComponent
    public void setupComponent(VMComponent component) {
        Intrinsics.checkNotNullParameter(component, "component");
        super.setupComponent(component);
        if (component instanceof VMPhoneAppointment) {
            this.itemView.setVisibility(4);
            VMPhoneAppointment vMPhoneAppointment = (VMPhoneAppointment) component;
            vMPhoneAppointment.getValidationLiveData().observe(getParent().getPageFragment().getViewLifecycleOwner(), this.mValidationObserver);
            vMPhoneAppointment.getAppointmentTypesLiveData().observe(getParent().getPageFragment().getViewLifecycleOwner(), this.mAppointmentTypesObserver);
            vMPhoneAppointment.getBookAppointmentLiveData().observe(getParent().getPageFragment().getViewLifecycleOwner(), this.mBookAppointmentObserver);
            vMPhoneAppointment.getBookImmediateCallbackLiveData().observe(getParent().getPageFragment().getViewLifecycleOwner(), this.mBookImmediateCallbackObserver);
            Fragment pageFragment = getParent().getPageFragment();
            LifecycleOwner viewLifecycleOwner = pageFragment.getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new PhoneAppointmentComponent$setupComponent$1$1(pageFragment, component, this, null), 3, null);
            vMPhoneAppointment.setup();
        }
    }

    public final void continueSetup(final VMPhoneAppointment component, boolean videoCallsAvailable, boolean immediateCallbacksAvailable) {
        Intrinsics.checkNotNullParameter(component, "component");
        if (getParent().singleComponentMode()) {
            ViewGroup.LayoutParams layoutParams = this.mFluidDivider.getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : null;
            if (layoutParams2 != null) {
                layoutParams2.weight = 1.0f;
            }
            ViewGroup.LayoutParams layoutParams3 = this.itemView.getLayoutParams();
            LinearLayout.LayoutParams layoutParams4 = layoutParams3 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams3 : null;
            if (layoutParams4 != null) {
                layoutParams4.weight = 1.0f;
            }
        } else {
            ViewGroup.LayoutParams layoutParams5 = this.mFluidDivider.getLayoutParams();
            LinearLayout.LayoutParams layoutParams6 = layoutParams5 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams5 : null;
            if (layoutParams6 != null) {
                layoutParams6.weight = 0.0f;
            }
            ViewGroup.LayoutParams layoutParams7 = this.itemView.getLayoutParams();
            LinearLayout.LayoutParams layoutParams8 = layoutParams7 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams7 : null;
            if (layoutParams8 != null) {
                layoutParams8.weight = 0.0f;
            }
        }
        HeaderSimple.setSubtitle$default(this.mHeaderPhoneNumber, component.getPhoneNumberHeader(), 0, 2, null);
        setup(this.mCellPhoneNumber, component.getCountryPrefix(), component.getPhoneNumber(), new Function1() { // from class: com.moneyfarm.sections.wizard.components.PhoneAppointmentComponent$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit continueSetup$lambda$23;
                continueSetup$lambda$23 = PhoneAppointmentComponent.continueSetup$lambda$23(PhoneAppointmentComponent.this, component, (CharSequence) obj);
                return continueSetup$lambda$23;
            }
        });
        this.mCellAppointment.setViewModel(component.getCellVM());
        this.mCellAppointment.setSetLoading(new PhoneAppointmentComponent$continueSetup$2(getParent()));
        this.mCellAppointment.setOnSlotSelected(new Function1() { // from class: com.moneyfarm.sections.wizard.components.PhoneAppointmentComponent$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit continueSetup$lambda$24;
                continueSetup$lambda$24 = PhoneAppointmentComponent.continueSetup$lambda$24(VMPhoneAppointment.this, (String) obj);
                return continueSetup$lambda$24;
            }
        });
        this.mCellAppointment.setObserver(getParent().getPageFragment());
        this.mCellAppointment.stubSetup();
        this.mImmediateInProgress.setTitle(component.getImmediateRequestedTitle());
        this.mImmediateInProgress.setText(component.getImmediateRequestedText());
        setupMode(component, videoCallsAvailable, immediateCallbacksAvailable);
        this.itemView.post(new Runnable() { // from class: com.moneyfarm.sections.wizard.components.PhoneAppointmentComponent$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                PhoneAppointmentComponent.continueSetup$lambda$25(PhoneAppointmentComponent.this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit continueSetup$lambda$23(PhoneAppointmentComponent phoneAppointmentComponent, VMPhoneAppointment vMPhoneAppointment, CharSequence it) {
        Intrinsics.checkNotNullParameter(it, "it");
        CharSequence numberText = phoneAppointmentComponent.mCellPhoneNumber.getNumberText();
        vMPhoneAppointment.setCountryPrefix(StringsKt.isBlank(numberText) ? "" : phoneAppointmentComponent.mCellPhoneNumber.getPrefixText().toString());
        vMPhoneAppointment.setPhoneNumber(StringsKt.isBlank(numberText) ? "" : numberText.toString());
        vMPhoneAppointment.setFullPhoneNumber(StringsKt.isBlank(numberText) ? "" : StringsKt.replace$default(phoneAppointmentComponent.mCellPhoneNumber.getText().toString(), StringUtils.SPACE, "", false, 4, (Object) null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit continueSetup$lambda$24(VMPhoneAppointment vMPhoneAppointment, String str) {
        vMPhoneAppointment.setSlot(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void continueSetup$lambda$25(PhoneAppointmentComponent phoneAppointmentComponent) {
        phoneAppointmentComponent.mCellAppointment.fetchTimeSlots();
        phoneAppointmentComponent.itemView.setVisibility(0);
    }

    private final void setupMode(final VMPhoneAppointment component, final boolean videoCallsAvailable, boolean immediateCallbacksAvailable) {
        if (immediateCallbacksAvailable) {
            HeaderSimple.setSubtitle$default(this.mHeaderMode, component.getModeHeader(), 0, 2, null);
            this.mHeaderMode.setVisibility(0);
            this.mCellImmediateCallback.setText(component.getModeImmediate());
            this.mCellImmediateCallback.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.wizard.components.PhoneAppointmentComponent$$ExternalSyntheticLambda10
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PhoneAppointmentComponent.this.onImmediateCallback(component);
                }
            });
            this.mCellImmediateCallback.setVisibility(0);
            this.mCellBookAppointment.setText(component.getModeBook());
            this.mCellBookAppointment.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.wizard.components.PhoneAppointmentComponent$$ExternalSyntheticLambda11
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PhoneAppointmentComponent.this.onBookAppointment(component, videoCallsAvailable);
                }
            });
            this.mCellBookAppointment.setVisibility(0);
            this.mFooterMode.setVisibility(0);
            VMPhoneAppointment.Mode mode = component.getMode();
            int i = mode == null ? -1 : WhenMappings.$EnumSwitchMapping$0[mode.ordinal()];
            if (i == 1) {
                onBookAppointment(component, videoCallsAvailable);
                return;
            } else if (i == 2) {
                showImmediateInProgress(component);
                return;
            } else {
                onImmediateCallback(component);
                return;
            }
        }
        this.mHeaderMode.setVisibility(8);
        this.mCellImmediateCallback.setVisibility(8);
        this.mCellBookAppointment.setVisibility(8);
        this.mFooterMode.setVisibility(8);
        onBookAppointment(component, videoCallsAvailable);
    }

    public final void showImmediateInProgress(VMPhoneAppointment component) {
        Intrinsics.checkNotNullParameter(component, "component");
        component.setMode(VMPhoneAppointment.Mode.ImmediateInProgress);
        this.mHeaderMode.setVisibility(8);
        this.mCellImmediateCallback.setVisibility(8);
        this.mCellBookAppointment.setVisibility(8);
        this.mFooterMode.setVisibility(8);
        this.mHeaderPhoneNumber.setVisibility(8);
        setVisibility(8);
        this.mCellAppointment.setVisibility(8);
        this.mFluidDivider.setVisibility(8);
        this.mCTA.setVisibility(8);
        this.mImmediateInProgress.setVisibility(0);
    }

    private final void setSelected(CellSelectionDetailed cell, IconInterface icon, boolean selected) {
        CellSelectionDetailed.showRadioButton$default(cell, selected, false, 2, null);
        cell.setSelected(selected);
        CellSelectionDetailed.setUniconsIcon$default(cell, icon, 20, 0, selected ? com.moneyfarm.designSystem.R.color.AccentTokenSecondaryRegular : com.moneyfarm.designSystem.R.color.InterfaceNeutralRegular, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onBookAppointment(final VMPhoneAppointment component, boolean videoCallsAvailable) {
        component.setMode(VMPhoneAppointment.Mode.Book);
        setSelected(this.mCellImmediateCallback, HugeIcons.INSTANCE.getIcon("call-incoming-04"), false);
        setSelected(this.mCellBookAppointment, HugeIcons.INSTANCE.getIcon("calendar-03"), true);
        HeaderSimple.setCaption$default(this.mFooterMode, component.getDescriptionBook(), 0, 2, null);
        this.mCellAppointment.setVisibility(0);
        ButtonSimple.setText$default(this.mCTA, component.getCtaLabelBook(), false, 2, null);
        this.mCTA.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.wizard.components.PhoneAppointmentComponent$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VMPhoneAppointment.this.bookAppointment();
            }
        });
        this.mCTA.setVisibility(0);
        showTypeSelector(component, videoCallsAvailable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onImmediateCallback(final VMPhoneAppointment component) {
        component.setMode(VMPhoneAppointment.Mode.Immediate);
        setSelected(this.mCellBookAppointment, HugeIcons.INSTANCE.getIcon("calendar-03"), false);
        setSelected(this.mCellImmediateCallback, HugeIcons.INSTANCE.getIcon("call-incoming-04"), true);
        HeaderSimple.setCaption$default(this.mFooterMode, component.getDescriptionImmediate(), 0, 2, null);
        this.mCellAppointment.setVisibility(8);
        ButtonSimple.setText$default(this.mCTA, component.getCtaLabelImmediate(), false, 2, null);
        this.mCTA.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.wizard.components.PhoneAppointmentComponent$$ExternalSyntheticLambda9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VMPhoneAppointment.this.bookImmediateCallback();
            }
        });
        this.mCTA.setVisibility(0);
        showTypeSelector(component, false);
    }

    private final void showTypeSelector(final VMPhoneAppointment component, boolean show) {
        if (show) {
            HeaderSimple.setSubtitle$default(this.mHeaderCallType, component.getTypeHeader(), 0, 2, null);
            this.mHeaderCallType.setVisibility(0);
            this.mCellCallTypePhone.setText(component.getTypePhone());
            this.mCellCallTypePhone.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.wizard.components.PhoneAppointmentComponent$$ExternalSyntheticLambda6
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PhoneAppointmentComponent.this.onPhoneCall(component);
                }
            });
            this.mCellCallTypePhone.setVisibility(0);
            this.mCellCallTypeVideo.setText(component.getTypeVideo());
            this.mCellCallTypeVideo.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.wizard.components.PhoneAppointmentComponent$$ExternalSyntheticLambda7
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PhoneAppointmentComponent.this.onVideoCall(component);
                }
            });
            this.mCellCallTypeVideo.setVisibility(0);
            NotificationView.setStyle$default(this.mCallTypeNotification, NotificationType.Info.INSTANCE, false, false, 6, null);
            this.mCallTypeNotification.setText(component.getTypeVideoBookDescription());
            this.mCallTypeNotification.setVisibility(0);
            int i = WhenMappings.$EnumSwitchMapping$1[component.getType().ordinal()];
            if (i == 1) {
                onPhoneCall(component);
                return;
            } else {
                if (i != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                onVideoCall(component);
                return;
            }
        }
        this.mHeaderCallType.setVisibility(8);
        this.mCellCallTypePhone.setVisibility(8);
        this.mCellCallTypeVideo.setVisibility(8);
        this.mCallTypeNotification.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onPhoneCall(VMPhoneAppointment component) {
        component.setType(VMPhoneAppointment.AppointmentType.Phone);
        setSelected(this.mCellCallTypeVideo, HugeIcons.INSTANCE.getIcon("video-01"), false);
        setSelected(this.mCellCallTypePhone, HugeIcons.INSTANCE.getIcon("call-02"), true);
        this.mCallTypeNotification.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onVideoCall(VMPhoneAppointment component) {
        component.setType(VMPhoneAppointment.AppointmentType.Video);
        setSelected(this.mCellCallTypePhone, HugeIcons.INSTANCE.getIcon("call-02"), false);
        setSelected(this.mCellCallTypeVideo, HugeIcons.INSTANCE.getIcon("video-01"), true);
        this.mCallTypeNotification.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setupDedicatedConsultant(final VMPhoneAppointment component) {
        this.binding.contentWrapper.removeAllViews();
        LinearLayout linearLayout = this.binding.contentWrapper;
        Context context = this.binding.contentWrapper.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ComposeView composeView = new ComposeView(context, null, 0, 6, null);
        composeView.setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed.INSTANCE);
        composeView.setContent(ComposableLambdaKt.composableLambdaInstance(1849826595, true, new Function2() { // from class: com.moneyfarm.sections.wizard.components.PhoneAppointmentComponent$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit unit;
                unit = PhoneAppointmentComponent.setupDedicatedConsultant$lambda$37$lambda$36(VMPhoneAppointment.this, this, (Composer) obj, ((Integer) obj2).intValue());
                return unit;
            }
        }));
        linearLayout.addView(composeView);
        Fragment pageFragment = getParent().getPageFragment();
        LifecycleOwner viewLifecycleOwner = pageFragment.getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new PhoneAppointmentComponent$setupDedicatedConsultant$2$1(pageFragment, component, this, null), 3, null);
        LifecycleOwner viewLifecycleOwner2 = pageFragment.getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner2), null, null, new PhoneAppointmentComponent$setupDedicatedConsultant$2$2(pageFragment, component, this, null), 3, null);
        this.itemView.post(new Runnable() { // from class: com.moneyfarm.sections.wizard.components.PhoneAppointmentComponent$$ExternalSyntheticLambda13
            @Override // java.lang.Runnable
            public final void run() {
                PhoneAppointmentComponent.setupDedicatedConsultant$lambda$39(PhoneAppointmentComponent.this);
            }
        });
        component.pollForAppointments(new Function0() { // from class: com.moneyfarm.sections.wizard.components.PhoneAppointmentComponent$$ExternalSyntheticLambda14
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                boolean z;
                z = PhoneAppointmentComponent.setupDedicatedConsultant$lambda$40(PhoneAppointmentComponent.this);
                return Boolean.valueOf(z);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupDedicatedConsultant$lambda$37$lambda$36(final VMPhoneAppointment vMPhoneAppointment, final PhoneAppointmentComponent phoneAppointmentComponent, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C392@18172L811,392@18157L826:PhoneAppointmentComponent.kt#g2aha6");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1849826595, i, -1, "com.moneyfarm.sections.wizard.components.PhoneAppointmentComponent.setupDedicatedConsultant.<anonymous>.<anonymous> (PhoneAppointmentComponent.kt:392)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(-375519961, true, new Function2() { // from class: com.moneyfarm.sections.wizard.components.PhoneAppointmentComponent$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit unit;
                    unit = PhoneAppointmentComponent.setupDedicatedConsultant$lambda$37$lambda$36$lambda$35(VMPhoneAppointment.this, phoneAppointmentComponent, (Composer) obj, ((Integer) obj2).intValue());
                    return unit;
                }
            }, composer, 54), composer, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupDedicatedConsultant$lambda$37$lambda$36$lambda$35(final VMPhoneAppointment vMPhoneAppointment, final PhoneAppointmentComponent phoneAppointmentComponent, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C398@18461L500,393@18198L763:PhoneAppointmentComponent.kt#g2aha6");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-375519961, i, -1, "com.moneyfarm.sections.wizard.components.PhoneAppointmentComponent.setupDedicatedConsultant.<anonymous>.<anonymous>.<anonymous> (PhoneAppointmentComponent.kt:393)");
            }
            CardSimpleKt.CardSimple(PaddingKt.m1223paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 2, null), CardBorder.Default.INSTANCE, null, ComposableLambdaKt.rememberComposableLambda(3867417, true, new Function2() { // from class: com.moneyfarm.sections.wizard.components.PhoneAppointmentComponent$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit unit;
                    unit = PhoneAppointmentComponent.setupDedicatedConsultant$lambda$37$lambda$36$lambda$35$lambda$34(VMPhoneAppointment.this, phoneAppointmentComponent, (Composer) obj, ((Integer) obj2).intValue());
                    return unit;
                }
            }, composer, 54), composer, 3120, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupDedicatedConsultant$lambda$37$lambda$36$lambda$35$lambda$34(VMPhoneAppointment vMPhoneAppointment, PhoneAppointmentComponent phoneAppointmentComponent, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C403@18741L16,404@18817L15,405@18888L17,399@18491L444:PhoneAppointmentComponent.kt#g2aha6");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(3867417, i, -1, "com.moneyfarm.sections.wizard.components.PhoneAppointmentComponent.setupDedicatedConsultant.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PhoneAppointmentComponent.kt:399)");
            }
            Modifier m1221padding3ABfNKs = PaddingKt.m1221padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
            UiState uiState = (UiState) SnapshotStateKt.collectAsState(vMPhoneAppointment.getUiStateFlow(), null, composer, 0, 1).getValue();
            ComposerKt.sourceInformationMarkerStart(composer, -578368152, "CC(remember):PhoneAppointmentComponent.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(phoneAppointmentComponent);
            PhoneAppointmentComponent$setupDedicatedConsultant$1$1$1$1$1$1 rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new PhoneAppointmentComponent$setupDedicatedConsultant$1$1$1$1$1$1(phoneAppointmentComponent);
                composer.updateRememberedValue(rememberedValue);
            }
            KFunction kFunction = (KFunction) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -578365878, "CC(remember):PhoneAppointmentComponent.kt#9igjgp");
            boolean changedInstance2 = composer.changedInstance(phoneAppointmentComponent);
            PhoneAppointmentComponent$setupDedicatedConsultant$1$1$1$1$2$1 rememberedValue2 = composer.rememberedValue();
            if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new PhoneAppointmentComponent$setupDedicatedConsultant$1$1$1$1$2$1(phoneAppointmentComponent);
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ContactUsContentKt.ContactUsContent(uiState, (Function1) kFunction, (Function1) ((KFunction) rememberedValue2), m1221padding3ABfNKs, composer, 0, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupDedicatedConsultant$lambda$39(PhoneAppointmentComponent phoneAppointmentComponent) {
        phoneAppointmentComponent.itemView.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean setupDedicatedConsultant$lambda$40(PhoneAppointmentComponent phoneAppointmentComponent) {
        return !phoneAppointmentComponent.itemView.isAttachedToWindow();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onEditRequest(AppointmentEntity appointment) {
        Context context = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        PhoneAppointmentUtilsKt.onEditAppointmentRequest(context, appointment);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onDeleteRequest(AppointmentEntity appointment) {
        Context context = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        PhoneAppointmentUtilsKt.onDeleteAppointmentRequest(context, appointment, getParent().getPageFragment(), new Function0() { // from class: com.moneyfarm.sections.wizard.components.PhoneAppointmentComponent$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit unit;
                unit = Unit.INSTANCE;
                return unit;
            }
        });
    }
}
