package com.moneyfarm.sections.contacts.composables;

import androidx.autofill.HintConstants;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.material.SurfaceKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.composables.AlertKt;
import com.moneyfarm.ds.composables.AlertStyle;
import com.moneyfarm.ds.composables.AvatarKt;
import com.moneyfarm.ds.composables.ButtonSimpleKt;
import com.moneyfarm.ds.composables.ButtonSimpleStyle;
import com.moneyfarm.ds.composables.CardSimpleKt;
import com.moneyfarm.ds.composables.MfChipGroupKt;
import com.moneyfarm.ds.composables.SegmentedControlKt;
import com.moneyfarm.ds.composables.SpacersKt;
import com.moneyfarm.ds.composables.UniconKt;
import com.moneyfarm.ds.composables.Variant;
import com.moneyfarm.ds.composables.models.CardBorder;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.i18n.I18n;
import com.moneyfarm.sections.contacts.models.CallType;
import com.moneyfarm.sections.contacts.models.CtaData;
import com.moneyfarm.sections.contacts.models.PhoneAppointmentUiState;
import com.moneyfarm.ui.compose.BookAppointmentData;
import com.moneyfarm.ui.compose.BookAppointmentKt;
import com.moneyfarm.ui.compose.InputPhoneKt;
import com.moneyfarm.ui.compose.PhoneData;
import com.salesforce.marketingcloud.analytics.stats.b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import net.zetetic.database.sqlcipher.SQLiteDatabase;

