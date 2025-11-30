package com.moneyfarm.sections.contacts;

import android.net.Uri;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.SurfaceKt;
import androidx.compose.material.TextKt;
import androidx.compose.material.pullrefresh.PullRefreshIndicatorKt;
import androidx.compose.material.pullrefresh.PullRefreshState;
import androidx.compose.material.pullrefresh.PullRefreshStateKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.AlphaKt;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.OnGloballyPositionedModifierKt;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.profileinstaller.ProfileVerifier;
import com.moneyfarm.domain.entities.appointment.AppointmentCommons;
import com.moneyfarm.domain.entities.appointment.AppointmentEntity;
import com.moneyfarm.ds.IconInterface;
import com.moneyfarm.ds.components.models.Illustration;
import com.moneyfarm.ds.composables.ActionCardKt;
import com.moneyfarm.ds.composables.AlertCta;
import com.moneyfarm.ds.composables.AlertKt;
import com.moneyfarm.ds.composables.AlertStyle;
import com.moneyfarm.ds.composables.AvatarKt;
import com.moneyfarm.ds.composables.MfShimmerKt;
import com.moneyfarm.ds.composables.PreviewUtilsKt;
import com.moneyfarm.ds.composables.SpacersKt;
import com.moneyfarm.ds.composables.models.ActionCardImage;
import com.moneyfarm.ds.composables.models.ActionCardInteraction;
import com.moneyfarm.ds.composables.models.ActionCardTitle;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.sections.contacts.ContactUsViewModel;
import com.moneyfarm.sections.contacts.UiState;
import com.moneyfarm.sections.contacts.composables.AppointmentRecapCardKt;
import com.moneyfarm.sections.contacts.composables.FaqCardKt;
import com.moneyfarm.sections.contacts.models.AppointmentRecapCardUiState;
import com.moneyfarm.sections.contacts.models.CallType;
import com.moneyfarm.sections.contacts.phoneAppointment.PhoneAppointmentUtilsKt;
import com.moneyfarm.sections.portfolio.assetTransfer.AssetTransferViewModel;
import com.onfido.android.sdk.capture.component.active.video.capture.presentation.capture.camera.facedetector.FaceDetectorAvcMLKit;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ContactUsContent.kt */
@Metadata(d1 = {"\u0000N\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\u001aG\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00052\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\tH\u0007¢\u0006\u0002\u0010\n\u001ai\u0010\u000b\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\r2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0018\u001a\u00020\u0019H\u0003¢\u0006\u0002\u0010\u001a\u001a\r\u0010\u001b\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\u001c\u001a\r\u0010\u001d\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\u001c\u001a\r\u0010\u001e\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\u001c\u001a\r\u0010\u001f\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\u001c\u001a\r\u0010 \u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\u001c\u001a\r\u0010!\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\u001c\u001a\r\u0010\"\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\u001c\u001a\r\u0010#\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\u001c\u001a\r\u0010$\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\u001c¨\u0006%²\u0006\n\u0010&\u001a\u00020'X\u008a\u008e\u0002"}, d2 = {"ContactUsContent", "", "uiState", "Lcom/moneyfarm/sections/contacts/UiState;", "onAppointmentEdit", "Lkotlin/Function1;", "Lcom/moneyfarm/domain/entities/appointment/AppointmentEntity;", "onAppointmentCancel", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/moneyfarm/sections/contacts/UiState;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Preview", "state", "Lcom/moneyfarm/sections/contacts/UiState$State;", "avatarImageUrls", "", "", "title", "subTitle", "alert", "Lcom/moneyfarm/sections/contacts/UiState$Alert;", "withBookedAppointment", "", "isBottomSheet", "consultantPackageLevel", "Lcom/moneyfarm/sections/contacts/ContactUsViewModel$ConsultantPackageLevel;", "(Lcom/moneyfarm/sections/contacts/UiState$State;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/sections/contacts/UiState$Alert;ZZLcom/moneyfarm/sections/contacts/ContactUsViewModel$ConsultantPackageLevel;Landroidx/compose/runtime/Composer;II)V", "ContactUsErrorContent", "(Landroidx/compose/runtime/Composer;I)V", "ContactUsIdleContent", "ContactUsLoadingContent", "ContactUsSuccessContent", "ContactUsSuccessWithoutTitleContent", "ContactUsSuccessWithBookedAppointmentContent", "ContactUsSuccessWithAlertContent", "ContactUsPrivateConsultant", "ContactUsConsultantBottomSheet", "app_playStoreRelease", "height", "Landroidx/compose/ui/unit/Dp;"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ContactUsContentKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ContactUsConsultantBottomSheet$lambda$55(int i, Composer composer, int i2) {
        ContactUsConsultantBottomSheet(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ContactUsContent$lambda$28(UiState uiState, Function1 function1, Function1 function12, Modifier modifier, int i, int i2, Composer composer, int i3) {
        ContactUsContent(uiState, function1, function12, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ContactUsErrorContent$lambda$47(int i, Composer composer, int i2) {
        ContactUsErrorContent(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ContactUsIdleContent$lambda$48(int i, Composer composer, int i2) {
        ContactUsIdleContent(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ContactUsLoadingContent$lambda$49(int i, Composer composer, int i2) {
        ContactUsLoadingContent(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ContactUsPrivateConsultant$lambda$54(int i, Composer composer, int i2) {
        ContactUsPrivateConsultant(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ContactUsSuccessContent$lambda$50(int i, Composer composer, int i2) {
        ContactUsSuccessContent(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ContactUsSuccessWithAlertContent$lambda$53(int i, Composer composer, int i2) {
        ContactUsSuccessWithAlertContent(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ContactUsSuccessWithBookedAppointmentContent$lambda$52(int i, Composer composer, int i2) {
        ContactUsSuccessWithBookedAppointmentContent(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ContactUsSuccessWithoutTitleContent$lambda$51(int i, Composer composer, int i2) {
        ContactUsSuccessWithoutTitleContent(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview$lambda$46(UiState.State state, List list, String str, String str2, UiState.Alert alert, boolean z, boolean z2, ContactUsViewModel.ConsultantPackageLevel consultantPackageLevel, int i, int i2, Composer composer, int i3) {
        Preview(state, list, str, str2, alert, z, z2, consultantPackageLevel, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0076  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void ContactUsContent(final UiState uiState, final Function1<? super AppointmentEntity, Unit> onAppointmentEdit, final Function1<? super AppointmentEntity, Unit> onAppointmentCancel, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        final Modifier.Companion companion;
        ScopeUpdateScope endRestartGroup;
        Intrinsics.checkNotNullParameter(uiState, "uiState");
        Intrinsics.checkNotNullParameter(onAppointmentEdit, "onAppointmentEdit");
        Intrinsics.checkNotNullParameter(onAppointmentCancel, "onAppointmentCancel");
        Composer startRestartGroup = composer.startRestartGroup(539991226);
        ComposerKt.sourceInformation(startRestartGroup, "C(ContactUsContent)N(uiState,onAppointmentEdit,onAppointmentCancel,modifier)75@3352L5490,75@3337L5505:ContactUsContent.kt#9rlwb6");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changedInstance(uiState) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changedInstance(onAppointmentEdit) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= startRestartGroup.changedInstance(onAppointmentCancel) ? 256 : 128;
        }
        int i4 = i2 & 8;
        if (i4 != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            modifier2 = modifier;
            i3 |= startRestartGroup.changed(modifier2) ? 2048 : 1024;
            if (startRestartGroup.shouldExecute((i3 & 1171) == 1170, i3 & 1)) {
                startRestartGroup.skipToGroupEnd();
                companion = modifier2;
            } else {
                companion = i4 != 0 ? Modifier.INSTANCE : modifier2;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(539991226, i3, -1, "com.moneyfarm.sections.contacts.ContactUsContent (ContactUsContent.kt:75)");
                }
                MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(-161496642, true, new Function2() { // from class: com.moneyfarm.sections.contacts.ContactUsContentKt$$ExternalSyntheticLambda16
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit ContactUsContent$lambda$27;
                        ContactUsContent$lambda$27 = ContactUsContentKt.ContactUsContent$lambda$27(Modifier.this, uiState, onAppointmentEdit, onAppointmentCancel, (Composer) obj, ((Integer) obj2).intValue());
                        return ContactUsContent$lambda$27;
                    }
                }, startRestartGroup, 54), startRestartGroup, 24576, 15);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.contacts.ContactUsContentKt$$ExternalSyntheticLambda17
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit ContactUsContent$lambda$28;
                        ContactUsContent$lambda$28 = ContactUsContentKt.ContactUsContent$lambda$28(UiState.this, onAppointmentEdit, onAppointmentCancel, companion, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        return ContactUsContent$lambda$28;
                    }
                });
                return;
            }
            return;
        }
        modifier2 = modifier;
        if (startRestartGroup.shouldExecute((i3 & 1171) == 1170, i3 & 1)) {
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0339  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x02ab  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0393  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0771  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x03a0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Unit ContactUsContent$lambda$27(Modifier modifier, UiState uiState, Function1 function1, Function1 function12, Composer composer, int i) {
        String str;
        int i2;
        String str2;
        String str3;
        String str4;
        String str5;
        int i3;
        String title;
        String subTitle;
        UiState.Alert alert;
        int i4;
        UiState.State state;
        Composer composer2 = composer;
        ComposerKt.sourceInformation(composer2, "C76@3358L5482:ContactUsContent.kt#9rlwb6");
        if (!composer2.shouldExecute((i & 3) != 2, i & 1)) {
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-161496642, i, -1, "com.moneyfarm.sections.contacts.ContactUsContent.<anonymous> (ContactUsContent.kt:76)");
            }
            Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
            ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally, composer2, 48);
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer2, modifier);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer2.startReusableNode();
            if (composer2.getInserting()) {
                composer2.createNode(constructor);
            } else {
                composer2.useNode();
            }
            Composer m5397constructorimpl = Updater.m5397constructorimpl(composer2);
            Updater.m5404setimpl(m5397constructorimpl, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
            }
            Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer2, 1568963099, "C93@4047L117:ContactUsContent.kt#9rlwb6");
            if (!uiState.isBottomSheet()) {
                str = "C89@4557L9:Column.kt#2w3rfo";
                i2 = 0;
                str2 = "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo";
                str3 = "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh";
                str4 = "";
                str5 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                i3 = 1565353582;
            } else if (uiState.getConsultantPackageLevel() != ContactUsViewModel.ConsultantPackageLevel.Private || !(uiState.getConsultant() instanceof ContactUsViewModel.Consultant.Assigned)) {
                composer2.startReplaceGroup(-780671466);
                ComposerKt.sourceInformation(composer2, "");
                String title2 = uiState.getTitle();
                if (title2 != null) {
                    composer2.startReplaceGroup(1569015891);
                    ComposerKt.sourceInformation(composer2, "*85@3835L10,86@3893L6,82@3711L275,89@4003L10");
                    str2 = "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo";
                    str3 = "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh";
                    str4 = "";
                    str = "C89@4557L9:Column.kt#2w3rfo";
                    str5 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                    TextKt.m2626Text4IGK_g(title2, (Modifier) Modifier.INSTANCE, MoneyfarmTheme.INSTANCE.getColors(composer2, MoneyfarmTheme.$stable).getText().getLabel().m12666getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m8697boximpl(TextAlign.INSTANCE.m8704getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer2, MoneyfarmTheme.$stable).getH5(), composer, 48, 0, 65016);
                    composer2 = composer;
                    i2 = 0;
                    SpacersKt.Spacer16(composer2, 0);
                    Unit unit = Unit.INSTANCE;
                    composer2.endReplaceGroup();
                    Unit unit2 = Unit.INSTANCE;
                } else {
                    composer2.startReplaceGroup(1569015890);
                    composer2.endReplaceGroup();
                    str = "C89@4557L9:Column.kt#2w3rfo";
                    i2 = 0;
                    str2 = "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo";
                    str3 = "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh";
                    str4 = "";
                    str5 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                }
                composer2.endReplaceGroup();
                i3 = 1565353582;
                AvatarKt.AvatarGroup(uiState.getAvatarImageUrls(), SizeKt.m1259height3ABfNKs(Modifier.INSTANCE, Dp.m8848constructorimpl(80)), composer2, 48, i2);
                if (uiState.isBottomSheet() || (uiState.getConsultantPackageLevel() == ContactUsViewModel.ConsultantPackageLevel.Private && (uiState.getConsultant() instanceof ContactUsViewModel.Consultant.Assigned))) {
                    composer2.startReplaceGroup(-780648933);
                    ComposerKt.sourceInformation(composer2, str4);
                    title = uiState.getTitle();
                    if (title != null) {
                        composer2.startReplaceGroup(1569714413);
                        composer2.endReplaceGroup();
                    } else {
                        composer2.startReplaceGroup(1569714414);
                        ComposerKt.sourceInformation(composer2, "*103@4571L10,104@4629L6,100@4415L307");
                        TextKt.m2626Text4IGK_g(title, PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 0.0f, 13, null), MoneyfarmTheme.INSTANCE.getColors(composer2, MoneyfarmTheme.$stable).getText().getLabel().m12666getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m8697boximpl(TextAlign.INSTANCE.m8704getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer2, MoneyfarmTheme.$stable).getH5(), composer, 0, 0, 65016);
                        composer2 = composer;
                        Unit unit3 = Unit.INSTANCE;
                        composer2.endReplaceGroup();
                        Unit unit4 = Unit.INSTANCE;
                    }
                } else {
                    composer2.startReplaceGroup(i3);
                }
                composer2.endReplaceGroup();
                subTitle = uiState.getSubTitle();
                if (subTitle != null) {
                    composer2.startReplaceGroup(1570100363);
                    composer2.endReplaceGroup();
                } else {
                    composer2.startReplaceGroup(1570100364);
                    ComposerKt.sourceInformation(composer2, "*114@4946L10,115@5003L6,111@4801L285");
                    TextKt.m2626Text4IGK_g(subTitle, PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM(), 0.0f, 0.0f, 13, null), MoneyfarmTheme.INSTANCE.getColors(composer2, MoneyfarmTheme.$stable).getText().getLabel().m12661getLight0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m8697boximpl(TextAlign.INSTANCE.m8704getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer2, MoneyfarmTheme.$stable).getBody1(), composer, 0, 0, 65016);
                    composer2 = composer;
                    Unit unit5 = Unit.INSTANCE;
                    composer2.endReplaceGroup();
                    Unit unit6 = Unit.INSTANCE;
                }
                alert = uiState.getAlert();
                if (alert != null) {
                    composer2.startReplaceGroup(1570444835);
                    composer2.endReplaceGroup();
                    i4 = 1;
                } else {
                    composer2.startReplaceGroup(1570444836);
                    ComposerKt.sourceInformation(composer2, "*121@5148L293");
                    i4 = 1;
                    AlertKt.Alert(alert.getTitle(), alert.getMessage(), PaddingKt.m1225paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 0.0f, 13, null), alert.getStyle(), alert.getCta(), false, composer, AlertCta.$stable << 12, 32);
                    composer2 = composer;
                    Unit unit7 = Unit.INSTANCE;
                    composer2.endReplaceGroup();
                    Unit unit8 = Unit.INSTANCE;
                }
                state = uiState.getState();
                if (!Intrinsics.areEqual(state, UiState.State.Error.INSTANCE)) {
                    composer2.startReplaceGroup(1572459464);
                    composer2.endReplaceGroup();
                    Unit unit9 = Unit.INSTANCE;
                } else if (Intrinsics.areEqual(state, UiState.State.Idle.INSTANCE)) {
                    composer2.startReplaceGroup(1572533802);
                    ComposerKt.sourceInformation(composer2, "180@7253L10,181@7280L9");
                    SpacersKt.Spacer16(composer2, 0);
                    ContactUsContent$lambda$27$lambda$26$Entries(columnScopeInstance, uiState, function1, function12, composer2, 0);
                    composer2.endReplaceGroup();
                } else if (Intrinsics.areEqual(state, UiState.State.Loading.INSTANCE)) {
                    composer2.startReplaceGroup(1572680463);
                    ComposerKt.sourceInformation(composer2, "185@7360L10,189@7508L2,187@7411L117,192@7546L1157");
                    SpacersKt.Spacer16(composer2, 0);
                    ComposerKt.sourceInformationMarkerStart(composer2, -780548426, "CC(remember):ContactUsContent.kt#9igjgp");
                    Object rememberedValue = composer2.rememberedValue();
                    if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                        rememberedValue = new Function0() { // from class: com.moneyfarm.sections.contacts.ContactUsContentKt$$ExternalSyntheticLambda6
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                Unit unit10;
                                unit10 = Unit.INSTANCE;
                                return unit10;
                            }
                        };
                        composer2.updateRememberedValue(rememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    PullRefreshState m2656rememberPullRefreshStateUuyPYSY = PullRefreshStateKt.m2656rememberPullRefreshStateUuyPYSY(true, (Function0) rememberedValue, 0.0f, 0.0f, composer2, 54, 12);
                    Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, i4, null);
                    ComposerKt.sourceInformationMarkerStart(composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                    String str6 = str3;
                    ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, str6);
                    int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                    CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                    Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer2, fillMaxWidth$default);
                    Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    String str7 = str5;
                    ComposerKt.sourceInformationMarkerStart(composer2, -553112988, str7);
                    if (!(composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer2.startReusableNode();
                    if (composer2.getInserting()) {
                        composer2.createNode(constructor2);
                    } else {
                        composer2.useNode();
                    }
                    Composer m5397constructorimpl2 = Updater.m5397constructorimpl(composer2);
                    Updater.m5404setimpl(m5397constructorimpl2, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5404setimpl(m5397constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (m5397constructorimpl2.getInserting() || !Intrinsics.areEqual(m5397constructorimpl2.rememberedValue(), Integer.valueOf(hashCode2))) {
                        m5397constructorimpl2.updateRememberedValue(Integer.valueOf(hashCode2));
                        m5397constructorimpl2.apply(Integer.valueOf(hashCode2), setCompositeKeyHash2);
                    }
                    Updater.m5404setimpl(m5397constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer2, 1232216674, "C195@7678L7,196@7720L33,202@7961L141,198@7775L407,213@8389L2,209@8204L481:ContactUsContent.kt#9rlwb6");
                    ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
                    ComposerKt.sourceInformationMarkerStart(composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object consume = composer2.consume(localDensity);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    final Density density = (Density) consume;
                    ComposerKt.sourceInformationMarkerStart(composer2, 178297619, "CC(remember):ContactUsContent.kt#9igjgp");
                    Object rememberedValue2 = composer2.rememberedValue();
                    if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Dp.m8846boximpl(Dp.m8848constructorimpl(0)), null, 2, null);
                        composer2.updateRememberedValue(rememberedValue2);
                    }
                    final MutableState mutableState = (MutableState) rememberedValue2;
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    Modifier alpha = AlphaKt.alpha(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, i4, null), 0.5f);
                    ComposerKt.sourceInformationMarkerStart(composer2, 178305439, "CC(remember):ContactUsContent.kt#9igjgp");
                    boolean changed = composer2.changed(density);
                    Object rememberedValue3 = composer2.rememberedValue();
                    if (changed || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue3 = new Function1() { // from class: com.moneyfarm.sections.contacts.ContactUsContentKt$$ExternalSyntheticLambda7
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                Unit ContactUsContent$lambda$27$lambda$26$lambda$25$lambda$21$lambda$20;
                                ContactUsContent$lambda$27$lambda$26$lambda$25$lambda$21$lambda$20 = ContactUsContentKt.ContactUsContent$lambda$27$lambda$26$lambda$25$lambda$21$lambda$20(Density.this, mutableState, (LayoutCoordinates) obj);
                                return ContactUsContent$lambda$27$lambda$26$lambda$25$lambda$21$lambda$20;
                            }
                        };
                        composer2.updateRememberedValue(rememberedValue3);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    Modifier onGloballyPositioned = OnGloballyPositionedModifierKt.onGloballyPositioned(alpha, (Function1) rememberedValue3);
                    ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, str2);
                    MeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer2, 0);
                    ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, str6);
                    int hashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                    CompositionLocalMap currentCompositionLocalMap3 = composer2.getCurrentCompositionLocalMap();
                    Modifier materializeModifier3 = ComposedModifierKt.materializeModifier(composer2, onGloballyPositioned);
                    Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composer2, -553112988, str7);
                    if (!(composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer2.startReusableNode();
                    if (composer2.getInserting()) {
                        composer2.createNode(constructor3);
                    } else {
                        composer2.useNode();
                    }
                    Composer m5397constructorimpl3 = Updater.m5397constructorimpl(composer2);
                    Updater.m5404setimpl(m5397constructorimpl3, columnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5404setimpl(m5397constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (m5397constructorimpl3.getInserting() || !Intrinsics.areEqual(m5397constructorimpl3.rememberedValue(), Integer.valueOf(hashCode3))) {
                        m5397constructorimpl3.updateRememberedValue(Integer.valueOf(hashCode3));
                        m5397constructorimpl3.apply(Integer.valueOf(hashCode3), setCompositeKeyHash3);
                    }
                    Updater.m5404setimpl(m5397constructorimpl3, materializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer2, 2093002350, str);
                    ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer2, -1552364814, "C206@8151L9:ContactUsContent.kt#9rlwb6");
                    ContactUsContent$lambda$27$lambda$26$Entries(columnScopeInstance, uiState, function1, function12, composer2, 0);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    Modifier m1259height3ABfNKs = SizeKt.m1259height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, i4, null), ContactUsContent$lambda$27$lambda$26$lambda$25$lambda$17(mutableState));
                    Unit unit10 = Unit.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer2, 178318996, "CC(remember):ContactUsContent.kt#9igjgp");
                    ContactUsContentKt$ContactUsContent$1$1$5$3$1 rememberedValue4 = composer2.rememberedValue();
                    if (rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue4 = new PointerInputEventHandler() { // from class: com.moneyfarm.sections.contacts.ContactUsContentKt$ContactUsContent$1$1$5$3$1
                            @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
                            public final Object invoke(PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
                                return Unit.INSTANCE;
                            }
                        };
                        composer2.updateRememberedValue(rememberedValue4);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    Modifier pointerInput = SuspendingPointerInputFilterKt.pointerInput(m1259height3ABfNKs, unit10, (PointerInputEventHandler) rememberedValue4);
                    ComposerKt.sourceInformationMarkerStart(composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy maybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                    ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, str6);
                    int hashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                    CompositionLocalMap currentCompositionLocalMap4 = composer2.getCurrentCompositionLocalMap();
                    Modifier materializeModifier4 = ComposedModifierKt.materializeModifier(composer2, pointerInput);
                    Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composer2, -553112988, str7);
                    if (!(composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer2.startReusableNode();
                    if (composer2.getInserting()) {
                        composer2.createNode(constructor4);
                    } else {
                        composer2.useNode();
                    }
                    Composer m5397constructorimpl4 = Updater.m5397constructorimpl(composer2);
                    Updater.m5404setimpl(m5397constructorimpl4, maybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5404setimpl(m5397constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (m5397constructorimpl4.getInserting() || !Intrinsics.areEqual(m5397constructorimpl4.rememberedValue(), Integer.valueOf(hashCode4))) {
                        m5397constructorimpl4.updateRememberedValue(Integer.valueOf(hashCode4));
                        m5397constructorimpl4.apply(Integer.valueOf(hashCode4), setCompositeKeyHash4);
                    }
                    Updater.m5404setimpl(m5397constructorimpl4, materializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer2, 1890013004, "C215@8440L223:ContactUsContent.kt#9rlwb6");
                    PullRefreshIndicatorKt.m2650PullRefreshIndicatorjB83MbM(true, m2656rememberPullRefreshStateUuyPYSY, boxScopeInstance2.align(Modifier.INSTANCE, Alignment.INSTANCE.getTopCenter()), 0L, 0L, false, composer, (PullRefreshState.$stable << 3) | 6, 56);
                    composer2 = composer;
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
                    composer2.endReplaceGroup();
                    Unit unit11 = Unit.INSTANCE;
                } else {
                    if (!Intrinsics.areEqual(state, UiState.State.Success.INSTANCE)) {
                        composer2.startReplaceGroup(-780559657);
                        composer2.endReplaceGroup();
                        throw new NoWhenBranchMatchedException();
                    }
                    composer2.startReplaceGroup(1574042634);
                    ComposerKt.sourceInformation(composer2, "225@8774L10,226@8801L9");
                    SpacersKt.Spacer16(composer2, 0);
                    ContactUsContent$lambda$27$lambda$26$Entries(columnScopeInstance, uiState, function1, function12, composer2, 0);
                    composer2.endReplaceGroup();
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                str = "C89@4557L9:Column.kt#2w3rfo";
                i2 = 0;
                str2 = "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo";
                str3 = "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh";
                str4 = "";
                i3 = 1565353582;
                str5 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
            }
            composer2.startReplaceGroup(i3);
            composer2.endReplaceGroup();
            AvatarKt.AvatarGroup(uiState.getAvatarImageUrls(), SizeKt.m1259height3ABfNKs(Modifier.INSTANCE, Dp.m8848constructorimpl(80)), composer2, 48, i2);
            if (uiState.isBottomSheet()) {
            }
            composer2.startReplaceGroup(-780648933);
            ComposerKt.sourceInformation(composer2, str4);
            title = uiState.getTitle();
            if (title != null) {
            }
            composer2.endReplaceGroup();
            subTitle = uiState.getSubTitle();
            if (subTitle != null) {
            }
            alert = uiState.getAlert();
            if (alert != null) {
            }
            state = uiState.getState();
            if (!Intrinsics.areEqual(state, UiState.State.Error.INSTANCE)) {
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    private static final Modifier ContactUsContent$lambda$27$lambda$26$EntryModifier(UiState uiState, Composer composer, int i) {
        ComposerKt.sourceInformationMarkerStart(composer, 2118891096, "C(EntryModifier)137@5666L6,135@5553L140:ContactUsContent.kt#9rlwb6");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(2118891096, i, -1, "com.moneyfarm.sections.contacts.ContactUsContent.<anonymous>.<anonymous>.EntryModifier (ContactUsContent.kt:133)");
        }
        Modifier m12098mfShimmerFAJjwEA = MfShimmerKt.m12098mfShimmerFAJjwEA(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Intrinsics.areEqual(uiState.getState(), UiState.State.Idle.INSTANCE), 0L, MoneyfarmTheme.INSTANCE.getShapes(composer, MoneyfarmTheme.$stable).getMedium(), 0L, null, null, composer, 6, 58);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        return m12098mfShimmerFAJjwEA;
    }

    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r10v3 */
    private static final List<Unit> ContactUsContent$lambda$27$lambda$26$Entries(ColumnScope columnScope, UiState uiState, final Function1<? super AppointmentEntity, Unit> function1, final Function1<? super AppointmentEntity, Unit> function12, Composer composer, int i) {
        boolean z;
        Composer composer2 = composer;
        ComposerKt.sourceInformationMarkerStart(composer2, 1592618374, "C(Entries):ContactUsContent.kt#9rlwb6");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1592618374, i, -1, "com.moneyfarm.sections.contacts.ContactUsContent.<anonymous>.<anonymous>.Entries (ContactUsContent.kt:141)");
        }
        composer2.startReplaceGroup(1497902544);
        ComposerKt.sourceInformation(composer2, "");
        composer2.startReplaceGroup(1497903588);
        ComposerKt.sourceInformation(composer2, "");
        List<ContactUsViewModel.Entry> entries = uiState.getEntries();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(entries, 10));
        boolean z2 = 0;
        int i2 = 0;
        for (Object obj : entries) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            final ContactUsViewModel.Entry entry = (ContactUsViewModel.Entry) obj;
            if (i2 != 0) {
                composer2.startReplaceGroup(-2026036446);
                ComposerKt.sourceInformation(composer2, "143@5834L9");
                SpacersKt.Spacer8(composer2, z2);
            } else {
                composer2.startReplaceGroup(1611591017);
            }
            composer2.endReplaceGroup();
            if (entry instanceof ContactUsViewModel.Entry.ExistingAppointment) {
                composer2.startReplaceGroup(1617482319);
                ComposerKt.sourceInformation(composer2, "149@6093L44,150@6174L46,146@5928L314");
                Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                AppointmentRecapCardUiState recapState = ((ContactUsViewModel.Entry.ExistingAppointment) entry).getRecapState();
                ComposerKt.sourceInformationMarkerStart(composer2, -2026028123, "CC(remember):ContactUsContent.kt#9igjgp");
                boolean changed = composer2.changed(function1) | composer2.changedInstance(entry);
                Object rememberedValue = composer2.rememberedValue();
                if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function0() { // from class: com.moneyfarm.sections.contacts.ContactUsContentKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit ContactUsContent$lambda$27$lambda$26$Entries$lambda$13$lambda$12$lambda$5$lambda$4;
                            ContactUsContent$lambda$27$lambda$26$Entries$lambda$13$lambda$12$lambda$5$lambda$4 = ContactUsContentKt.ContactUsContent$lambda$27$lambda$26$Entries$lambda$13$lambda$12$lambda$5$lambda$4(Function1.this, entry);
                            return ContactUsContent$lambda$27$lambda$26$Entries$lambda$13$lambda$12$lambda$5$lambda$4;
                        }
                    };
                    composer2.updateRememberedValue(rememberedValue);
                }
                Function0 function0 = (Function0) rememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerStart(composer2, -2026025529, "CC(remember):ContactUsContent.kt#9igjgp");
                boolean changed2 = composer2.changed(function12) | composer2.changedInstance(entry);
                Object rememberedValue2 = composer2.rememberedValue();
                if (changed2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.contacts.ContactUsContentKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit ContactUsContent$lambda$27$lambda$26$Entries$lambda$13$lambda$12$lambda$7$lambda$6;
                            ContactUsContent$lambda$27$lambda$26$Entries$lambda$13$lambda$12$lambda$7$lambda$6 = ContactUsContentKt.ContactUsContent$lambda$27$lambda$26$Entries$lambda$13$lambda$12$lambda$7$lambda$6(Function1.this, entry);
                            return ContactUsContent$lambda$27$lambda$26$Entries$lambda$13$lambda$12$lambda$7$lambda$6;
                        }
                    };
                    composer2.updateRememberedValue(rememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                AppointmentRecapCardKt.AppointmentRecapCard(recapState, function0, (Function0) rememberedValue2, fillMaxWidth$default, composer2, 3072, 0);
                composer2.endReplaceGroup();
            } else if ((entry instanceof ContactUsViewModel.Entry.BookCall) || (entry instanceof ContactUsViewModel.Entry.BookGroupSession) || (entry instanceof ContactUsViewModel.Entry.Chat) || (entry instanceof ContactUsViewModel.Entry.Email) || (entry instanceof ContactUsViewModel.Entry.Phone)) {
                composer2.startReplaceGroup(-2026016716);
                ComposerKt.sourceInformation(composer2, "158@6486L15,159@6571L24,157@6439L379");
                Modifier ContactUsContent$lambda$27$lambda$26$EntryModifier = ContactUsContent$lambda$27$lambda$26$EntryModifier(uiState, composer2, z2);
                ComposerKt.sourceInformationMarkerStart(composer2, -2026012847, "CC(remember):ContactUsContent.kt#9igjgp");
                boolean changedInstance = composer2.changedInstance(entry);
                Object rememberedValue3 = composer2.rememberedValue();
                if (changedInstance || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue3 = new Function0() { // from class: com.moneyfarm.sections.contacts.ContactUsContentKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit ContactUsContent$lambda$27$lambda$26$Entries$lambda$13$lambda$12$lambda$9$lambda$8;
                            ContactUsContent$lambda$27$lambda$26$Entries$lambda$13$lambda$12$lambda$9$lambda$8 = ContactUsContentKt.ContactUsContent$lambda$27$lambda$26$Entries$lambda$13$lambda$12$lambda$9$lambda$8(ContactUsViewModel.Entry.this);
                            return ContactUsContent$lambda$27$lambda$26$Entries$lambda$13$lambda$12$lambda$9$lambda$8;
                        }
                    };
                    composer2.updateRememberedValue(rememberedValue3);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                z = z2;
                ActionCardKt.ActionCard(ContactUsContent$lambda$27$lambda$26$EntryModifier, new ActionCardInteraction.Chevron((Function0) rememberedValue3), new ActionCardImage.Left(Illustration.Icon.m11298boximpl(Illustration.Icon.m11299constructorimpl(entry.getIcon())), z2, 2, null), new ActionCardTitle.Medium(entry.getTitle(), z2, 2, null), entry.getSubtitle(), null, null, null, null, composer, 0, 480);
                composer.endReplaceGroup();
                arrayList.add(Unit.INSTANCE);
                composer2 = composer;
                i2 = i3;
                z2 = z;
            } else {
                if (!(entry instanceof ContactUsViewModel.Entry.FAQs)) {
                    composer2.startReplaceGroup(-2026034383);
                    composer2.endReplaceGroup();
                    throw new NoWhenBranchMatchedException();
                }
                composer2.startReplaceGroup(-2026003525);
                ComposerKt.sourceInformation(composer2, "166@6901L15,169@7027L24,165@6857L194");
                Modifier ContactUsContent$lambda$27$lambda$26$EntryModifier2 = ContactUsContent$lambda$27$lambda$26$EntryModifier(uiState, composer2, z2);
                String title = entry.getTitle();
                IconInterface icon = entry.getIcon();
                ComposerKt.sourceInformationMarkerStart(composer2, -2025998255, "CC(remember):ContactUsContent.kt#9igjgp");
                boolean changedInstance2 = composer2.changedInstance(entry);
                Object rememberedValue4 = composer2.rememberedValue();
                if (changedInstance2 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue4 = new Function0() { // from class: com.moneyfarm.sections.contacts.ContactUsContentKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit ContactUsContent$lambda$27$lambda$26$Entries$lambda$13$lambda$12$lambda$11$lambda$10;
                            ContactUsContent$lambda$27$lambda$26$Entries$lambda$13$lambda$12$lambda$11$lambda$10 = ContactUsContentKt.ContactUsContent$lambda$27$lambda$26$Entries$lambda$13$lambda$12$lambda$11$lambda$10(ContactUsViewModel.Entry.this);
                            return ContactUsContent$lambda$27$lambda$26$Entries$lambda$13$lambda$12$lambda$11$lambda$10;
                        }
                    };
                    composer2.updateRememberedValue(rememberedValue4);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                FaqCardKt.FaqCard(ContactUsContent$lambda$27$lambda$26$EntryModifier2, title, icon, (Function0) rememberedValue4, composer2, 0, 0);
                composer2.endReplaceGroup();
            }
            z = z2;
            arrayList.add(Unit.INSTANCE);
            composer2 = composer;
            i2 = i3;
            z2 = z;
        }
        ArrayList arrayList2 = arrayList;
        composer.endReplaceGroup();
        composer.endReplaceGroup();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        return arrayList2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ContactUsContent$lambda$27$lambda$26$Entries$lambda$13$lambda$12$lambda$5$lambda$4(Function1 function1, ContactUsViewModel.Entry entry) {
        function1.invoke(((ContactUsViewModel.Entry.ExistingAppointment) entry).getNextAppointment());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ContactUsContent$lambda$27$lambda$26$Entries$lambda$13$lambda$12$lambda$7$lambda$6(Function1 function1, ContactUsViewModel.Entry entry) {
        function1.invoke(((ContactUsViewModel.Entry.ExistingAppointment) entry).getNextAppointment());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ContactUsContent$lambda$27$lambda$26$Entries$lambda$13$lambda$12$lambda$9$lambda$8(ContactUsViewModel.Entry entry) {
        entry.getOnClick().invoke(entry);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ContactUsContent$lambda$27$lambda$26$Entries$lambda$13$lambda$12$lambda$11$lambda$10(ContactUsViewModel.Entry entry) {
        entry.getOnClick().invoke(entry);
        return Unit.INSTANCE;
    }

    private static final float ContactUsContent$lambda$27$lambda$26$lambda$25$lambda$17(MutableState<Dp> mutableState) {
        return mutableState.getValue().m8862unboximpl();
    }

    private static final void ContactUsContent$lambda$27$lambda$26$lambda$25$lambda$18(MutableState<Dp> mutableState, float f) {
        mutableState.setValue(Dp.m8846boximpl(f));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ContactUsContent$lambda$27$lambda$26$lambda$25$lambda$21$lambda$20(Density density, MutableState mutableState, LayoutCoordinates coordinates) {
        Intrinsics.checkNotNullParameter(coordinates, "coordinates");
        ContactUsContent$lambda$27$lambda$26$lambda$25$lambda$18(mutableState, density.mo805toDpu2uoSUM((int) (coordinates.mo7530getSizeYbymL2g() & PreviewUtilsKt.PREVIEW_LIGHT_BG_COLOR)));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:67:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0088  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final void Preview(final UiState.State state, List<String> list, String str, String str2, UiState.Alert alert, boolean z, boolean z2, ContactUsViewModel.ConsultantPackageLevel consultantPackageLevel, Composer composer, final int i, final int i2) {
        int i3;
        List<String> list2;
        int i4;
        String str3;
        int i5;
        String str4;
        int i6;
        UiState.Alert alert2;
        int i7;
        boolean z3;
        int i8;
        int i9;
        Composer composer2;
        final boolean z4;
        final List<String> list3;
        final String str5;
        final String str6;
        final UiState.Alert alert3;
        final boolean z5;
        final ContactUsViewModel.ConsultantPackageLevel consultantPackageLevel2;
        ScopeUpdateScope endRestartGroup;
        Composer startRestartGroup = composer.startRestartGroup(-783083835);
        ComposerKt.sourceInformation(startRestartGroup, "C(Preview)N(state,avatarImageUrls,title,subTitle,alert,withBookedAppointment,isBottomSheet,consultantPackageLevel)243@9322L3650,243@9307L3665:ContactUsContent.kt#9rlwb6");
        if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? startRestartGroup.changed(state) : startRestartGroup.changedInstance(state) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i10 = i2 & 2;
        if (i10 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            list2 = list;
            i3 |= startRestartGroup.changedInstance(list2) ? 32 : 16;
            i4 = i2 & 4;
            if (i4 == 0) {
                i3 |= 384;
            } else if ((i & 384) == 0) {
                str3 = str;
                i3 |= startRestartGroup.changed(str3) ? 256 : 128;
                i5 = i2 & 8;
                if (i5 != 0) {
                    i3 |= 3072;
                } else if ((i & 3072) == 0) {
                    str4 = str2;
                    i3 |= startRestartGroup.changed(str4) ? 2048 : 1024;
                    i6 = i2 & 16;
                    if (i6 == 0) {
                        i3 |= 24576;
                    } else if ((i & 24576) == 0) {
                        alert2 = alert;
                        i3 |= startRestartGroup.changedInstance(alert2) ? 16384 : 8192;
                        i7 = i2 & 32;
                        if (i7 != 0) {
                            i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                        } else if ((196608 & i) == 0) {
                            z3 = z;
                            i3 |= startRestartGroup.changed(z3) ? 131072 : 65536;
                            i8 = i2 & 64;
                            if (i8 == 0) {
                                i3 |= 1572864;
                            } else if ((i & 1572864) == 0) {
                                i3 |= startRestartGroup.changed(z2) ? 1048576 : 524288;
                            }
                            i9 = i2 & 128;
                            if (i9 == 0) {
                                i3 |= 12582912;
                            } else if ((i & 12582912) == 0) {
                                i3 |= startRestartGroup.changed(consultantPackageLevel == null ? -1 : consultantPackageLevel.ordinal()) ? 8388608 : 4194304;
                            }
                            if (startRestartGroup.shouldExecute((4793491 & i3) == 4793490, i3 & 1)) {
                                composer2 = startRestartGroup;
                                composer2.skipToGroupEnd();
                                z4 = z2;
                                list3 = list2;
                                str5 = str3;
                                str6 = str4;
                                alert3 = alert2;
                                z5 = z3;
                                consultantPackageLevel2 = consultantPackageLevel;
                            } else {
                                List<String> listOf = i10 != 0 ? CollectionsKt.listOf((Object[]) new String[]{"fakeUrl", "fakeUrl", "fakeUrl"}) : list2;
                                final String str7 = i4 != 0 ? "Get in touch with a consultant" : str3;
                                final UiState.Alert alert4 = null;
                                final String str8 = i5 == 0 ? str4 : null;
                                if (i6 == 0) {
                                    alert4 = alert2;
                                }
                                final boolean z6 = i7 != 0 ? false : z3;
                                z4 = i8 != 0 ? false : z2;
                                consultantPackageLevel2 = i9 != 0 ? ContactUsViewModel.ConsultantPackageLevel.Core : consultantPackageLevel;
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-783083835, i3, -1, "com.moneyfarm.sections.contacts.Preview (ContactUsContent.kt:242)");
                                }
                                final List<String> list4 = listOf;
                                MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(593850313, true, new Function2() { // from class: com.moneyfarm.sections.contacts.ContactUsContentKt$$ExternalSyntheticLambda23
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        Unit Preview$lambda$45;
                                        Preview$lambda$45 = ContactUsContentKt.Preview$lambda$45(list4, str7, str8, alert4, z6, state, z4, consultantPackageLevel2, (Composer) obj, ((Integer) obj2).intValue());
                                        return Preview$lambda$45;
                                    }
                                }, startRestartGroup, 54), startRestartGroup, 24576, 15);
                                composer2 = startRestartGroup;
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                                z5 = z6;
                                alert3 = alert4;
                                str6 = str8;
                                str5 = str7;
                                list3 = list4;
                            }
                            endRestartGroup = composer2.endRestartGroup();
                            if (endRestartGroup == null) {
                                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.contacts.ContactUsContentKt$$ExternalSyntheticLambda24
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        Unit Preview$lambda$46;
                                        Preview$lambda$46 = ContactUsContentKt.Preview$lambda$46(UiState.State.this, list3, str5, str6, alert3, z5, z4, consultantPackageLevel2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                                        return Preview$lambda$46;
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        z3 = z;
                        i8 = i2 & 64;
                        if (i8 == 0) {
                        }
                        i9 = i2 & 128;
                        if (i9 == 0) {
                        }
                        if (startRestartGroup.shouldExecute((4793491 & i3) == 4793490, i3 & 1)) {
                        }
                        endRestartGroup = composer2.endRestartGroup();
                        if (endRestartGroup == null) {
                        }
                    }
                    alert2 = alert;
                    i7 = i2 & 32;
                    if (i7 != 0) {
                    }
                    z3 = z;
                    i8 = i2 & 64;
                    if (i8 == 0) {
                    }
                    i9 = i2 & 128;
                    if (i9 == 0) {
                    }
                    if (startRestartGroup.shouldExecute((4793491 & i3) == 4793490, i3 & 1)) {
                    }
                    endRestartGroup = composer2.endRestartGroup();
                    if (endRestartGroup == null) {
                    }
                }
                str4 = str2;
                i6 = i2 & 16;
                if (i6 == 0) {
                }
                alert2 = alert;
                i7 = i2 & 32;
                if (i7 != 0) {
                }
                z3 = z;
                i8 = i2 & 64;
                if (i8 == 0) {
                }
                i9 = i2 & 128;
                if (i9 == 0) {
                }
                if (startRestartGroup.shouldExecute((4793491 & i3) == 4793490, i3 & 1)) {
                }
                endRestartGroup = composer2.endRestartGroup();
                if (endRestartGroup == null) {
                }
            }
            str3 = str;
            i5 = i2 & 8;
            if (i5 != 0) {
            }
            str4 = str2;
            i6 = i2 & 16;
            if (i6 == 0) {
            }
            alert2 = alert;
            i7 = i2 & 32;
            if (i7 != 0) {
            }
            z3 = z;
            i8 = i2 & 64;
            if (i8 == 0) {
            }
            i9 = i2 & 128;
            if (i9 == 0) {
            }
            if (startRestartGroup.shouldExecute((4793491 & i3) == 4793490, i3 & 1)) {
            }
            endRestartGroup = composer2.endRestartGroup();
            if (endRestartGroup == null) {
            }
        }
        list2 = list;
        i4 = i2 & 4;
        if (i4 == 0) {
        }
        str3 = str;
        i5 = i2 & 8;
        if (i5 != 0) {
        }
        str4 = str2;
        i6 = i2 & 16;
        if (i6 == 0) {
        }
        alert2 = alert;
        i7 = i2 & 32;
        if (i7 != 0) {
        }
        z3 = z;
        i8 = i2 & 64;
        if (i8 == 0) {
        }
        i9 = i2 & 128;
        if (i9 == 0) {
        }
        if (startRestartGroup.shouldExecute((4793491 & i3) == 4793490, i3 & 1)) {
        }
        endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview$lambda$45(final List list, final String str, final String str2, final UiState.Alert alert, final boolean z, final UiState.State state, final boolean z2, final ContactUsViewModel.ConsultantPackageLevel consultantPackageLevel, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C244@9340L3626,244@9332L3634:ContactUsContent.kt#9rlwb6");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(593850313, i, -1, "com.moneyfarm.sections.contacts.Preview.<anonymous> (ContactUsContent.kt:244)");
            }
            SurfaceKt.m2553SurfaceFjzlyU(null, null, 0L, 0L, null, 0.0f, ComposableLambdaKt.rememberComposableLambda(-1958750971, true, new Function2() { // from class: com.moneyfarm.sections.contacts.ContactUsContentKt$$ExternalSyntheticLambda25
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Preview$lambda$45$lambda$44;
                    Preview$lambda$45$lambda$44 = ContactUsContentKt.Preview$lambda$45$lambda$44(list, str, str2, alert, z, state, z2, consultantPackageLevel, (Composer) obj, ((Integer) obj2).intValue());
                    return Preview$lambda$45$lambda$44;
                }
            }, composer, 54), composer, 1572864, 63);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview$lambda$45$lambda$44(List list, String str, String str2, UiState.Alert alert, boolean z, UiState.State state, boolean z2, ContactUsViewModel.ConsultantPackageLevel consultantPackageLevel, Composer composer, int i) {
        ContactUsViewModel.Entry.BookCall bookCall;
        ComposerKt.sourceInformation(composer, "C245@9354L3602:ContactUsContent.kt#9rlwb6");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1958750971, i, -1, "com.moneyfarm.sections.contacts.Preview.<anonymous>.<anonymous> (ContactUsContent.kt:245)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, companion);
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
            Updater.m5404setimpl(m5397constructorimpl, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
            }
            Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 1120287478, "C292@11911L2,296@12087L2,301@12339L2,305@12537L2,312@12876L2,313@12922L2,246@9376L3566:ContactUsContent.kt#9rlwb6");
            Modifier m1222paddingVpY3zN4 = PaddingKt.m1222paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), Dimens.Spacing.INSTANCE.m12342getLD9Ej5fM());
            ContactUsViewModel.Entry[] entryArr = new ContactUsViewModel.Entry[5];
            if (z) {
                composer.startReplaceGroup(1120722593);
                composer.endReplaceGroup();
                bookCall = new ContactUsViewModel.Entry.ExistingAppointment(PhoneAppointmentUtilsKt.edit(PhoneAppointmentUtilsKt.getAppointmentRecapCardUiState(), CallType.Phone, "+393481234567", "2025-03-13T15:30:00Z"), new AppointmentEntity("id", new AppointmentEntity.Host("hostId", AppointmentCommons.HostType.Consultant), AppointmentCommons.Category.GenericInfo, AppointmentCommons.Type.Phone, "12345", "slot", null, null));
            } else {
                composer.startReplaceGroup(1121972730);
                ComposerKt.sourceInformation(composer, "284@11535L2");
                ComposerKt.sourceInformationMarkerStart(composer, -656532831, "CC(remember):ContactUsContent.kt#9igjgp");
                Object rememberedValue = composer.rememberedValue();
                if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function1() { // from class: com.moneyfarm.sections.contacts.ContactUsContentKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            Unit Preview$lambda$45$lambda$44$lambda$43$lambda$30$lambda$29;
                            Preview$lambda$45$lambda$44$lambda$43$lambda$30$lambda$29 = ContactUsContentKt.Preview$lambda$45$lambda$44$lambda$43$lambda$30$lambda$29((ContactUsViewModel.Entry) obj);
                            return Preview$lambda$45$lambda$44$lambda$43$lambda$30$lambda$29;
                        }
                    };
                    composer.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                ContactUsViewModel.Entry.BookCall bookCall2 = new ContactUsViewModel.Entry.BookCall("Book an appointment", "", null, "", null, null, (Function1) rememberedValue, 4, null);
                composer.endReplaceGroup();
                bookCall = bookCall2;
            }
            entryArr[0] = bookCall;
            ComposerKt.sourceInformationMarkerStart(composer, -656520799, "CC(remember):ContactUsContent.kt#9igjgp");
            Object rememberedValue2 = composer.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function1() { // from class: com.moneyfarm.sections.contacts.ContactUsContentKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit Preview$lambda$45$lambda$44$lambda$43$lambda$32$lambda$31;
                        Preview$lambda$45$lambda$44$lambda$43$lambda$32$lambda$31 = ContactUsContentKt.Preview$lambda$45$lambda$44$lambda$43$lambda$32$lambda$31((ContactUsViewModel.Entry) obj);
                        return Preview$lambda$45$lambda$44$lambda$43$lambda$32$lambda$31;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            entryArr[1] = new ContactUsViewModel.Entry.Email("Send an email", AssetTransferViewModel.INFO_EMAIL, null, "", "", "", (Function1) rememberedValue2, 4, null);
            ComposerKt.sourceInformationMarkerStart(composer, -656515167, "CC(remember):ContactUsContent.kt#9igjgp");
            Object rememberedValue3 = composer.rememberedValue();
            if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function1() { // from class: com.moneyfarm.sections.contacts.ContactUsContentKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit Preview$lambda$45$lambda$44$lambda$43$lambda$34$lambda$33;
                        Preview$lambda$45$lambda$44$lambda$43$lambda$34$lambda$33 = ContactUsContentKt.Preview$lambda$45$lambda$44$lambda$43$lambda$34$lambda$33((ContactUsViewModel.Entry) obj);
                        return Preview$lambda$45$lambda$44$lambda$43$lambda$34$lambda$33;
                    }
                };
                composer.updateRememberedValue(rememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            entryArr[2] = new ContactUsViewModel.Entry.Chat("Chat with us", "", null, (Function1) rememberedValue3, 4, null);
            ComposerKt.sourceInformationMarkerStart(composer, -656507103, "CC(remember):ContactUsContent.kt#9igjgp");
            Object rememberedValue4 = composer.rememberedValue();
            if (rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = new Function1() { // from class: com.moneyfarm.sections.contacts.ContactUsContentKt$$ExternalSyntheticLambda12
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit Preview$lambda$45$lambda$44$lambda$43$lambda$36$lambda$35;
                        Preview$lambda$45$lambda$44$lambda$43$lambda$36$lambda$35 = ContactUsContentKt.Preview$lambda$45$lambda$44$lambda$43$lambda$36$lambda$35((ContactUsViewModel.Entry) obj);
                        return Preview$lambda$45$lambda$44$lambda$43$lambda$36$lambda$35;
                    }
                };
                composer.updateRememberedValue(rememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            entryArr[3] = new ContactUsViewModel.Entry.Phone("Call us", "Monday to Friday (9:00- 18:00)", null, "", (Function1) rememberedValue4, 4, null);
            Uri EMPTY = Uri.EMPTY;
            Intrinsics.checkNotNullExpressionValue(EMPTY, "EMPTY");
            ComposerKt.sourceInformationMarkerStart(composer, -656500767, "CC(remember):ContactUsContent.kt#9igjgp");
            Object rememberedValue5 = composer.rememberedValue();
            if (rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                rememberedValue5 = new Function1() { // from class: com.moneyfarm.sections.contacts.ContactUsContentKt$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit Preview$lambda$45$lambda$44$lambda$43$lambda$38$lambda$37;
                        Preview$lambda$45$lambda$44$lambda$43$lambda$38$lambda$37 = ContactUsContentKt.Preview$lambda$45$lambda$44$lambda$43$lambda$38$lambda$37((ContactUsViewModel.Entry) obj);
                        return Preview$lambda$45$lambda$44$lambda$43$lambda$38$lambda$37;
                    }
                };
                composer.updateRememberedValue(rememberedValue5);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            entryArr[4] = new ContactUsViewModel.Entry.FAQs("Questions? Read all our FAQs", null, EMPTY, (Function1) rememberedValue5, 2, null);
            UiState uiState = new UiState(list, str, str2, alert, CollectionsKt.listOf((Object[]) entryArr), state, z2, ContactUsViewModel.Consultant.NotAssigned.INSTANCE, consultantPackageLevel);
            ComposerKt.sourceInformationMarkerStart(composer, -656489919, "CC(remember):ContactUsContent.kt#9igjgp");
            Object rememberedValue6 = composer.rememberedValue();
            if (rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                rememberedValue6 = new Function1() { // from class: com.moneyfarm.sections.contacts.ContactUsContentKt$$ExternalSyntheticLambda14
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit Preview$lambda$45$lambda$44$lambda$43$lambda$40$lambda$39;
                        Preview$lambda$45$lambda$44$lambda$43$lambda$40$lambda$39 = ContactUsContentKt.Preview$lambda$45$lambda$44$lambda$43$lambda$40$lambda$39((AppointmentEntity) obj);
                        return Preview$lambda$45$lambda$44$lambda$43$lambda$40$lambda$39;
                    }
                };
                composer.updateRememberedValue(rememberedValue6);
            }
            Function1 function1 = (Function1) rememberedValue6;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -656488447, "CC(remember):ContactUsContent.kt#9igjgp");
            Object rememberedValue7 = composer.rememberedValue();
            if (rememberedValue7 == Composer.INSTANCE.getEmpty()) {
                rememberedValue7 = new Function1() { // from class: com.moneyfarm.sections.contacts.ContactUsContentKt$$ExternalSyntheticLambda15
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit Preview$lambda$45$lambda$44$lambda$43$lambda$42$lambda$41;
                        Preview$lambda$45$lambda$44$lambda$43$lambda$42$lambda$41 = ContactUsContentKt.Preview$lambda$45$lambda$44$lambda$43$lambda$42$lambda$41((AppointmentEntity) obj);
                        return Preview$lambda$45$lambda$44$lambda$43$lambda$42$lambda$41;
                    }
                };
                composer.updateRememberedValue(rememberedValue7);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ContactUsContent(uiState, function1, (Function1) rememberedValue7, m1222paddingVpY3zN4, composer, 432, 0);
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview$lambda$45$lambda$44$lambda$43$lambda$30$lambda$29(ContactUsViewModel.Entry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview$lambda$45$lambda$44$lambda$43$lambda$32$lambda$31(ContactUsViewModel.Entry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview$lambda$45$lambda$44$lambda$43$lambda$34$lambda$33(ContactUsViewModel.Entry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview$lambda$45$lambda$44$lambda$43$lambda$36$lambda$35(ContactUsViewModel.Entry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview$lambda$45$lambda$44$lambda$43$lambda$38$lambda$37(ContactUsViewModel.Entry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview$lambda$45$lambda$44$lambda$43$lambda$40$lambda$39(AppointmentEntity it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview$lambda$45$lambda$44$lambda$43$lambda$42$lambda$41(AppointmentEntity it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    private static final void ContactUsErrorContent(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-87344426);
        ComposerKt.sourceInformation(startRestartGroup, "C(ContactUsErrorContent)324@13118L155:ContactUsContent.kt#9rlwb6");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-87344426, i, -1, "com.moneyfarm.sections.contacts.ContactUsErrorContent (ContactUsContent.kt:323)");
            }
            Preview(UiState.State.Error.INSTANCE, null, null, null, new UiState.Alert(AlertStyle.Warning.INSTANCE, "Ops", "An error occurred", null, 8, null), false, false, null, startRestartGroup, 6, 238);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.contacts.ContactUsContentKt$$ExternalSyntheticLambda22
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit ContactUsErrorContent$lambda$47;
                    ContactUsErrorContent$lambda$47 = ContactUsContentKt.ContactUsErrorContent$lambda$47(i, (Composer) obj, ((Integer) obj2).intValue());
                    return ContactUsErrorContent$lambda$47;
                }
            });
        }
    }

    private static final void ContactUsIdleContent(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-593195070);
        ComposerKt.sourceInformation(startRestartGroup, "C(ContactUsIdleContent)334@13418L35:ContactUsContent.kt#9rlwb6");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-593195070, i, -1, "com.moneyfarm.sections.contacts.ContactUsIdleContent (ContactUsContent.kt:333)");
            }
            Preview(UiState.State.Idle.INSTANCE, null, null, null, null, false, false, null, startRestartGroup, 6, 254);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.contacts.ContactUsContentKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit ContactUsIdleContent$lambda$48;
                    ContactUsIdleContent$lambda$48 = ContactUsContentKt.ContactUsIdleContent$lambda$48(i, (Composer) obj, ((Integer) obj2).intValue());
                    return ContactUsIdleContent$lambda$48;
                }
            });
        }
    }

    private static final void ContactUsLoadingContent(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(528710922);
        ComposerKt.sourceInformation(startRestartGroup, "C(ContactUsLoadingContent)341@13601L38:ContactUsContent.kt#9rlwb6");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(528710922, i, -1, "com.moneyfarm.sections.contacts.ContactUsLoadingContent (ContactUsContent.kt:340)");
            }
            Preview(UiState.State.Loading.INSTANCE, null, null, null, null, false, false, null, startRestartGroup, 6, 254);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.contacts.ContactUsContentKt$$ExternalSyntheticLambda18
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit ContactUsLoadingContent$lambda$49;
                    ContactUsLoadingContent$lambda$49 = ContactUsContentKt.ContactUsLoadingContent$lambda$49(i, (Composer) obj, ((Integer) obj2).intValue());
                    return ContactUsLoadingContent$lambda$49;
                }
            });
        }
    }

    private static final void ContactUsSuccessContent(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(524130065);
        ComposerKt.sourceInformation(startRestartGroup, "C(ContactUsSuccessContent)348@13787L38:ContactUsContent.kt#9rlwb6");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(524130065, i, -1, "com.moneyfarm.sections.contacts.ContactUsSuccessContent (ContactUsContent.kt:347)");
            }
            Preview(UiState.State.Success.INSTANCE, null, null, null, null, false, false, null, startRestartGroup, 6, 254);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.contacts.ContactUsContentKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit ContactUsSuccessContent$lambda$50;
                    ContactUsSuccessContent$lambda$50 = ContactUsContentKt.ContactUsSuccessContent$lambda$50(i, (Composer) obj, ((Integer) obj2).intValue());
                    return ContactUsSuccessContent$lambda$50;
                }
            });
        }
    }

    private static final void ContactUsSuccessWithoutTitleContent(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(1255026977);
        ComposerKt.sourceInformation(startRestartGroup, "C(ContactUsSuccessWithoutTitleContent)355@13985L74:ContactUsContent.kt#9rlwb6");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1255026977, i, -1, "com.moneyfarm.sections.contacts.ContactUsSuccessWithoutTitleContent (ContactUsContent.kt:354)");
            }
            Preview(UiState.State.Success.INSTANCE, null, null, null, null, false, false, null, startRestartGroup, 390, 250);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.contacts.ContactUsContentKt$$ExternalSyntheticLambda26
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit ContactUsSuccessWithoutTitleContent$lambda$51;
                    ContactUsSuccessWithoutTitleContent$lambda$51 = ContactUsContentKt.ContactUsSuccessWithoutTitleContent$lambda$51(i, (Composer) obj, ((Integer) obj2).intValue());
                    return ContactUsSuccessWithoutTitleContent$lambda$51;
                }
            });
        }
    }

    private static final void ContactUsSuccessWithBookedAppointmentContent(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-641316804);
        ComposerKt.sourceInformation(startRestartGroup, "C(ContactUsSuccessWithBookedAppointmentContent)365@14228L68:ContactUsContent.kt#9rlwb6");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-641316804, i, -1, "com.moneyfarm.sections.contacts.ContactUsSuccessWithBookedAppointmentContent (ContactUsContent.kt:364)");
            }
            Preview(UiState.State.Success.INSTANCE, null, null, null, null, true, false, null, startRestartGroup, 196614, 222);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.contacts.ContactUsContentKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit ContactUsSuccessWithBookedAppointmentContent$lambda$52;
                    ContactUsSuccessWithBookedAppointmentContent$lambda$52 = ContactUsContentKt.ContactUsSuccessWithBookedAppointmentContent$lambda$52(i, (Composer) obj, ((Integer) obj2).intValue());
                    return ContactUsSuccessWithBookedAppointmentContent$lambda$52;
                }
            });
        }
    }

    private static final void ContactUsSuccessWithAlertContent(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-835769183);
        ComposerKt.sourceInformation(startRestartGroup, "C(ContactUsSuccessWithAlertContent)372@14453L177:ContactUsContent.kt#9rlwb6");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-835769183, i, -1, "com.moneyfarm.sections.contacts.ContactUsSuccessWithAlertContent (ContactUsContent.kt:371)");
            }
            Preview(UiState.State.Success.INSTANCE, null, null, null, new UiState.Alert(AlertStyle.Info.INSTANCE, "Edit account", "Contact us to edit your account", null, 8, null), false, false, null, startRestartGroup, 6, 238);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.contacts.ContactUsContentKt$$ExternalSyntheticLambda21
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit ContactUsSuccessWithAlertContent$lambda$53;
                    ContactUsSuccessWithAlertContent$lambda$53 = ContactUsContentKt.ContactUsSuccessWithAlertContent$lambda$53(i, (Composer) obj, ((Integer) obj2).intValue());
                    return ContactUsSuccessWithAlertContent$lambda$53;
                }
            });
        }
    }

    private static final void ContactUsPrivateConsultant(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-753764663);
        ComposerKt.sourceInformation(startRestartGroup, "C(ContactUsPrivateConsultant)382@14781L146:ContactUsContent.kt#9rlwb6");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-753764663, i, -1, "com.moneyfarm.sections.contacts.ContactUsPrivateConsultant (ContactUsContent.kt:381)");
            }
            Preview(UiState.State.Success.INSTANCE, CollectionsKt.listOf("fakeUrl"), "James Bond", "Secret agent of MI6 with 00 status", null, false, false, null, startRestartGroup, 3510, FaceDetectorAvcMLKit.FACE_DETECTION_FRAME_WIDTH);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.contacts.ContactUsContentKt$$ExternalSyntheticLambda19
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit ContactUsPrivateConsultant$lambda$54;
                    ContactUsPrivateConsultant$lambda$54 = ContactUsContentKt.ContactUsPrivateConsultant$lambda$54(i, (Composer) obj, ((Integer) obj2).intValue());
                    return ContactUsPrivateConsultant$lambda$54;
                }
            });
        }
    }

    private static final void ContactUsConsultantBottomSheet(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(937181390);
        ComposerKt.sourceInformation(startRestartGroup, "C(ContactUsConsultantBottomSheet)389@15082L154:ContactUsContent.kt#9rlwb6");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(937181390, i, -1, "com.moneyfarm.sections.contacts.ContactUsConsultantBottomSheet (ContactUsContent.kt:388)");
            }
            Preview(UiState.State.Success.INSTANCE, CollectionsKt.listOf((Object[]) new String[]{"fakeUrl", "fakeUrl", "fakeUrl"}), "Ask us", null, null, false, true, null, startRestartGroup, 1576374, 176);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.contacts.ContactUsContentKt$$ExternalSyntheticLambda20
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit ContactUsConsultantBottomSheet$lambda$55;
                    ContactUsConsultantBottomSheet$lambda$55 = ContactUsContentKt.ContactUsConsultantBottomSheet$lambda$55(i, (Composer) obj, ((Integer) obj2).intValue());
                    return ContactUsConsultantBottomSheet$lambda$55;
                }
            });
        }
    }
}