/* compiled from: PhoneAppointment.kt */
@Metadata(d1 = {"\u0000X\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0010\u001a\u009d\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00010\u00102\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0013\u001a\u00020\u0014H\u0007¢\u0006\u0002\u0010\u0015\u001a3\u0010\u0016\u001a\u00020\u00012\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0003¢\u0006\u0002\u0010\u0019\u001a3\u0010\u001a\u001a\u00020\u00012\b\u0010\u0017\u001a\u0004\u0018\u00010\u001b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0003¢\u0006\u0002\u0010\u001c\u001aM\u0010\u001d\u001a\u00020\u00012\u0006\u0010\u001e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00010\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\r2\u0006\u0010\u001f\u001a\u00020 H\u0003¢\u0006\u0004\b!\u0010\"\u001a\u001f\u0010#\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u000bH\u0001¢\u0006\u0002\u0010$\u001a\u001e\u0010%\u001a\u00020\u00032\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u00182\b\u0010'\u001a\u0004\u0018\u00010(H\u0002\u001a\b\u0010)\u001a\u00020\u0003H\u0007\u001a\r\u0010*\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010+\u001a\b\u0010,\u001a\u00020\u0003H\u0007\u001a\r\u0010-\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010+\u001a\b\u0010.\u001a\u00020\u0003H\u0007\u001a\r\u0010/\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010+\u001a\b\u00100\u001a\u00020\u0003H\u0007\u001a\r\u00101\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010+\u001a\b\u00102\u001a\u00020\u0003H\u0007\u001a\r\u00103\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010+\u001a\b\u00104\u001a\u00020\u0003H\u0007\u001a\r\u00105\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010+\u001a\b\u00106\u001a\u00020\u0003H\u0007\u001a\r\u00107\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010+¨\u00068"}, d2 = {"PhoneAppointment", "", "state", "Lcom/moneyfarm/sections/contacts/models/PhoneAppointmentUiState;", "onBookAppointmentSelected", "Lkotlin/Function0;", "onImmediateCallbackSelected", "onPhoneSelected", "onVideoSelected", "onCtaClick", "bookAppointmentData", "Lcom/moneyfarm/ui/compose/BookAppointmentData;", "phoneNumberPrefix", "", HintConstants.AUTOFILL_HINT_PHONE_NUMBER, "onPhoneNumberInputChanged", "Lkotlin/Function1;", "Lcom/moneyfarm/ui/compose/PhoneData;", "phoneNumberPlaceholder", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/moneyfarm/sections/contacts/models/PhoneAppointmentUiState;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lcom/moneyfarm/ui/compose/BookAppointmentData;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;III)V", "AppointmentTypeSelectionUI", "data", "Lcom/moneyfarm/sections/contacts/models/PhoneAppointmentUiState$AppointmentTypeData;", "(Lcom/moneyfarm/sections/contacts/models/PhoneAppointmentUiState$AppointmentTypeData;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "CallTypeSelectionUI", "Lcom/moneyfarm/sections/contacts/models/PhoneAppointmentUiState$CallTypeData;", "(Lcom/moneyfarm/sections/contacts/models/PhoneAppointmentUiState$CallTypeData;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "PhoneNumberUI", "phoneNumberLabel", "extraPaddingTop", "Landroidx/compose/ui/unit/Dp;", "PhoneNumberUI-aoAMqTM", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Ljava/lang/String;FLandroidx/compose/runtime/Composer;I)V", "Preview", "(Lcom/moneyfarm/sections/contacts/models/PhoneAppointmentUiState;Lcom/moneyfarm/ui/compose/BookAppointmentData;Landroidx/compose/runtime/Composer;II)V", "mockState", "appointmentType", "selectedType", "Lcom/moneyfarm/sections/contacts/models/CallType;", "phoneSelectedState", "PhoneSelectedPreview", "(Landroidx/compose/runtime/Composer;I)V", "videoSelectedState", "VideoSelectedPreview", "typeSelectorHiddenState", "TypeSelectorHiddenPreview", "noDaySelectedState", "NoDaySelectedPreview", "noPrevWeekState", "NoPrevWeekPreview", "withImmediateCallbackNotSelectedState", "WithImmediateCallbackNotSelectedPreview", "withImmediateCallbackSelectedState", "WithImmediateCallbackSelectedPreview", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class PhoneAppointmentKt {

    /* compiled from: PhoneAppointment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PhoneAppointmentUiState.AppointmentType.values().length];
            try {
                iArr[PhoneAppointmentUiState.AppointmentType.ImmediateCallback.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PhoneAppointmentUiState.AppointmentType.BookAppointment.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppointmentTypeSelectionUI$lambda$10(PhoneAppointmentUiState.AppointmentTypeData appointmentTypeData, Function0 function0, Function0 function02, int i, Composer composer, int i2) {
        AppointmentTypeSelectionUI(appointmentTypeData, function0, function02, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppointmentTypeSelectionUI$lambda$6(PhoneAppointmentUiState.AppointmentTypeData appointmentTypeData, Function0 function0, Function0 function02, int i, Composer composer, int i2) {
        AppointmentTypeSelectionUI(appointmentTypeData, function0, function02, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CallTypeSelectionUI$lambda$11(PhoneAppointmentUiState.CallTypeData callTypeData, Function0 function0, Function0 function02, int i, Composer composer, int i2) {
        CallTypeSelectionUI(callTypeData, function0, function02, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CallTypeSelectionUI$lambda$23(PhoneAppointmentUiState.CallTypeData callTypeData, Function0 function0, Function0 function02, int i, Composer composer, int i2) {
        CallTypeSelectionUI(callTypeData, function0, function02, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NoDaySelectedPreview$lambda$45(int i, Composer composer, int i2) {
        NoDaySelectedPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NoPrevWeekPreview$lambda$46(int i, Composer composer, int i2) {
        NoPrevWeekPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PhoneAppointment$lambda$5(PhoneAppointmentUiState phoneAppointmentUiState, Function0 function0, Function0 function02, Function0 function03, Function0 function04, Function0 function05, BookAppointmentData bookAppointmentData, String str, String str2, Function1 function1, String str3, Modifier modifier, int i, int i2, int i3, Composer composer, int i4) {
        PhoneAppointment(phoneAppointmentUiState, function0, function02, function03, function04, function05, bookAppointmentData, str, str2, function1, str3, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2), i3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PhoneNumberUI_aoAMqTM$lambda$24(String str, String str2, String str3, Function1 function1, String str4, float f, int i, Composer composer, int i2) {
        m18517PhoneNumberUIaoAMqTM(str, str2, str3, function1, str4, f, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PhoneSelectedPreview$lambda$42(int i, Composer composer, int i2) {
        PhoneSelectedPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview$lambda$39(PhoneAppointmentUiState phoneAppointmentUiState, BookAppointmentData bookAppointmentData, int i, int i2, Composer composer, int i3) {
        Preview(phoneAppointmentUiState, bookAppointmentData, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TypeSelectorHiddenPreview$lambda$44(int i, Composer composer, int i2) {
        TypeSelectorHiddenPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VideoSelectedPreview$lambda$43(int i, Composer composer, int i2) {
        VideoSelectedPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WithImmediateCallbackNotSelectedPreview$lambda$47(int i, Composer composer, int i2) {
        WithImmediateCallbackNotSelectedPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WithImmediateCallbackSelectedPreview$lambda$48(int i, Composer composer, int i2) {
        WithImmediateCallbackSelectedPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void PhoneAppointment(final PhoneAppointmentUiState state, final Function0<Unit> onBookAppointmentSelected, final Function0<Unit> onImmediateCallbackSelected, final Function0<Unit> onPhoneSelected, final Function0<Unit> onVideoSelected, final Function0<Unit> onCtaClick, final BookAppointmentData bookAppointmentData, final String phoneNumberPrefix, final String phoneNumber, final Function1<? super PhoneData, Unit> onPhoneNumberInputChanged, String str, Modifier modifier, Composer composer, final int i, final int i2, final int i3) {
        int i4;
        int i5;
        int i6;
        Composer composer2;
        final String str2;
        final Modifier modifier2;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(onBookAppointmentSelected, "onBookAppointmentSelected");
        Intrinsics.checkNotNullParameter(onImmediateCallbackSelected, "onImmediateCallbackSelected");
        Intrinsics.checkNotNullParameter(onPhoneSelected, "onPhoneSelected");
        Intrinsics.checkNotNullParameter(onVideoSelected, "onVideoSelected");
        Intrinsics.checkNotNullParameter(onCtaClick, "onCtaClick");
        Intrinsics.checkNotNullParameter(bookAppointmentData, "bookAppointmentData");
        Intrinsics.checkNotNullParameter(phoneNumberPrefix, "phoneNumberPrefix");
        Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
        Intrinsics.checkNotNullParameter(onPhoneNumberInputChanged, "onPhoneNumberInputChanged");
        Composer startRestartGroup = composer.startRestartGroup(-165387641);
        ComposerKt.sourceInformation(startRestartGroup, "C(PhoneAppointment)N(state,onBookAppointmentSelected,onImmediateCallbackSelected,onPhoneSelected,onVideoSelected,onCtaClick,bookAppointmentData,phoneNumberPrefix,phoneNumber,onPhoneNumberInputChanged,phoneNumberPlaceholder,modifier)66@2786L3979:PhoneAppointment.kt#6orrra");
        if ((i & 6) == 0) {
            i4 = (startRestartGroup.changedInstance(state) ? 4 : 2) | i;
        } else {
            i4 = i;
        }
        if ((i & 48) == 0) {
            i4 |= startRestartGroup.changedInstance(onBookAppointmentSelected) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i4 |= startRestartGroup.changedInstance(onImmediateCallbackSelected) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i4 |= startRestartGroup.changedInstance(onPhoneSelected) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i4 |= startRestartGroup.changedInstance(onVideoSelected) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i4 |= startRestartGroup.changedInstance(onCtaClick) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i4 |= startRestartGroup.changedInstance(bookAppointmentData) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i4 |= startRestartGroup.changed(phoneNumberPrefix) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i4 |= startRestartGroup.changed(phoneNumber) ? AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL : 33554432;
        }
        if ((805306368 & i) == 0) {
            i4 |= startRestartGroup.changedInstance(onPhoneNumberInputChanged) ? SQLiteDatabase.ENABLE_WRITE_AHEAD_LOGGING : SQLiteDatabase.CREATE_IF_NECESSARY;
        }
        int i7 = i4;
        int i8 = i3 & 1024;
        if (i8 != 0) {
            i5 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            i5 = i2 | (startRestartGroup.changed(str) ? 4 : 2);
        } else {
            i5 = i2;
        }
        int i9 = i3 & 2048;
        if (i9 != 0) {
            i5 |= 48;
            i6 = i9;
        } else if ((i2 & 48) == 0) {
            i6 = i9;
            i5 |= startRestartGroup.changed(modifier) ? 32 : 16;
        } else {
            i6 = i9;
        }
        int i10 = i5;
        if (!startRestartGroup.shouldExecute(((i7 & 306783379) == 306783378 && (i10 & 19) == 18) ? false : true, i7 & 1)) {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
            str2 = str;
            modifier2 = modifier;
        } else {
            final String str3 = i8 != 0 ? null : str;
            Modifier.Companion companion = i6 != 0 ? Modifier.INSTANCE : modifier;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-165387641, i7, i10, "com.moneyfarm.sections.contacts.composables.PhoneAppointment (PhoneAppointment.kt:65)");
            }
            Modifier fillMaxSize$default = SizeKt.fillMaxSize$default(companion, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), startRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, fillMaxSize$default);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(startRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            startRestartGroup.startReusableNode();
            if (startRestartGroup.getInserting()) {
                startRestartGroup.createNode(constructor);
            } else {
                startRestartGroup.useNode();
            }
            Composer m5397constructorimpl = Updater.m5397constructorimpl(startRestartGroup);
            Updater.m5404setimpl(m5397constructorimpl, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
            }
            Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1907930529, "C71@2970L21,67@2838L3410,151@6378L6,148@6258L501:PhoneAppointment.kt#6orrra");
            Modifier verticalScroll$default = ScrollKt.verticalScroll$default(ColumnScope.weight$default(columnScopeInstance, SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), 1.0f, false, 2, null), ScrollKt.rememberScrollState(0, startRestartGroup, 0, 1), false, null, false, 14, null);
            Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally, startRestartGroup, 48);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap2 = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(startRestartGroup, verticalScroll$default);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            Modifier modifier3 = companion;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(startRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            startRestartGroup.startReusableNode();
            if (startRestartGroup.getInserting()) {
                startRestartGroup.createNode(constructor2);
            } else {
                startRestartGroup.useNode();
            }
            Composer m5397constructorimpl2 = Updater.m5397constructorimpl(startRestartGroup);
            Updater.m5404setimpl(m5397constructorimpl2, columnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl2.getInserting() || !Intrinsics.areEqual(m5397constructorimpl2.rememberedValue(), Integer.valueOf(hashCode2))) {
                m5397constructorimpl2.updateRememberedValue(Integer.valueOf(hashCode2));
                m5397constructorimpl2.apply(Integer.valueOf(hashCode2), setCompositeKeyHash2);
            }
            Updater.m5404setimpl(m5397constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1091407469, "C74@3081L10,76@3105L208,83@3327L10,90@3554L2660,85@3351L2863,145@6228L10:PhoneAppointment.kt#6orrra");
            SpacersKt.Spacer24(startRestartGroup, 0);
            AvatarKt.AvatarGroup(state.getAvatarImageUrls(), PaddingKt.m1223paddingVpY3zN4$default(SizeKt.m1259height3ABfNKs(Modifier.INSTANCE, Dp.m8848constructorimpl(80)), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 2, null), startRestartGroup, 0, 0);
            SpacersKt.Spacer24(startRestartGroup, 0);
            String str4 = str3;
            CardSimpleKt.CardSimple(PaddingKt.m1223paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 2, null), CardBorder.Default.INSTANCE, null, ComposableLambdaKt.rememberComposableLambda(596123625, true, new Function2() { // from class: com.moneyfarm.sections.contacts.composables.PhoneAppointmentKt$$ExternalSyntheticLambda21
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PhoneAppointment$lambda$4$lambda$2$lambda$1;
                    PhoneAppointment$lambda$4$lambda$2$lambda$1 = PhoneAppointmentKt.PhoneAppointment$lambda$4$lambda$2$lambda$1(PhoneAppointmentUiState.this, onImmediateCallbackSelected, onBookAppointmentSelected, phoneNumberPrefix, phoneNumber, onPhoneNumberInputChanged, str3, onPhoneSelected, onVideoSelected, bookAppointmentData, (Composer) obj, ((Integer) obj2).intValue());
                    return PhoneAppointment$lambda$4$lambda$2$lambda$1;
                }
            }, startRestartGroup, 54), startRestartGroup, 3120, 4);
            SpacersKt.Spacer16(startRestartGroup, 0);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            startRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            Modifier m646backgroundbw27NRU$default = BackgroundKt.m646backgroundbw27NRU$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getSpace().getSurface().m12638getRegular0d7_KjU(), null, 2, null);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap3 = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier3 = ComposedModifierKt.materializeModifier(startRestartGroup, m646backgroundbw27NRU$default);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(startRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            startRestartGroup.startReusableNode();
            if (startRestartGroup.getInserting()) {
                startRestartGroup.createNode(constructor3);
            } else {
                startRestartGroup.useNode();
            }
            Composer m5397constructorimpl3 = Updater.m5397constructorimpl(startRestartGroup);
            Updater.m5404setimpl(m5397constructorimpl3, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl3.getInserting() || !Intrinsics.areEqual(m5397constructorimpl3.rememberedValue(), Integer.valueOf(hashCode3))) {
                m5397constructorimpl3.updateRememberedValue(Integer.valueOf(hashCode3));
                m5397constructorimpl3.apply(Integer.valueOf(hashCode3), setCompositeKeyHash3);
            }
            Updater.m5404setimpl(m5397constructorimpl3, materializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -703356613, "C153@6432L317:PhoneAppointment.kt#6orrra");
            ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0(state.getCta().getLabel(), PaddingKt.m1221padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM()), state.getCta().getStyle(), null, null, null, state.getCta().getEnabled(), false, onCtaClick, startRestartGroup, (i7 << 9) & 234881024, 184);
            composer2 = startRestartGroup;
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier2 = modifier3;
            str2 = str4;
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.contacts.composables.PhoneAppointmentKt$$ExternalSyntheticLambda23
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PhoneAppointment$lambda$5;
                    PhoneAppointment$lambda$5 = PhoneAppointmentKt.PhoneAppointment$lambda$5(PhoneAppointmentUiState.this, onBookAppointmentSelected, onImmediateCallbackSelected, onPhoneSelected, onVideoSelected, onCtaClick, bookAppointmentData, phoneNumberPrefix, phoneNumber, onPhoneNumberInputChanged, str2, modifier2, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    return PhoneAppointment$lambda$5;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PhoneAppointment$lambda$4$lambda$2$lambda$1(PhoneAppointmentUiState phoneAppointmentUiState, Function0 function0, Function0 function02, String str, String str2, Function1 function1, String str3, Function0 function03, Function0 function04, BookAppointmentData bookAppointmentData, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C91@3572L2628:PhoneAppointment.kt#6orrra");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(596123625, i, -1, "com.moneyfarm.sections.contacts.composables.PhoneAppointment.<anonymous>.<anonymous>.<anonymous> (PhoneAppointment.kt:91)");
            }
            Modifier m1223paddingVpY3zN4$default = PaddingKt.m1223paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 1, null);
            Arrangement.HorizontalOrVertical m1080spacedBy0680j_4 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(m1080spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, m1223paddingVpY3zN4$default);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor);
            } else {
                composer.useNode();
            }
            Composer m5397constructorimpl = Updater.m5397constructorimpl(composer);
            Updater.m5404setimpl(m5397constructorimpl, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
            }
            Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -2032083762, "C97@3844L264:PhoneAppointment.kt#6orrra");
            AppointmentTypeSelectionUI(phoneAppointmentUiState.getAppointmentType(), function0, function02, composer, 0);
            PhoneAppointmentUiState.AppointmentTypeData appointmentType = phoneAppointmentUiState.getAppointmentType();
            if ((appointmentType != null ? appointmentType.getSelectedType() : null) == PhoneAppointmentUiState.AppointmentType.ImmediateCallback) {
                composer.startReplaceGroup(-2031740934);
                ComposerKt.sourceInformation(composer, "104@4258L457,118@5071L6,119@5149L10,113@4741L450");
                m18517PhoneNumberUIaoAMqTM(phoneAppointmentUiState.getPhoneNumberLabel(), str, str2, function1, str3, Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM(), composer, 0);
                TextKt.m2626Text4IGK_g(phoneAppointmentUiState.getAppointmentType().getImmediateCallbackDisclaimer(), PaddingKt.m1225paddingqDBjuR0$default(PaddingKt.m1223paddingVpY3zN4$default(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 2, null), 0.0f, Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM(), 0.0f, 0.0f, 13, null), MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getLabel().m12666getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getBody1(), composer, 0, 0, 65528);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-2030762388);
                ComposerKt.sourceInformation(composer, "122@5245L222,128@5493L185,133@5704L456");
                CallTypeSelectionUI(phoneAppointmentUiState.getCallType(), function03, function04, composer, 0);
                BookAppointmentKt.BookAppointment(bookAppointmentData, PaddingKt.m1223paddingVpY3zN4$default(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 2, null), composer, 0, 0);
                m18517PhoneNumberUIaoAMqTM(phoneAppointmentUiState.getPhoneNumberLabel(), str, str2, function1, str3, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), composer, 0);
                composer.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    private static final void AppointmentTypeSelectionUI(final PhoneAppointmentUiState.AppointmentTypeData appointmentTypeData, final Function0<Unit> function0, final Function0<Unit> function02, Composer composer, final int i) {
        int i2;
        ScopeUpdateScope endRestartGroup;
        Function2<? super Composer, ? super Integer, Unit> function2;
        String immediateCallbackLabel;
        Composer startRestartGroup = composer.startRestartGroup(1497478633);
        ComposerKt.sourceInformation(startRestartGroup, "C(AppointmentTypeSelectionUI)N(data,onImmediateCallbackSelected,onBookAppointmentSelected)180@7487L300,170@6978L809:PhoneAppointment.kt#6orrra");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(appointmentTypeData) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changedInstance(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= startRestartGroup.changedInstance(function02) ? 256 : 128;
        }
        if (startRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1497478633, i2, -1, "com.moneyfarm.sections.contacts.composables.AppointmentTypeSelectionUI (PhoneAppointment.kt:167)");
            }
            if (appointmentTypeData == null) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                endRestartGroup = startRestartGroup.endRestartGroup();
                if (endRestartGroup != null) {
                    function2 = new Function2() { // from class: com.moneyfarm.sections.contacts.composables.PhoneAppointmentKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit AppointmentTypeSelectionUI$lambda$6;
                            AppointmentTypeSelectionUI$lambda$6 = PhoneAppointmentKt.AppointmentTypeSelectionUI$lambda$6(PhoneAppointmentUiState.AppointmentTypeData.this, function0, function02, i, (Composer) obj, ((Integer) obj2).intValue());
                            return AppointmentTypeSelectionUI$lambda$6;
                        }
                    };
                    endRestartGroup.updateScope(function2);
                }
                return;
            }
            Modifier m1223paddingVpY3zN4$default = PaddingKt.m1223paddingVpY3zN4$default(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 2, null);
            Variant.Secondary secondary = Variant.Secondary.INSTANCE;
            EnumEntries<PhoneAppointmentUiState.AppointmentType> entries = PhoneAppointmentUiState.AppointmentType.getEntries();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(entries, 10));
            Iterator<E> it = entries.iterator();
            while (it.hasNext()) {
                int i3 = WhenMappings.$EnumSwitchMapping$0[((PhoneAppointmentUiState.AppointmentType) it.next()).ordinal()];
                if (i3 == 1) {
                    immediateCallbackLabel = appointmentTypeData.getImmediateCallbackLabel();
                } else {
                    if (i3 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    immediateCallbackLabel = appointmentTypeData.getBookAppointmentLabel();
                }
                arrayList.add(immediateCallbackLabel);
            }
            ArrayList arrayList2 = arrayList;
            int ordinal = appointmentTypeData.getSelectedType().ordinal();
            Variant.Secondary secondary2 = secondary;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 262945429, "CC(remember):PhoneAppointment.kt#9igjgp");
            boolean z = ((i2 & b.p) == 32) | ((i2 & 896) == 256);
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (z || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.sections.contacts.composables.PhoneAppointmentKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit AppointmentTypeSelectionUI$lambda$9$lambda$8;
                        AppointmentTypeSelectionUI$lambda$9$lambda$8 = PhoneAppointmentKt.AppointmentTypeSelectionUI$lambda$9$lambda$8(Function0.this, function02, ((Integer) obj).intValue());
                        return AppointmentTypeSelectionUI$lambda$9$lambda$8;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            SegmentedControlKt.SegmentedControl(secondary2, arrayList2, m1223paddingVpY3zN4$default, ordinal, (Function1) rememberedValue, startRestartGroup, Variant.Secondary.$stable, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            function2 = new Function2() { // from class: com.moneyfarm.sections.contacts.composables.PhoneAppointmentKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit AppointmentTypeSelectionUI$lambda$10;
                    AppointmentTypeSelectionUI$lambda$10 = PhoneAppointmentKt.AppointmentTypeSelectionUI$lambda$10(PhoneAppointmentUiState.AppointmentTypeData.this, function0, function02, i, (Composer) obj, ((Integer) obj2).intValue());
                    return AppointmentTypeSelectionUI$lambda$10;
                }
            };
            endRestartGroup.updateScope(function2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit AppointmentTypeSelectionUI$lambda$9$lambda$8(Function0 function0, Function0 function02, int i) {
        int i2 = WhenMappings.$EnumSwitchMapping$0[((PhoneAppointmentUiState.AppointmentType) PhoneAppointmentUiState.AppointmentType.getEntries().get(i)).ordinal()];
        if (i2 == 1) {
            function0.invoke();
        } else {
            if (i2 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            function02.invoke();
        }
        return Unit.INSTANCE;
    }

    private static final void CallTypeSelectionUI(final PhoneAppointmentUiState.CallTypeData callTypeData, final Function0<Unit> function0, final Function0<Unit> function02, Composer composer, final int i) {
        int i2;
        final Function0<Unit> function03;
        final Function0<Unit> function04;
        Composer startRestartGroup = composer.startRestartGroup(-242904311);
        ComposerKt.sourceInformation(startRestartGroup, "C(CallTypeSelectionUI)N(data,onPhoneSelected,onVideoSelected)195@8103L6,196@8161L10,192@7964L220,201@8279L601,199@8190L690:PhoneAppointment.kt#6orrra");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(callTypeData) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changedInstance(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= startRestartGroup.changedInstance(function02) ? 256 : 128;
        }
        if (startRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-242904311, i2, -1, "com.moneyfarm.sections.contacts.composables.CallTypeSelectionUI (PhoneAppointment.kt:189)");
            }
            if (callTypeData == null) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
                if (endRestartGroup != null) {
                    endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.contacts.composables.PhoneAppointmentKt$$ExternalSyntheticLambda14
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit CallTypeSelectionUI$lambda$11;
                            CallTypeSelectionUI$lambda$11 = PhoneAppointmentKt.CallTypeSelectionUI$lambda$11(PhoneAppointmentUiState.CallTypeData.this, function0, function02, i, (Composer) obj, ((Integer) obj2).intValue());
                            return CallTypeSelectionUI$lambda$11;
                        }
                    });
                    return;
                }
                return;
            }
            int i3 = i2;
            TextKt.m2626Text4IGK_g(callTypeData.getHeadingLabel(), PaddingKt.m1223paddingVpY3zN4$default(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 2, null), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getLabel().m12666getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getLabel2(), startRestartGroup, 0, 0, 65528);
            startRestartGroup = startRestartGroup;
            PaddingValues m1216PaddingValuesYgX7TsA$default = PaddingKt.m1216PaddingValuesYgX7TsA$default(Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 2, null);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1502792670, "CC(remember):PhoneAppointment.kt#9igjgp");
            boolean changedInstance = startRestartGroup.changedInstance(callTypeData) | ((i3 & b.p) == 32) | ((i3 & 896) == 256);
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                function03 = function0;
                function04 = function02;
                rememberedValue = new Function1() { // from class: com.moneyfarm.sections.contacts.composables.PhoneAppointmentKt$$ExternalSyntheticLambda15
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit CallTypeSelectionUI$lambda$21$lambda$20;
                        CallTypeSelectionUI$lambda$21$lambda$20 = PhoneAppointmentKt.CallTypeSelectionUI$lambda$21$lambda$20(PhoneAppointmentUiState.CallTypeData.this, function03, function04, (LazyListScope) obj);
                        return CallTypeSelectionUI$lambda$21$lambda$20;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            } else {
                function03 = function0;
                function04 = function02;
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            MfChipGroupKt.MfChipGroup(null, m1216PaddingValuesYgX7TsA$default, (Function1) rememberedValue, startRestartGroup, 0, 1);
            PhoneAppointmentUiState.AlertData alertData = callTypeData.getAlertData();
            if (alertData == null) {
                startRestartGroup.startReplaceGroup(658675676);
            } else {
                startRestartGroup.startReplaceGroup(658675677);
                ComposerKt.sourceInformation(startRestartGroup, "*221@8929L251");
                AlertKt.Alert(alertData.getTitle(), alertData.getMessage(), PaddingKt.m1223paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 2, null), alertData.getStyle(), null, false, startRestartGroup, 0, 48);
            }
            startRestartGroup.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            function03 = function0;
            function04 = function02;
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup2 = startRestartGroup.endRestartGroup();
        if (endRestartGroup2 != null) {
            endRestartGroup2.updateScope(new Function2() { // from class: com.moneyfarm.sections.contacts.composables.PhoneAppointmentKt$$ExternalSyntheticLambda16
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit CallTypeSelectionUI$lambda$23;
                    CallTypeSelectionUI$lambda$23 = PhoneAppointmentKt.CallTypeSelectionUI$lambda$23(PhoneAppointmentUiState.CallTypeData.this, function03, function04, i, (Composer) obj, ((Integer) obj2).intValue());
                    return CallTypeSelectionUI$lambda$23;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CallTypeSelectionUI$lambda$21$lambda$20(final PhoneAppointmentUiState.CallTypeData callTypeData, final Function0 function0, final Function0 function02, LazyListScope MfChipGroup) {
        Intrinsics.checkNotNullParameter(MfChipGroup, "$this$MfChipGroup");
        LazyListScope.item$default(MfChipGroup, null, null, ComposableLambdaKt.composableLambdaInstance(1931857777, true, new Function3() { // from class: com.moneyfarm.sections.contacts.composables.PhoneAppointmentKt$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                Unit CallTypeSelectionUI$lambda$21$lambda$20$lambda$15;
                CallTypeSelectionUI$lambda$21$lambda$20$lambda$15 = PhoneAppointmentKt.CallTypeSelectionUI$lambda$21$lambda$20$lambda$15(PhoneAppointmentUiState.CallTypeData.this, function0, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                return CallTypeSelectionUI$lambda$21$lambda$20$lambda$15;
            }
        }), 3, null);
        LazyListScope.item$default(MfChipGroup, null, null, ComposableLambdaKt.composableLambdaInstance(-1711877912, true, new Function3() { // from class: com.moneyfarm.sections.contacts.composables.PhoneAppointmentKt$$ExternalSyntheticLambda13
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                Unit CallTypeSelectionUI$lambda$21$lambda$20$lambda$19;
                CallTypeSelectionUI$lambda$21$lambda$20$lambda$19 = PhoneAppointmentKt.CallTypeSelectionUI$lambda$21$lambda$20$lambda$19(PhoneAppointmentUiState.CallTypeData.this, function02, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                return CallTypeSelectionUI$lambda$21$lambda$20$lambda$19;
            }
        }), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CallTypeSelectionUI$lambda$21$lambda$20$lambda$15(final PhoneAppointmentUiState.CallTypeData callTypeData, final Function0 function0, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C205@8410L53,207@8532L21,203@8308L259:PhoneAppointment.kt#6orrra");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1931857777, i, -1, "com.moneyfarm.sections.contacts.composables.CallTypeSelectionUI.<anonymous>.<anonymous>.<anonymous> (PhoneAppointment.kt:203)");
            }
            boolean z = callTypeData.getSelectedType() == CallType.Phone;
            String phoneLabel = callTypeData.getPhoneLabel();
            ComposableLambda rememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(1290859183, true, new Function3() { // from class: com.moneyfarm.sections.contacts.composables.PhoneAppointmentKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit CallTypeSelectionUI$lambda$21$lambda$20$lambda$15$lambda$12;
                    CallTypeSelectionUI$lambda$21$lambda$20$lambda$15$lambda$12 = PhoneAppointmentKt.CallTypeSelectionUI$lambda$21$lambda$20$lambda$15$lambda$12(PhoneAppointmentUiState.CallTypeData.this, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return CallTypeSelectionUI$lambda$21$lambda$20$lambda$15$lambda$12;
                }
            }, composer, 54);
            ComposerKt.sourceInformationMarkerStart(composer, 1089459462, "CC(remember):PhoneAppointment.kt#9igjgp");
            boolean changed = composer.changed(function0);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.contacts.composables.PhoneAppointmentKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit CallTypeSelectionUI$lambda$21$lambda$20$lambda$15$lambda$14$lambda$13;
                        CallTypeSelectionUI$lambda$21$lambda$20$lambda$15$lambda$14$lambda$13 = PhoneAppointmentKt.CallTypeSelectionUI$lambda$21$lambda$20$lambda$15$lambda$14$lambda$13(Function0.this);
                        return CallTypeSelectionUI$lambda$21$lambda$20$lambda$15$lambda$14$lambda$13;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            MfChipGroupKt.MfChip(z, phoneLabel, null, false, rememberComposableLambda, (Function0) rememberedValue, composer, 24576, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CallTypeSelectionUI$lambda$21$lambda$20$lambda$15$lambda$12(PhoneAppointmentUiState.CallTypeData callTypeData, RowScope MfChip, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(MfChip, "$this$MfChip");
        ComposerKt.sourceInformation(composer, "C205@8412L49:PhoneAppointment.kt#6orrra");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1290859183, i, -1, "com.moneyfarm.sections.contacts.composables.CallTypeSelectionUI.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PhoneAppointment.kt:205)");
            }
            UniconKt.m12227UniconfWhpE4E(callTypeData.getPhoneIcon(), null, null, 0L, false, 0, composer, 48, 60);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CallTypeSelectionUI$lambda$21$lambda$20$lambda$15$lambda$14$lambda$13(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CallTypeSelectionUI$lambda$21$lambda$20$lambda$19(final PhoneAppointmentUiState.CallTypeData callTypeData, final Function0 function0, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C213@8707L53,215@8829L21,211@8605L259:PhoneAppointment.kt#6orrra");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1711877912, i, -1, "com.moneyfarm.sections.contacts.composables.CallTypeSelectionUI.<anonymous>.<anonymous>.<anonymous> (PhoneAppointment.kt:211)");
            }
            boolean z = callTypeData.getSelectedType() == CallType.Video;
            String videoLabel = callTypeData.getVideoLabel();
            ComposableLambda rememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(763763878, true, new Function3() { // from class: com.moneyfarm.sections.contacts.composables.PhoneAppointmentKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit CallTypeSelectionUI$lambda$21$lambda$20$lambda$19$lambda$16;
                    CallTypeSelectionUI$lambda$21$lambda$20$lambda$19$lambda$16 = PhoneAppointmentKt.CallTypeSelectionUI$lambda$21$lambda$20$lambda$19$lambda$16(PhoneAppointmentUiState.CallTypeData.this, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return CallTypeSelectionUI$lambda$21$lambda$20$lambda$19$lambda$16;
                }
            }, composer, 54);
            ComposerKt.sourceInformationMarkerStart(composer, -142191427, "CC(remember):PhoneAppointment.kt#9igjgp");
            boolean changed = composer.changed(function0);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.contacts.composables.PhoneAppointmentKt$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit CallTypeSelectionUI$lambda$21$lambda$20$lambda$19$lambda$18$lambda$17;
                        CallTypeSelectionUI$lambda$21$lambda$20$lambda$19$lambda$18$lambda$17 = PhoneAppointmentKt.CallTypeSelectionUI$lambda$21$lambda$20$lambda$19$lambda$18$lambda$17(Function0.this);
                        return CallTypeSelectionUI$lambda$21$lambda$20$lambda$19$lambda$18$lambda$17;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            MfChipGroupKt.MfChip(z, videoLabel, null, false, rememberComposableLambda, (Function0) rememberedValue, composer, 24576, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CallTypeSelectionUI$lambda$21$lambda$20$lambda$19$lambda$16(PhoneAppointmentUiState.CallTypeData callTypeData, RowScope MfChip, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(MfChip, "$this$MfChip");
        ComposerKt.sourceInformation(composer, "C213@8709L49:PhoneAppointment.kt#6orrra");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(763763878, i, -1, "com.moneyfarm.sections.contacts.composables.CallTypeSelectionUI.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PhoneAppointment.kt:213)");
            }
            UniconKt.m12227UniconfWhpE4E(callTypeData.getVideoIcon(), null, null, 0L, false, 0, composer, 48, 60);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CallTypeSelectionUI$lambda$21$lambda$20$lambda$19$lambda$18$lambda$17(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* renamed from: PhoneNumberUI-aoAMqTM, reason: not valid java name */
    private static final void m18517PhoneNumberUIaoAMqTM(final String str, final String str2, final String str3, final Function1<? super PhoneData, Unit> function1, final String str4, final float f, Composer composer, final int i) {
        int i2;
        String str5;
        String str6;
        Function1<? super PhoneData, Unit> function12;
        String str7;
        float f2;
        Composer composer2;
        Composer startRestartGroup = composer.startRestartGroup(1538801989);
        ComposerKt.sourceInformation(startRestartGroup, "C(PhoneNumberUI)N(phoneNumberLabel,phoneNumberPrefix,phoneNumber,onPhoneNumberInputChanged,phoneNumberPlaceholder,extraPaddingTop:c#ui.unit.Dp)246@9631L6,247@9689L10,241@9436L276,250@9718L305:PhoneAppointment.kt#6orrra");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            str5 = str2;
            i2 |= startRestartGroup.changed(str5) ? 32 : 16;
        } else {
            str5 = str2;
        }
        if ((i & 384) == 0) {
            str6 = str3;
            i2 |= startRestartGroup.changed(str6) ? 256 : 128;
        } else {
            str6 = str3;
        }
        if ((i & 3072) == 0) {
            function12 = function1;
            i2 |= startRestartGroup.changedInstance(function12) ? 2048 : 1024;
        } else {
            function12 = function1;
        }
        if ((i & 24576) == 0) {
            str7 = str4;
            i2 |= startRestartGroup.changed(str7) ? 16384 : 8192;
        } else {
            str7 = str4;
        }
        if ((196608 & i) == 0) {
            f2 = f;
            i2 |= startRestartGroup.changed(f2) ? 131072 : 65536;
        } else {
            f2 = f;
        }
        if (!startRestartGroup.shouldExecute((74899 & i2) != 74898, i2 & 1)) {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1538801989, i2, -1, "com.moneyfarm.sections.contacts.composables.PhoneNumberUI (PhoneAppointment.kt:240)");
            }
            composer2 = startRestartGroup;
            int i3 = i2;
            TextKt.m2626Text4IGK_g(str, PaddingKt.m1225paddingqDBjuR0$default(PaddingKt.m1223paddingVpY3zN4$default(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 2, null), 0.0f, f2, 0.0f, 0.0f, 13, null), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getLabel().m12666getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getLabel2(), composer2, i2 & 14, 0, 65528);
            InputPhoneKt.InputPhone(str5, str6, function12, PaddingKt.m1223paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 2, null), str7, composer2, ((i3 >> 3) & 1022) | (i3 & 57344), 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.contacts.composables.PhoneAppointmentKt$$ExternalSyntheticLambda26
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PhoneNumberUI_aoAMqTM$lambda$24;
                    PhoneNumberUI_aoAMqTM$lambda$24 = PhoneAppointmentKt.PhoneNumberUI_aoAMqTM$lambda$24(str, str2, str3, function1, str4, f, i, (Composer) obj, ((Integer) obj2).intValue());
                    return PhoneNumberUI_aoAMqTM$lambda$24;
                }
            });
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x005a, code lost:
    
        if ((r13 & 2) != 0) goto L36;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void Preview(final PhoneAppointmentUiState state, final BookAppointmentData bookAppointmentData, Composer composer, final int i, final int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(state, "state");
        Composer startRestartGroup = composer.startRestartGroup(-936380141);
        ComposerKt.sourceInformation(startRestartGroup, "C(Preview)N(state,bookAppointmentData)264@10209L561,264@10194L576:PhoneAppointment.kt#6orrra");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changedInstance(state) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= ((i2 & 2) == 0 && startRestartGroup.changedInstance(bookAppointmentData)) ? 32 : 16;
        }
        if (startRestartGroup.shouldExecute((i3 & 19) != 18, i3 & 1)) {
            startRestartGroup.startDefaults();
            if ((i & 1) == 0 || startRestartGroup.getDefaultsInvalid()) {
                if ((i2 & 2) != 0) {
                    bookAppointmentData = BookAppointmentKt.getBookAppointmentPreviewData();
                    i3 &= -113;
                }
                startRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-936380141, i3, -1, "com.moneyfarm.sections.contacts.composables.Preview (PhoneAppointment.kt:262)");
                }
                I18n i18n = I18n.INSTANCE;
                Locale UK = Locale.UK;
                Intrinsics.checkNotNullExpressionValue(UK, "UK");
                i18n.init(UK);
                MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(63482135, true, new Function2() { // from class: com.moneyfarm.sections.contacts.composables.PhoneAppointmentKt$$ExternalSyntheticLambda19
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit Preview$lambda$38;
                        Preview$lambda$38 = PhoneAppointmentKt.Preview$lambda$38(PhoneAppointmentUiState.this, bookAppointmentData, (Composer) obj, ((Integer) obj2).intValue());
                        return Preview$lambda$38;
                    }
                }, startRestartGroup, 54), startRestartGroup, 24576, 15);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                startRestartGroup.skipToGroupEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.contacts.composables.PhoneAppointmentKt$$ExternalSyntheticLambda20
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Preview$lambda$39;
                    Preview$lambda$39 = PhoneAppointmentKt.Preview$lambda$39(PhoneAppointmentUiState.this, bookAppointmentData, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return Preview$lambda$39;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview$lambda$38(final PhoneAppointmentUiState phoneAppointmentUiState, final BookAppointmentData bookAppointmentData, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C265@10227L537,265@10219L545:PhoneAppointment.kt#6orrra");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(63482135, i, -1, "com.moneyfarm.sections.contacts.composables.Preview.<anonymous> (PhoneAppointment.kt:265)");
            }
            SurfaceKt.m2553SurfaceFjzlyU(null, null, 0L, 0L, null, 0.0f, ComposableLambdaKt.rememberComposableLambda(243967827, true, new Function2() { // from class: com.moneyfarm.sections.contacts.composables.PhoneAppointmentKt$$ExternalSyntheticLambda22
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Preview$lambda$38$lambda$37;
                    Preview$lambda$38$lambda$37 = PhoneAppointmentKt.Preview$lambda$38$lambda$37(PhoneAppointmentUiState.this, bookAppointmentData, (Composer) obj, ((Integer) obj2).intValue());
                    return Preview$lambda$38$lambda$37;
                }
            }, composer, 54), composer, 1572864, 63);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview$lambda$38$lambda$37(PhoneAppointmentUiState phoneAppointmentUiState, BookAppointmentData bookAppointmentData, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C269@10385L2,270@10435L2,271@10473L2,272@10511L2,273@10544L2,277@10738L2,266@10241L513:PhoneAppointment.kt#6orrra");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(243967827, i, -1, "com.moneyfarm.sections.contacts.composables.Preview.<anonymous>.<anonymous> (PhoneAppointment.kt:266)");
            }
            Modifier fillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composer, -1770114475, "CC(remember):PhoneAppointment.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.contacts.composables.PhoneAppointmentKt$$ExternalSyntheticLambda27
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            Function0 function0 = (Function0) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -1770112875, "CC(remember):PhoneAppointment.kt#9igjgp");
            Object rememberedValue2 = composer.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.contacts.composables.PhoneAppointmentKt$$ExternalSyntheticLambda28
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            Function0 function02 = (Function0) rememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -1770111659, "CC(remember):PhoneAppointment.kt#9igjgp");
            Object rememberedValue3 = composer.rememberedValue();
            if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function0() { // from class: com.moneyfarm.sections.contacts.composables.PhoneAppointmentKt$$ExternalSyntheticLambda29
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue3);
            }
            Function0 function03 = (Function0) rememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -1770110443, "CC(remember):PhoneAppointment.kt#9igjgp");
            Object rememberedValue4 = composer.rememberedValue();
            if (rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = new Function0() { // from class: com.moneyfarm.sections.contacts.composables.PhoneAppointmentKt$$ExternalSyntheticLambda30
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue4);
            }
            Function0 function04 = (Function0) rememberedValue4;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -1770109387, "CC(remember):PhoneAppointment.kt#9igjgp");
            Object rememberedValue5 = composer.rememberedValue();
            if (rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                rememberedValue5 = new Function0() { // from class: com.moneyfarm.sections.contacts.composables.PhoneAppointmentKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue5);
            }
            Function0 function05 = (Function0) rememberedValue5;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -1770103179, "CC(remember):PhoneAppointment.kt#9igjgp");
            Object rememberedValue6 = composer.rememberedValue();
            if (rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                rememberedValue6 = new Function1() { // from class: com.moneyfarm.sections.contacts.composables.PhoneAppointmentKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit Preview$lambda$38$lambda$37$lambda$36$lambda$35;
                        Preview$lambda$38$lambda$37$lambda$36$lambda$35 = PhoneAppointmentKt.Preview$lambda$38$lambda$37$lambda$36$lambda$35((PhoneData) obj);
                        return Preview$lambda$38$lambda$37$lambda$36$lambda$35;
                    }
                };
                composer.updateRememberedValue(rememberedValue6);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            PhoneAppointment(phoneAppointmentUiState, function0, function02, function03, function04, function05, bookAppointmentData, "+39", "3481234567", (Function1) rememberedValue6, null, fillMaxSize$default, composer, 918777264, 48, 1024);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview$lambda$38$lambda$37$lambda$36$lambda$35(PhoneData it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    static /* synthetic */ PhoneAppointmentUiState mockState$default(PhoneAppointmentUiState.AppointmentTypeData appointmentTypeData, CallType callType, int i, Object obj) {
        if ((i & 1) != 0) {
            appointmentTypeData = null;
        }
        return mockState(appointmentTypeData, callType);
    }

    private static final PhoneAppointmentUiState mockState(PhoneAppointmentUiState.AppointmentTypeData appointmentTypeData, CallType callType) {
        PhoneAppointmentUiState.CallTypeData callTypeData;
        if (callType != null) {
            callTypeData = new PhoneAppointmentUiState.CallTypeData("Type of call", HugeIcons.INSTANCE.getIcon("call-02"), "Phone call", HugeIcons.INSTANCE.getIcon("video-01"), "Video call", callType, callType == CallType.Video ? new PhoneAppointmentUiState.AlertData(null, "You will receive an in-app video call. You won’t have to download any third party software. In case of connection issues we will contact you by phone.", AlertStyle.Info.INSTANCE, 1, null) : null);
        } else {
            callTypeData = null;
        }
        return new PhoneAppointmentUiState(appointmentTypeData, callTypeData, CollectionsKt.listOf((Object[]) new String[]{"https://cdn-test.moneyfarm.com/static/advisors/avatar-male-1-xl.png", "https://cdn-test.moneyfarm.com/static/advisors/avatar-female-1-xl.png", "https://cdn-test.moneyfarm.com/static/advisors/avatar-male-2-xl.png"}), "Phone number", new CtaData("Confirm", ButtonSimpleStyle.Primary.INSTANCE, true), false, false);
    }

    public static final PhoneAppointmentUiState phoneSelectedState() {
        return mockState$default(null, CallType.Phone, 1, null);
    }

    public static final void PhoneSelectedPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-127524548);
        ComposerKt.sourceInformation(startRestartGroup, "C(PhoneSelectedPreview)323@12352L37:PhoneAppointment.kt#6orrra");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-127524548, i, -1, "com.moneyfarm.sections.contacts.composables.PhoneSelectedPreview (PhoneAppointment.kt:322)");
            }
            Preview(phoneSelectedState(), null, startRestartGroup, 0, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.contacts.composables.PhoneAppointmentKt$$ExternalSyntheticLambda24
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PhoneSelectedPreview$lambda$42;
                    PhoneSelectedPreview$lambda$42 = PhoneAppointmentKt.PhoneSelectedPreview$lambda$42(i, (Composer) obj, ((Integer) obj2).intValue());
                    return PhoneSelectedPreview$lambda$42;
                }
            });
        }
    }

    public static final PhoneAppointmentUiState videoSelectedState() {
        return mockState$default(null, CallType.Video, 1, null);
    }

    public static final void VideoSelectedPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(423754633);
        ComposerKt.sourceInformation(startRestartGroup, "C(VideoSelectedPreview)335@12643L37:PhoneAppointment.kt#6orrra");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(423754633, i, -1, "com.moneyfarm.sections.contacts.composables.VideoSelectedPreview (PhoneAppointment.kt:334)");
            }
            Preview(videoSelectedState(), null, startRestartGroup, 0, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.contacts.composables.PhoneAppointmentKt$$ExternalSyntheticLambda18
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit VideoSelectedPreview$lambda$43;
                    VideoSelectedPreview$lambda$43 = PhoneAppointmentKt.VideoSelectedPreview$lambda$43(i, (Composer) obj, ((Integer) obj2).intValue());
                    return VideoSelectedPreview$lambda$43;
                }
            });
        }
    }

    public static final PhoneAppointmentUiState typeSelectorHiddenState() {
        return mockState$default(null, null, 1, null);
    }

    public static final void TypeSelectorHiddenPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(2143762930);
        ComposerKt.sourceInformation(startRestartGroup, "C(TypeSelectorHiddenPreview)347@12934L42:PhoneAppointment.kt#6orrra");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2143762930, i, -1, "com.moneyfarm.sections.contacts.composables.TypeSelectorHiddenPreview (PhoneAppointment.kt:346)");
            }
            Preview(typeSelectorHiddenState(), null, startRestartGroup, 0, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.contacts.composables.PhoneAppointmentKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit TypeSelectorHiddenPreview$lambda$44;
                    TypeSelectorHiddenPreview$lambda$44 = PhoneAppointmentKt.TypeSelectorHiddenPreview$lambda$44(i, (Composer) obj, ((Integer) obj2).intValue());
                    return TypeSelectorHiddenPreview$lambda$44;
                }
            });
        }
    }

    public static final PhoneAppointmentUiState noDaySelectedState() {
        return mockState$default(null, null, 1, null);
    }

    public static final void NoDaySelectedPreview(Composer composer, final int i) {
        BookAppointmentData copy;
        Composer startRestartGroup = composer.startRestartGroup(-396564183);
        ComposerKt.sourceInformation(startRestartGroup, "C(NoDaySelectedPreview)359@13220L232:PhoneAppointment.kt#6orrra");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-396564183, i, -1, "com.moneyfarm.sections.contacts.composables.NoDaySelectedPreview (PhoneAppointment.kt:358)");
            }
            PhoneAppointmentUiState noDaySelectedState = noDaySelectedState();
            copy = r4.copy((r29 & 1) != 0 ? r4.title : null, (r29 & 2) != 0 ? r4.prevWeekLabel : null, (r29 & 4) != 0 ? r4.nextWeekLabel : null, (r29 & 8) != 0 ? r4.slotsLabel : "Select a date", (r29 & 16) != 0 ? r4.slotsEnabled : false, (r29 & 32) != 0 ? r4.weekEntry : null, (r29 & 64) != 0 ? r4.selectedDay : null, (r29 & 128) != 0 ? r4.getMonth : null, (r29 & 256) != 0 ? r4.getDate : null, (r29 & 512) != 0 ? r4.getSlots : null, (r29 & 1024) != 0 ? r4.onDaySelected : null, (r29 & 2048) != 0 ? r4.onPrevWeek : null, (r29 & 4096) != 0 ? r4.onNextWeek : null, (r29 & 8192) != 0 ? BookAppointmentKt.getBookAppointmentPreviewData().onSlotsClick : null);
            Preview(noDaySelectedState, copy, startRestartGroup, 0, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.contacts.composables.PhoneAppointmentKt$$ExternalSyntheticLambda17
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit NoDaySelectedPreview$lambda$45;
                    NoDaySelectedPreview$lambda$45 = PhoneAppointmentKt.NoDaySelectedPreview$lambda$45(i, (Composer) obj, ((Integer) obj2).intValue());
                    return NoDaySelectedPreview$lambda$45;
                }
            });
        }
    }

    public static final PhoneAppointmentUiState noPrevWeekState() {
        return mockState$default(null, CallType.Phone, 1, null);
    }

    public static final void NoPrevWeekPreview(Composer composer, final int i) {
        BookAppointmentData copy;
        Composer startRestartGroup = composer.startRestartGroup(-662285417);
        ComposerKt.sourceInformation(startRestartGroup, "C(NoPrevWeekPreview)378@13700L263:PhoneAppointment.kt#6orrra");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-662285417, i, -1, "com.moneyfarm.sections.contacts.composables.NoPrevWeekPreview (PhoneAppointment.kt:377)");
            }
            PhoneAppointmentUiState noPrevWeekState = noPrevWeekState();
            copy = r4.copy((r29 & 1) != 0 ? r4.title : null, (r29 & 2) != 0 ? r4.prevWeekLabel : null, (r29 & 4) != 0 ? r4.nextWeekLabel : null, (r29 & 8) != 0 ? r4.slotsLabel : "Select a date", (r29 & 16) != 0 ? r4.slotsEnabled : false, (r29 & 32) != 0 ? r4.weekEntry : null, (r29 & 64) != 0 ? r4.selectedDay : null, (r29 & 128) != 0 ? r4.getMonth : null, (r29 & 256) != 0 ? r4.getDate : null, (r29 & 512) != 0 ? r4.getSlots : null, (r29 & 1024) != 0 ? r4.onDaySelected : null, (r29 & 2048) != 0 ? r4.onPrevWeek : null, (r29 & 4096) != 0 ? r4.onNextWeek : null, (r29 & 8192) != 0 ? BookAppointmentKt.getBookAppointmentPreviewData().onSlotsClick : null);
            Preview(noPrevWeekState, copy, startRestartGroup, 0, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.contacts.composables.PhoneAppointmentKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit NoPrevWeekPreview$lambda$46;
                    NoPrevWeekPreview$lambda$46 = PhoneAppointmentKt.NoPrevWeekPreview$lambda$46(i, (Composer) obj, ((Integer) obj2).intValue());
                    return NoPrevWeekPreview$lambda$46;
                }
            });
        }
    }

    public static final PhoneAppointmentUiState withImmediateCallbackNotSelectedState() {
        return mockState(new PhoneAppointmentUiState.AppointmentTypeData("Call me back now", "Book a call", "We will call you in 15 minutes", PhoneAppointmentUiState.AppointmentType.BookAppointment), CallType.Phone);
    }

    public static final void WithImmediateCallbackNotSelectedPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(1604494445);
        ComposerKt.sourceInformation(startRestartGroup, "C(WithImmediateCallbackNotSelectedPreview)404@14579L70:PhoneAppointment.kt#6orrra");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1604494445, i, -1, "com.moneyfarm.sections.contacts.composables.WithImmediateCallbackNotSelectedPreview (PhoneAppointment.kt:403)");
            }
            Preview(withImmediateCallbackNotSelectedState(), null, startRestartGroup, 0, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.contacts.composables.PhoneAppointmentKt$$ExternalSyntheticLambda25
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit WithImmediateCallbackNotSelectedPreview$lambda$47;
                    WithImmediateCallbackNotSelectedPreview$lambda$47 = PhoneAppointmentKt.WithImmediateCallbackNotSelectedPreview$lambda$47(i, (Composer) obj, ((Integer) obj2).intValue());
                    return WithImmediateCallbackNotSelectedPreview$lambda$47;
                }
            });
        }
    }

    public static final PhoneAppointmentUiState withImmediateCallbackSelectedState() {
        return mockState(new PhoneAppointmentUiState.AppointmentTypeData("Call me back now", "Book a call", "We will call you in 15 minutes", PhoneAppointmentUiState.AppointmentType.ImmediateCallback), CallType.Phone);
    }

    public static final void WithImmediateCallbackSelectedPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-466825410);
        ComposerKt.sourceInformation(startRestartGroup, "C(WithImmediateCallbackSelectedPreview)424@15261L67:PhoneAppointment.kt#6orrra");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-466825410, i, -1, "com.moneyfarm.sections.contacts.composables.WithImmediateCallbackSelectedPreview (PhoneAppointment.kt:423)");
            }
            Preview(withImmediateCallbackSelectedState(), null, startRestartGroup, 0, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.contacts.composables.PhoneAppointmentKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit WithImmediateCallbackSelectedPreview$lambda$48;
                    WithImmediateCallbackSelectedPreview$lambda$48 = PhoneAppointmentKt.WithImmediateCallbackSelectedPreview$lambda$48(i, (Composer) obj, ((Integer) obj2).intValue());
                    return WithImmediateCallbackSelectedPreview$lambda$48;
                }
            });
        }
    }
}
