package com.moneyfarm.ds.composables;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.text.BasicTextFieldKt;
import androidx.compose.foundation.text.KeyboardActionScope;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.foundation.text.selection.TextSelectionColors;
import androidx.compose.foundation.text.selection.TextSelectionColorsKt;
import androidx.compose.material.ContentColorKt;
import androidx.compose.material.IconButtonKt;
import androidx.compose.material.InteractiveComponentSizeKt;
import androidx.compose.material.SurfaceKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.focus.FocusChangedModifierKt;
import androidx.compose.ui.focus.FocusState;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.ImeAction;
import androidx.compose.ui.text.input.KeyboardType;
import androidx.compose.ui.text.input.PlatformImeOptions;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.tooling.preview.PreviewParameter;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import androidx.profileinstaller.ProfileVerifier;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmShapes;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.rudderstack.android.sdk.core.ReportManager;
import com.salesforce.marketingcloud.analytics.stats.b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.zetetic.database.sqlcipher.SQLiteDatabase;
import okhttp3.internal.ws.WebSocketProtocol;

/* compiled from: TextField.kt */
@Metadata(d1 = {"\u0000X\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000f\u001af\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000b2\u0015\b\u0002\u0010\f\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000b¢\u0006\u0002\b\rH\u0007¢\u0006\u0002\u0010\u000e\u001a\r\u0010\u000f\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u0010\u001aß\u0001\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u00192\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u001b\u001a\u00020\t2\u0015\b\u0002\u0010\u001c\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000b¢\u0006\u0002\b\r2\u0010\b\u0002\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000b2\u0013\b\u0002\u0010\u001e\u001a\r\u0012\u0004\u0012\u00020\u001f0\u000b¢\u0006\u0002\b\r2\u0015\b\u0002\u0010 \u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000b¢\u0006\u0002\b\r2\u0015\b\u0002\u0010!\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000b¢\u0006\u0002\b\rH\u0007¢\u0006\u0004\b\"\u0010#\u001a \u0010$\u001a\u00020\u00012\u0011\u0010%\u001a\r\u0012\u0004\u0012\u00020\u00010\u000b¢\u0006\u0002\b\rH\u0003¢\u0006\u0002\u0010&\u001aÊ\u0001\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020'2\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u00192\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u001b\u001a\u00020\t2\u0015\b\u0002\u0010\u001c\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000b¢\u0006\u0002\b\r2\u0010\b\u0002\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000b2\u0015\b\u0002\u0010 \u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000b¢\u0006\u0002\b\r2\u0015\b\u0002\u0010!\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000b¢\u0006\u0002\b\rH\u0007¢\u0006\u0004\b(\u0010)\u001a\r\u0010*\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u0010\u001a\r\u0010+\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u0010\u001a$\u0010,\u001a\u00020\u00012\u0015\b\u0001\u0010\u001c\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000b¢\u0006\u0002\b\rH\u0001¢\u0006\u0002\u0010&\u001av\u0010-\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010.\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00152\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u001b\u001a\u00020\t2\u0015\b\u0002\u0010\u001c\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000b¢\u0006\u0002\b\rH\u0007¢\u0006\u0004\b/\u00100\u001a\r\u00101\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u0010\u001a\r\u00102\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u0010\u001a$\u00103\u001a\u00020\u00012\u0015\b\u0001\u0010\u001c\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000b¢\u0006\u0002\b\rH\u0001¢\u0006\u0002\u0010&¨\u00064²\u0006\n\u00105\u001a\u00020\tX\u008a\u008e\u0002²\u0006\n\u00105\u001a\u00020\tX\u008a\u008e\u0002²\u0006\n\u00105\u001a\u00020\tX\u008a\u008e\u0002²\u0006\n\u00106\u001a\u00020\u0003X\u008a\u008e\u0002²\u0006\n\u00105\u001a\u00020\tX\u008a\u008e\u0002²\u0006\n\u00106\u001a\u00020\u0003X\u008a\u008e\u0002"}, d2 = {"SearchTextField", "", "value", "", "onValueChange", "Lkotlin/Function1;", "modifier", "Landroidx/compose/ui/Modifier;", ReportManager.METADATA_GZIP_KEY_IS_ENABLED, "", "onSubmit", "Lkotlin/Function0;", "placeholderText", "Landroidx/compose/runtime/Composable;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "SearchTextFieldPreview", "(Landroidx/compose/runtime/Composer;I)V", "MfTextField", "maxLines", "", "keyboardType", "Landroidx/compose/ui/text/input/KeyboardType;", "imeAction", "Landroidx/compose/ui/text/input/ImeAction;", "visualTransformation", "Landroidx/compose/ui/text/input/VisualTransformation;", "hint", "hasError", "errorFooter", "onImeAction", "defaultBorderColor", "Landroidx/compose/ui/graphics/Color;", "leadingIcon", "trailingIcon", "MfTextField-WwzLCwM", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;IIILandroidx/compose/ui/text/input/VisualTransformation;Ljava/lang/String;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;III)V", "ErrorFooterProviders", "content", "(Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/ui/text/input/TextFieldValue;", "MfTextField-uWq5Gpg", "(Landroidx/compose/ui/text/input/TextFieldValue;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;IIILandroidx/compose/ui/text/input/VisualTransformation;Ljava/lang/String;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;III)V", "MfTextFieldPreview", "MfTextFieldHintPreview", "MfTextFieldErrorPreview", "MfLargeTextField", "lines", "MfLargeTextField-Dp13Hfc", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;IILjava/lang/String;ZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "MfLargeTextFieldPreview", "MfLargeTextFieldHintPreview", "MfLargeTextFieldErrorPreview", "designSystem_playStoreRelease", "isFocused", "text"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class TextFieldKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ErrorFooterProviders$lambda$44(Function2 function2, int i, Composer composer, int i2) {
        ErrorFooterProviders(function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MfLargeTextFieldErrorPreview$lambda$104(Function2 function2, int i, Composer composer, int i2) {
        MfLargeTextFieldErrorPreview(function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MfLargeTextFieldHintPreview$lambda$95(int i, Composer composer, int i2) {
        MfLargeTextFieldHintPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MfLargeTextFieldPreview$lambda$94(int i, Composer composer, int i2) {
        MfLargeTextFieldPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MfLargeTextField_Dp13Hfc$lambda$93(String str, Function1 function1, Modifier modifier, int i, int i2, String str2, boolean z, Function2 function2, int i3, int i4, Composer composer, int i5) {
        m12199MfLargeTextFieldDp13Hfc(str, function1, modifier, i, i2, str2, z, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), i4);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MfTextFieldErrorPreview$lambda$82(Function2 function2, int i, Composer composer, int i2) {
        MfTextFieldErrorPreview(function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MfTextFieldHintPreview$lambda$73(int i, Composer composer, int i2) {
        MfTextFieldHintPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MfTextFieldPreview$lambda$72(int i, Composer composer, int i2) {
        MfTextFieldPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MfTextField_WwzLCwM$lambda$43(String str, Function1 function1, Modifier modifier, int i, int i2, int i3, VisualTransformation visualTransformation, String str2, boolean z, Function2 function2, Function0 function0, Function2 function22, Function2 function23, Function2 function24, int i4, int i5, int i6, Composer composer, int i7) {
        m12200MfTextFieldWwzLCwM(str, function1, modifier, i, i2, i3, visualTransformation, str2, z, function2, function0, function22, function23, function24, composer, RecomposeScopeImplKt.updateChangedFlags(i4 | 1), RecomposeScopeImplKt.updateChangedFlags(i5), i6);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MfTextField_uWq5Gpg$lambda$71(TextFieldValue textFieldValue, Function1 function1, Modifier modifier, int i, int i2, int i3, VisualTransformation visualTransformation, String str, boolean z, Function2 function2, Function0 function0, Function2 function22, Function2 function23, int i4, int i5, int i6, Composer composer, int i7) {
        m12201MfTextFielduWq5Gpg(textFieldValue, function1, modifier, i, i2, i3, visualTransformation, str, z, function2, function0, function22, function23, composer, RecomposeScopeImplKt.updateChangedFlags(i4 | 1), RecomposeScopeImplKt.updateChangedFlags(i5), i6);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SearchTextField$lambda$16(String str, Function1 function1, Modifier modifier, boolean z, Function0 function0, Function2 function2, int i, int i2, Composer composer, int i3) {
        SearchTextField(str, function1, modifier, z, function0, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SearchTextFieldPreview$lambda$17(int i, Composer composer, int i2) {
        SearchTextFieldPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x031d  */
    /* JADX WARN: Removed duplicated region for block: B:78:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x007f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void SearchTextField(final String value, final Function1<? super String, Unit> onValueChange, Modifier modifier, boolean z, Function0<Unit> function0, Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        int i4;
        boolean z2;
        int i5;
        Function0<Unit> function02;
        int i6;
        Function2<? super Composer, ? super Integer, Unit> function22;
        Composer composer2;
        final Modifier modifier3;
        final boolean z3;
        final Function0<Unit> function03;
        final Function2<? super Composer, ? super Integer, Unit> function23;
        ScopeUpdateScope endRestartGroup;
        Modifier modifier4;
        long m12587getRegular0d7_KjU;
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(onValueChange, "onValueChange");
        Composer startRestartGroup = composer.startRestartGroup(-509602890);
        ComposerKt.sourceInformation(startRestartGroup, "C(SearchTextField)N(value,onValueChange,modifier,enabled,onSubmit,placeholderText)64@2837L34,89@3779L50,91@3876L10,92@3934L6,95@4101L22,96@4184L7,98@4243L1923,65@2876L3323:TextField.kt#o4hur0");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changed(value) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changedInstance(onValueChange) ? 32 : 16;
        }
        int i7 = i2 & 4;
        if (i7 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            modifier2 = modifier;
            i3 |= startRestartGroup.changed(modifier2) ? 256 : 128;
            i4 = i2 & 8;
            if (i4 == 0) {
                i3 |= 3072;
            } else if ((i & 3072) == 0) {
                z2 = z;
                i3 |= startRestartGroup.changed(z2) ? 2048 : 1024;
                i5 = i2 & 16;
                if (i5 != 0) {
                    i3 |= 24576;
                } else if ((i & 24576) == 0) {
                    function02 = function0;
                    i3 |= startRestartGroup.changedInstance(function02) ? 16384 : 8192;
                    i6 = i2 & 32;
                    if (i6 == 0) {
                        i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                    } else if ((196608 & i) == 0) {
                        function22 = function2;
                        i3 |= startRestartGroup.changedInstance(function22) ? 131072 : 65536;
                        if (!startRestartGroup.shouldExecute((i3 & 74899) != 74898, i3 & 1)) {
                            composer2 = startRestartGroup;
                            composer2.skipToGroupEnd();
                            modifier3 = modifier2;
                            z3 = z2;
                            function03 = function02;
                            function23 = function22;
                        } else {
                            Modifier.Companion companion = i7 != 0 ? Modifier.INSTANCE : modifier2;
                            if (i4 != 0) {
                                z2 = true;
                            }
                            final Function0<Unit> function04 = i5 != 0 ? null : function02;
                            final Function2<? super Composer, ? super Integer, Unit> function24 = i6 != 0 ? null : function22;
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-509602890, i3, -1, "com.moneyfarm.ds.composables.SearchTextField (TextField.kt:63)");
                            }
                            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -102095688, "CC(remember):TextField.kt#9igjgp");
                            Object rememberedValue = startRestartGroup.rememberedValue();
                            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                                rememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                                startRestartGroup.updateRememberedValue(rememberedValue);
                            }
                            final MutableState mutableState = (MutableState) rememberedValue;
                            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                            if (function24 != null) {
                                startRestartGroup.startReplaceGroup(1130197696);
                                ComposerKt.sourceInformation(startRestartGroup, "73@3253L2");
                                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -102082408, "CC(remember):TextField.kt#9igjgp");
                                Object rememberedValue2 = startRestartGroup.rememberedValue();
                                if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                    rememberedValue2 = new Function1() { // from class: com.moneyfarm.ds.composables.TextFieldKt$$ExternalSyntheticLambda34
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            Unit SearchTextField$lambda$4$lambda$3;
                                            SearchTextField$lambda$4$lambda$3 = TextFieldKt.SearchTextField$lambda$4$lambda$3((SemanticsPropertyReceiver) obj);
                                            return SearchTextField$lambda$4$lambda$3;
                                        }
                                    };
                                    startRestartGroup.updateRememberedValue(rememberedValue2);
                                }
                                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                                modifier4 = SemanticsModifierKt.semantics(companion, true, (Function1) rememberedValue2);
                                startRestartGroup.endReplaceGroup();
                            } else {
                                startRestartGroup.startReplaceGroup(1130431436);
                                startRestartGroup.endReplaceGroup();
                                modifier4 = companion;
                            }
                            Modifier.Companion companion2 = Modifier.INSTANCE;
                            float m8848constructorimpl = Dp.m8848constructorimpl(1);
                            if (SearchTextField$lambda$1(mutableState)) {
                                startRestartGroup.startReplaceGroup(-102073412);
                                ComposerKt.sourceInformation(startRestartGroup, "82@3507L6");
                                m12587getRegular0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getInterface().getNeutral().m12588getStrong0d7_KjU();
                                startRestartGroup.endReplaceGroup();
                            } else {
                                startRestartGroup.startReplaceGroup(-102070691);
                                ComposerKt.sourceInformation(startRestartGroup, "83@3592L6");
                                m12587getRegular0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getInterface().getNeutral().m12587getRegular0d7_KjU();
                                startRestartGroup.endReplaceGroup();
                            }
                            Modifier border = BorderKt.border(companion2, BorderStrokeKt.m676BorderStrokecXLIe8U(m8848constructorimpl, m12587getRegular0d7_KjU), new MoneyfarmShapes(null, null, null, null, 15, null).getSmall());
                            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -102065528, "CC(remember):TextField.kt#9igjgp");
                            Object rememberedValue3 = startRestartGroup.rememberedValue();
                            if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                                rememberedValue3 = new Function1() { // from class: com.moneyfarm.ds.composables.TextFieldKt$$ExternalSyntheticLambda35
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        Unit SearchTextField$lambda$6$lambda$5;
                                        SearchTextField$lambda$6$lambda$5 = TextFieldKt.SearchTextField$lambda$6$lambda$5(MutableState.this, (FocusState) obj);
                                        return SearchTextField$lambda$6$lambda$5;
                                    }
                                };
                                startRestartGroup.updateRememberedValue(rememberedValue3);
                            }
                            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                            Modifier then = modifier4.then(FocusChangedModifierKt.onFocusChanged(border, (Function1) rememberedValue3));
                            TextStyle m8295copyp1EtxEg$default = TextStyle.m8295copyp1EtxEg$default(MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, 6).getBody1(), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getText().getParagraph().m12679getRegular0d7_KjU(), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null);
                            KeyboardOptions keyboardOptions = new KeyboardOptions(0, (Boolean) null, 0, ImeAction.INSTANCE.m8470getSearcheUduSuo(), (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 119, (DefaultConstructorMarker) null);
                            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -102055252, "CC(remember):TextField.kt#9igjgp");
                            boolean z4 = (57344 & i3) == 16384;
                            Object rememberedValue4 = startRestartGroup.rememberedValue();
                            if (z4 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                                rememberedValue4 = new Function1() { // from class: com.moneyfarm.ds.composables.TextFieldKt$$ExternalSyntheticLambda36
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        Unit SearchTextField$lambda$8$lambda$7;
                                        SearchTextField$lambda$8$lambda$7 = TextFieldKt.SearchTextField$lambda$8$lambda$7(Function0.this, (KeyboardActionScope) obj);
                                        return SearchTextField$lambda$8$lambda$7;
                                    }
                                };
                                startRestartGroup.updateRememberedValue(rememberedValue4);
                            }
                            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                            KeyboardActions keyboardActions = new KeyboardActions(null, null, null, null, (Function1) rememberedValue4, null, 47, null);
                            ProvidableCompositionLocal<TextSelectionColors> localTextSelectionColors = TextSelectionColorsKt.getLocalTextSelectionColors();
                            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                            Object consume = startRestartGroup.consume(localTextSelectionColors);
                            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                            SolidColor solidColor = new SolidColor(((TextSelectionColors) consume).getHandleColor(), null);
                            ComposableLambda rememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(1714605043, true, new Function3() { // from class: com.moneyfarm.ds.composables.TextFieldKt$$ExternalSyntheticLambda37
                                @Override // kotlin.jvm.functions.Function3
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    Unit SearchTextField$lambda$15;
                                    SearchTextField$lambda$15 = TextFieldKt.SearchTextField$lambda$15(value, function24, onValueChange, (Function2) obj, (Composer) obj2, ((Integer) obj3).intValue());
                                    return SearchTextField$lambda$15;
                                }
                            }, startRestartGroup, 54);
                            int i8 = (i3 & 14) | 102236160 | (i3 & b.p) | (i3 & 7168);
                            Modifier modifier5 = companion;
                            Function0<Unit> function05 = function04;
                            Function2<? super Composer, ? super Integer, Unit> function25 = function24;
                            boolean z5 = z2;
                            composer2 = startRestartGroup;
                            BasicTextFieldKt.BasicTextField(value, onValueChange, then, z5, false, m8295copyp1EtxEg$default, keyboardOptions, keyboardActions, true, 0, 0, (VisualTransformation) null, (Function1<? super TextLayoutResult, Unit>) null, (MutableInteractionSource) null, (Brush) solidColor, (Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit>) rememberComposableLambda, composer2, i8, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 15888);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            z3 = z5;
                            modifier3 = modifier5;
                            function23 = function25;
                            function03 = function05;
                        }
                        endRestartGroup = composer2.endRestartGroup();
                        if (endRestartGroup != null) {
                            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.TextFieldKt$$ExternalSyntheticLambda38
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    Unit SearchTextField$lambda$16;
                                    SearchTextField$lambda$16 = TextFieldKt.SearchTextField$lambda$16(value, onValueChange, modifier3, z3, function03, function23, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                                    return SearchTextField$lambda$16;
                                }
                            });
                            return;
                        }
                        return;
                    }
                    function22 = function2;
                    if (!startRestartGroup.shouldExecute((i3 & 74899) != 74898, i3 & 1)) {
                    }
                    endRestartGroup = composer2.endRestartGroup();
                    if (endRestartGroup != null) {
                    }
                }
                function02 = function0;
                i6 = i2 & 32;
                if (i6 == 0) {
                }
                function22 = function2;
                if (!startRestartGroup.shouldExecute((i3 & 74899) != 74898, i3 & 1)) {
                }
                endRestartGroup = composer2.endRestartGroup();
                if (endRestartGroup != null) {
                }
            }
            z2 = z;
            i5 = i2 & 16;
            if (i5 != 0) {
            }
            function02 = function0;
            i6 = i2 & 32;
            if (i6 == 0) {
            }
            function22 = function2;
            if (!startRestartGroup.shouldExecute((i3 & 74899) != 74898, i3 & 1)) {
            }
            endRestartGroup = composer2.endRestartGroup();
            if (endRestartGroup != null) {
            }
        }
        modifier2 = modifier;
        i4 = i2 & 8;
        if (i4 == 0) {
        }
        z2 = z;
        i5 = i2 & 16;
        if (i5 != 0) {
        }
        function02 = function0;
        i6 = i2 & 32;
        if (i6 == 0) {
        }
        function22 = function2;
        if (!startRestartGroup.shouldExecute((i3 & 74899) != 74898, i3 & 1)) {
        }
        endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
        }
    }

    private static final boolean SearchTextField$lambda$1(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void SearchTextField$lambda$2(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SearchTextField$lambda$4$lambda$3(SemanticsPropertyReceiver semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SearchTextField$lambda$6$lambda$5(MutableState mutableState, FocusState focusState) {
        Intrinsics.checkNotNullParameter(focusState, "focusState");
        SearchTextField$lambda$2(mutableState, focusState.isFocused());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SearchTextField$lambda$8$lambda$7(Function0 function0, KeyboardActionScope KeyboardActions) {
        Intrinsics.checkNotNullParameter(KeyboardActions, "$this$KeyboardActions");
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SearchTextField$lambda$15(String str, final Function2 function2, final Function1 function1, Function2 innerTextField, Composer composer, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(innerTextField, "innerTextField");
        ComposerKt.sourceInformation(composer, "CN(innerTextField)99@4275L1881:TextField.kt#o4hur0");
        if ((i & 6) == 0) {
            i2 = i | (composer.changedInstance(innerTextField) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (!composer.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1714605043, i2, -1, "com.moneyfarm.ds.composables.SearchTextField.<anonymous> (TextField.kt:99)");
            }
            Modifier m1221padding3ABfNKs = PaddingKt.m1221padding3ABfNKs(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12344getSD9Ej5fM());
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical m1080spacedBy0680j_4 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM());
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(m1080spacedBy0680j_4, centerVertically, composer, 54);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, m1221padding3ABfNKs);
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
            Updater.m5404setimpl(m5397constructorimpl, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
            }
            Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -1989020918, "C109@4754L6,105@4540L265,112@4823L572:TextField.kt#o4hur0");
            UniconKt.m12227UniconfWhpE4E(HugeIcons.INSTANCE.getIcon("search-01"), null, SizeKt.m1273size3ABfNKs(Modifier.INSTANCE, Dimens.IconSize.INSTANCE.m12335getUniconDefaultD9Ej5fM()), MoneyfarmTheme.INSTANCE.getColors(composer, 6).getInterface().getNeutral().m12588getStrong0d7_KjU(), false, 0, composer, 432, 48);
            Modifier weight = rowScopeInstance.weight(Modifier.INSTANCE, 1.0f, true);
            ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer, weight);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor2);
            } else {
                composer.useNode();
            }
            Composer m5397constructorimpl2 = Updater.m5397constructorimpl(composer);
            Updater.m5404setimpl(m5397constructorimpl2, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl2.getInserting() || !Intrinsics.areEqual(m5397constructorimpl2.rememberedValue(), Integer.valueOf(hashCode2))) {
                m5397constructorimpl2.updateRememberedValue(Integer.valueOf(hashCode2));
                m5397constructorimpl2.apply(Integer.valueOf(hashCode2), setCompositeKeyHash2);
            }
            Updater.m5404setimpl(m5397constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 2070308209, "C123@5361L16:TextField.kt#o4hur0");
            String str2 = str;
            if (str2.length() != 0 || function2 == null) {
                composer.startReplaceGroup(2065454693);
            } else {
                composer.startReplaceGroup(2070353189);
                ComposerKt.sourceInformation(composer, "116@5075L10,117@5157L6,119@5245L73,114@4950L368");
                CompositionLocalKt.CompositionLocalProvider(TextKt.getLocalTextStyle().provides(TextStyle.m8295copyp1EtxEg$default(MoneyfarmTheme.INSTANCE.getTypography(composer, 6).getBody1(), MoneyfarmTheme.INSTANCE.getColors(composer, 6).getText().getParagraph().m12677getLight0d7_KjU(), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null)), ComposableLambdaKt.rememberComposableLambda(-854514120, true, new Function2() { // from class: com.moneyfarm.ds.composables.TextFieldKt$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit SearchTextField$lambda$15$lambda$14$lambda$10$lambda$9;
                        SearchTextField$lambda$15$lambda$14$lambda$10$lambda$9 = TextFieldKt.SearchTextField$lambda$15$lambda$14$lambda$10$lambda$9(Function2.this, (Composer) obj, ((Integer) obj2).intValue());
                        return SearchTextField$lambda$15$lambda$14$lambda$10$lambda$9;
                    }
                }, composer, 54), composer, ProvidedValue.$stable | 48);
            }
            composer.endReplaceGroup();
            innerTextField.invoke(composer, Integer.valueOf(i2 & 14));
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (str2.length() <= 0) {
                composer.startReplaceGroup(-1993575253);
            } else {
                composer.startReplaceGroup(-1988158902);
                ComposerKt.sourceInformation(composer, "129@5590L534,127@5459L665");
                CompositionLocalKt.CompositionLocalProvider(InteractiveComponentSizeKt.getLocalMinimumInteractiveComponentEnforcement().provides(false), ComposableLambdaKt.rememberComposableLambda(-964424846, true, new Function2() { // from class: com.moneyfarm.ds.composables.TextFieldKt$$ExternalSyntheticLambda14
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit SearchTextField$lambda$15$lambda$14$lambda$13;
                        SearchTextField$lambda$15$lambda$14$lambda$13 = TextFieldKt.SearchTextField$lambda$15$lambda$14$lambda$13(Function1.this, (Composer) obj, ((Integer) obj2).intValue());
                        return SearchTextField$lambda$15$lambda$14$lambda$13;
                    }
                }, composer, 54), composer, ProvidedValue.$stable | 48);
            }
            composer.endReplaceGroup();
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
    public static final Unit SearchTextField$lambda$15$lambda$14$lambda$10$lambda$9(Function2 function2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C120@5275L17:TextField.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-854514120, i, -1, "com.moneyfarm.ds.composables.SearchTextField.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TextField.kt:120)");
            }
            function2.invoke(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SearchTextField$lambda$15$lambda$14$lambda$13(final Function1 function1, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C131@5666L21,130@5616L486:TextField.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-964424846, i, -1, "com.moneyfarm.ds.composables.SearchTextField.<anonymous>.<anonymous>.<anonymous> (TextField.kt:130)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, 900661383, "CC(remember):TextField.kt#9igjgp");
            boolean changed = composer.changed(function1);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.ds.composables.TextFieldKt$$ExternalSyntheticLambda33
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit SearchTextField$lambda$15$lambda$14$lambda$13$lambda$12$lambda$11;
                        SearchTextField$lambda$15$lambda$14$lambda$13$lambda$12$lambda$11 = TextFieldKt.SearchTextField$lambda$15$lambda$14$lambda$13$lambda$12$lambda$11(Function1.this);
                        return SearchTextField$lambda$15$lambda$14$lambda$13$lambda$12$lambda$11;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            IconButtonKt.IconButton((Function0) rememberedValue, null, false, null, ComposableSingletons$TextFieldKt.INSTANCE.getLambda$1006010894$designSystem_playStoreRelease(), composer, 24576, 14);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SearchTextField$lambda$15$lambda$14$lambda$13$lambda$12$lambda$11(Function1 function1) {
        function1.invoke("");
        return Unit.INSTANCE;
    }

    public static final void SearchTextFieldPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-846517038);
        ComposerKt.sourceInformation(startRestartGroup, "C(SearchTextFieldPreview)151@6345L406:TextField.kt#o4hur0");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-846517038, i, -1, "com.moneyfarm.ds.composables.SearchTextFieldPreview (TextField.kt:151)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$TextFieldKt.INSTANCE.getLambda$1223140822$designSystem_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.TextFieldKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit SearchTextFieldPreview$lambda$17;
                    SearchTextFieldPreview$lambda$17 = TextFieldKt.SearchTextFieldPreview$lambda$17(i, (Composer) obj, ((Integer) obj2).intValue());
                    return SearchTextFieldPreview$lambda$17;
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x04f8  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0513  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0572  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0599  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x05c0  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x05e7  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0610  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0639  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x06c8  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x071b  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0750  */
    /* JADX WARN: Removed duplicated region for block: B:160:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:162:0x06f8  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x063b  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0612  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x05e9  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x05c2  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x059b  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0574  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0516  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x04b3  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x041a  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0323  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x02af  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0735  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0313  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x031f  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x03f4  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0490  */
    /* renamed from: MfTextField-WwzLCwM, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m12200MfTextFieldWwzLCwM(final String value, final Function1<? super String, Unit> onValueChange, Modifier modifier, int i, int i2, int i3, VisualTransformation visualTransformation, String str, boolean z, Function2<? super Composer, ? super Integer, Unit> function2, Function0<Unit> function0, Function2<? super Composer, ? super Integer, Color> function22, Function2<? super Composer, ? super Integer, Unit> function23, Function2<? super Composer, ? super Integer, Unit> function24, Composer composer, final int i4, final int i5, final int i6) {
        int i7;
        Modifier modifier2;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        VisualTransformation visualTransformation2;
        int i15;
        final String str2;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        Composer composer2;
        final boolean z2;
        final Function2<? super Composer, ? super Integer, Unit> function25;
        final int i26;
        final int i27;
        final int i28;
        final VisualTransformation visualTransformation3;
        final Modifier modifier3;
        final Function0<Unit> function02;
        final Function2<? super Composer, ? super Integer, Color> function26;
        final Function2<? super Composer, ? super Integer, Unit> function27;
        final Function2<? super Composer, ? super Integer, Unit> function28;
        ScopeUpdateScope endRestartGroup;
        int m8525getTextPjHm6EE;
        int m8465getDoneeUduSuo;
        TextFieldKt$MfTextField$1 textFieldKt$MfTextField$1;
        Function2<? super Composer, ? super Integer, Unit> function29;
        int i29;
        Function2<? super Composer, ? super Integer, Unit> function210;
        boolean z3;
        final Function0<Unit> function03;
        Function2<? super Composer, ? super Integer, Color> function211;
        VisualTransformation visualTransformation4;
        Function2<? super Composer, ? super Integer, Unit> function212;
        Object rememberedValue;
        Function2<? super Composer, ? super Integer, Unit> function213;
        int hashCode;
        Composer m5397constructorimpl;
        long m6114unboximpl;
        long m12638getRegular0d7_KjU;
        Object rememberedValue2;
        boolean z4;
        Object rememberedValue3;
        boolean z5;
        Object rememberedValue4;
        boolean z6;
        Object rememberedValue5;
        boolean z7;
        Object rememberedValue6;
        boolean z8;
        Object rememberedValue7;
        boolean z9;
        Object rememberedValue8;
        Function2<? super Composer, ? super Integer, Unit> function214;
        int i30;
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(onValueChange, "onValueChange");
        Composer startRestartGroup = composer.startRestartGroup(-701901351);
        ComposerKt.sourceInformation(startRestartGroup, "C(MfTextField)N(value,onValueChange,modifier,maxLines,keyboardType:c#ui.text.input.KeyboardType,imeAction:c#ui.text.input.ImeAction,visualTransformation,hint,hasError,errorFooter,onImeAction,defaultBorderColor,leadingIcon,trailingIcon)184@7567L34,186@7607L3760:TextField.kt#o4hur0");
        if ((i4 & 6) == 0) {
            i7 = (startRestartGroup.changed(value) ? 4 : 2) | i4;
        } else {
            i7 = i4;
        }
        if ((i4 & 48) == 0) {
            i7 |= startRestartGroup.changedInstance(onValueChange) ? 32 : 16;
        }
        int i31 = i6 & 4;
        if (i31 != 0) {
            i7 |= 384;
        } else if ((i4 & 384) == 0) {
            modifier2 = modifier;
            i7 |= startRestartGroup.changed(modifier2) ? 256 : 128;
            i8 = i6 & 8;
            if (i8 == 0) {
                i7 |= 3072;
            } else if ((i4 & 3072) == 0) {
                i9 = i;
                i7 |= startRestartGroup.changed(i9) ? 2048 : 1024;
                i10 = i6 & 16;
                if (i10 != 0) {
                    i7 |= 24576;
                } else if ((i4 & 24576) == 0) {
                    i11 = i2;
                    i7 |= startRestartGroup.changed(i11) ? 16384 : 8192;
                    i12 = i6 & 32;
                    if (i12 == 0) {
                        i7 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                        i13 = i3;
                    } else {
                        i13 = i3;
                        if ((i4 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                            i7 |= startRestartGroup.changed(i13) ? 131072 : 65536;
                        }
                    }
                    i14 = i6 & 64;
                    if (i14 == 0) {
                        i7 |= 1572864;
                        visualTransformation2 = visualTransformation;
                    } else {
                        visualTransformation2 = visualTransformation;
                        if ((i4 & 1572864) == 0) {
                            i7 |= startRestartGroup.changed(visualTransformation2) ? 1048576 : 524288;
                        }
                    }
                    i15 = i6 & 128;
                    if (i15 == 0) {
                        i7 |= 12582912;
                        str2 = str;
                    } else {
                        str2 = str;
                        if ((i4 & 12582912) == 0) {
                            i7 |= startRestartGroup.changed(str2) ? 8388608 : 4194304;
                        }
                    }
                    i16 = i6 & 256;
                    if (i16 == 0) {
                        i7 |= 100663296;
                    } else if ((i4 & 100663296) == 0) {
                        i7 |= startRestartGroup.changed(z) ? AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL : 33554432;
                    }
                    i17 = i6 & 512;
                    if (i17 == 0) {
                        i7 |= 805306368;
                    } else if ((i4 & 805306368) == 0) {
                        i18 = i17;
                        i7 |= startRestartGroup.changedInstance(function2) ? SQLiteDatabase.ENABLE_WRITE_AHEAD_LOGGING : SQLiteDatabase.CREATE_IF_NECESSARY;
                        i19 = i6 & 1024;
                        if (i19 != 0) {
                            i21 = i5 | 6;
                            i20 = i19;
                        } else if ((i5 & 6) == 0) {
                            i20 = i19;
                            i21 = i5 | (startRestartGroup.changedInstance(function0) ? 4 : 2);
                        } else {
                            i20 = i19;
                            i21 = i5;
                        }
                        if ((i5 & 48) == 0) {
                            if ((i6 & 2048) == 0 && startRestartGroup.changedInstance(function22)) {
                                i30 = 32;
                                i21 |= i30;
                            }
                            i30 = 16;
                            i21 |= i30;
                        }
                        int i32 = i21;
                        i22 = i6 & 4096;
                        if (i22 != 0) {
                            i23 = i32 | 384;
                        } else {
                            int i33 = i32;
                            if ((i5 & 384) == 0) {
                                i33 |= startRestartGroup.changedInstance(function23) ? 256 : 128;
                            }
                            i23 = i33;
                        }
                        i24 = i6 & 8192;
                        if (i24 != 0) {
                            i25 = i23 | 3072;
                        } else {
                            int i34 = i23;
                            if ((i5 & 3072) == 0) {
                                i25 = i34 | (startRestartGroup.changedInstance(function24) ? 2048 : 1024);
                            } else {
                                i25 = i34;
                            }
                        }
                        if (startRestartGroup.shouldExecute((i7 & 306783379) == 306783378 || (i25 & 1171) != 1170, i7 & 1)) {
                            startRestartGroup.startDefaults();
                            ComposerKt.sourceInformation(startRestartGroup, "");
                            if ((i4 & 1) != 0 && !startRestartGroup.getDefaultsInvalid()) {
                                startRestartGroup.skipToGroupEnd();
                                if ((i6 & 2048) != 0) {
                                    i25 &= -113;
                                }
                                z3 = z;
                                function210 = function2;
                                function03 = function0;
                                function29 = function23;
                                i29 = i9;
                                m8525getTextPjHm6EE = i11;
                                m8465getDoneeUduSuo = i13;
                                visualTransformation4 = visualTransformation2;
                                function211 = function22;
                            } else {
                                if (i31 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                int i35 = i8 != 0 ? Integer.MAX_VALUE : i9;
                                m8525getTextPjHm6EE = i10 != 0 ? KeyboardType.INSTANCE.m8525getTextPjHm6EE() : i11;
                                m8465getDoneeUduSuo = i12 != 0 ? ImeAction.INSTANCE.m8465getDoneeUduSuo() : i13;
                                if (i14 != 0) {
                                    visualTransformation2 = VisualTransformation.INSTANCE.getNone();
                                }
                                if (i15 != 0) {
                                    str2 = null;
                                }
                                boolean z10 = i16 != 0 ? false : z;
                                Function2<? super Composer, ? super Integer, Unit> function215 = i18 != 0 ? null : function2;
                                Function0<Unit> function04 = i20 != 0 ? null : function0;
                                if ((i6 & 2048) != 0) {
                                    textFieldKt$MfTextField$1 = new Function2<Composer, Integer, Color>() { // from class: com.moneyfarm.ds.composables.TextFieldKt$MfTextField$1
                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Color invoke(Composer composer3, Integer num) {
                                            return Color.m6094boximpl(m12202invokeWaAFU9c(composer3, num.intValue()));
                                        }

                                        /* renamed from: invoke-WaAFU9c, reason: not valid java name */
                                        public final long m12202invokeWaAFU9c(Composer composer3, int i36) {
                                            composer3.startReplaceGroup(-1343145800);
                                            ComposerKt.sourceInformation(composer3, "C180@7402L6:TextField.kt#o4hur0");
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(-1343145800, i36, -1, "com.moneyfarm.ds.composables.MfTextField.<anonymous> (TextField.kt:180)");
                                            }
                                            long m12587getRegular0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer3, 6).getInterface().getNeutral().m12587getRegular0d7_KjU();
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                            }
                                            composer3.endReplaceGroup();
                                            return m12587getRegular0d7_KjU;
                                        }
                                    };
                                    i25 &= -113;
                                } else {
                                    textFieldKt$MfTextField$1 = function22;
                                }
                                function29 = i22 != 0 ? null : function23;
                                Function2<? super Composer, ? super Integer, Unit> function216 = function215;
                                i29 = i35;
                                function210 = function216;
                                z3 = z10;
                                function03 = function04;
                                function211 = textFieldKt$MfTextField$1;
                                visualTransformation4 = visualTransformation2;
                                if (i24 != 0) {
                                    function212 = null;
                                    int i36 = i25;
                                    Modifier modifier4 = modifier2;
                                    startRestartGroup.endDefaults();
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-701901351, i7, i36, "com.moneyfarm.ds.composables.MfTextField (TextField.kt:183)");
                                    }
                                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -217310245, "CC(remember):TextField.kt#9igjgp");
                                    rememberedValue = startRestartGroup.rememberedValue();
                                    if (rememberedValue != Composer.INSTANCE.getEmpty()) {
                                        function213 = function210;
                                        rememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                                        startRestartGroup.updateRememberedValue(rememberedValue);
                                    } else {
                                        function213 = function210;
                                    }
                                    final MutableState mutableState = (MutableState) rememberedValue;
                                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                                    Arrangement.HorizontalOrVertical m1080spacedBy0680j_4 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12348getXxsD9Ej5fM());
                                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                                    Modifier.Companion companion = Modifier.INSTANCE;
                                    int i37 = i7;
                                    MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(m1080spacedBy0680j_4, Alignment.INSTANCE.getStart(), startRestartGroup, 6);
                                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                    hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                                    CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
                                    Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, companion);
                                    Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                                    final String str3 = str2;
                                    int i38 = i29;
                                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                    if (!(startRestartGroup.getApplier() instanceof Applier)) {
                                        ComposablesKt.invalidApplier();
                                    }
                                    startRestartGroup.startReusableNode();
                                    if (!startRestartGroup.getInserting()) {
                                        startRestartGroup.createNode(constructor);
                                    } else {
                                        startRestartGroup.useNode();
                                    }
                                    m5397constructorimpl = Updater.m5397constructorimpl(startRestartGroup);
                                    Updater.m5404setimpl(m5397constructorimpl, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                    Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                    if (!m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                                        m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                                        m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
                                    }
                                    Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                                    ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -838223915, "C192@7827L10,193@7889L6,197@8031L6,211@8716L50,214@8975L7,257@10956L25,259@11058L25,258@11008L25,260@11114L25,262@11220L25,261@11166L25,215@9025L1758,189@7702L3567:TextField.kt#o4hur0");
                                    TextStyle m8295copyp1EtxEg$default = TextStyle.m8295copyp1EtxEg$default(MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, 6).getBody1(), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getText().getLabel().m12666getRegular0d7_KjU(), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null);
                                    Modifier clip = ClipKt.clip(SizeKt.fillMaxWidth$default(modifier4, 0.0f, 1, null), MoneyfarmTheme.INSTANCE.getShapes(startRestartGroup, 6).getSmall());
                                    float m8848constructorimpl = Dp.m8848constructorimpl(1);
                                    if (!z3) {
                                        startRestartGroup.startReplaceGroup(-858309367);
                                        ComposerKt.sourceInformation(startRestartGroup, "202@8220L6");
                                        m6114unboximpl = MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getInterface().getFeedback().getNegative().m12548getStrong0d7_KjU();
                                        startRestartGroup.endReplaceGroup();
                                    } else if (MfTextField_WwzLCwM$lambda$19(mutableState)) {
                                        startRestartGroup.startReplaceGroup(-858306487);
                                        ComposerKt.sourceInformation(startRestartGroup, "203@8320L6");
                                        m6114unboximpl = MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getInterface().getNeutral().m12588getStrong0d7_KjU();
                                        startRestartGroup.endReplaceGroup();
                                    } else {
                                        startRestartGroup.startReplaceGroup(-858305097);
                                        ComposerKt.sourceInformation(startRestartGroup, "204@8390L20");
                                        m6114unboximpl = function211.invoke(startRestartGroup, Integer.valueOf((i36 >> 3) & 14)).m6114unboximpl();
                                        startRestartGroup.endReplaceGroup();
                                    }
                                    Modifier border = BorderKt.border(clip, BorderStrokeKt.m676BorderStrokecXLIe8U(m8848constructorimpl, m6114unboximpl), new MoneyfarmShapes(null, null, null, null, 15, null).getSmall());
                                    if (z3) {
                                        startRestartGroup.startReplaceGroup(-858295990);
                                        ComposerKt.sourceInformation(startRestartGroup, "210@8654L6");
                                        m12638getRegular0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getSpace().getSurface().m12638getRegular0d7_KjU();
                                    } else {
                                        startRestartGroup.startReplaceGroup(-858297589);
                                        ComposerKt.sourceInformation(startRestartGroup, "210@8588L6");
                                        m12638getRegular0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getInterface().getFeedback().getNegative().m12546getLightest0d7_KjU();
                                    }
                                    startRestartGroup.endReplaceGroup();
                                    Modifier m646backgroundbw27NRU$default = BackgroundKt.m646backgroundbw27NRU$default(border, m12638getRegular0d7_KjU, null, 2, null);
                                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -858294635, "CC(remember):TextField.kt#9igjgp");
                                    rememberedValue2 = startRestartGroup.rememberedValue();
                                    if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                        rememberedValue2 = new Function1() { // from class: com.moneyfarm.ds.composables.TextFieldKt$$ExternalSyntheticLambda39
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                Unit MfTextField_WwzLCwM$lambda$42$lambda$22$lambda$21;
                                                MfTextField_WwzLCwM$lambda$42$lambda$22$lambda$21 = TextFieldKt.MfTextField_WwzLCwM$lambda$42$lambda$22$lambda$21(MutableState.this, (FocusState) obj);
                                                return MfTextField_WwzLCwM$lambda$42$lambda$22$lambda$21;
                                            }
                                        };
                                        startRestartGroup.updateRememberedValue(rememberedValue2);
                                    }
                                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                                    Modifier onFocusChanged = FocusChangedModifierKt.onFocusChanged(m646backgroundbw27NRU$default, (Function1) rememberedValue2);
                                    VisualTransformation none = value.length() <= 0 ? visualTransformation4 : VisualTransformation.INSTANCE.getNone();
                                    ProvidableCompositionLocal<TextSelectionColors> localTextSelectionColors = TextSelectionColorsKt.getLocalTextSelectionColors();
                                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                                    Object consume = startRestartGroup.consume(localTextSelectionColors);
                                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                                    SolidColor solidColor = new SolidColor(((TextSelectionColors) consume).getHandleColor(), null);
                                    int i39 = m8525getTextPjHm6EE;
                                    int i40 = m8465getDoneeUduSuo;
                                    KeyboardOptions keyboardOptions = new KeyboardOptions(0, (Boolean) null, i39, i40, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 115, (DefaultConstructorMarker) null);
                                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -858222980, "CC(remember):TextField.kt#9igjgp");
                                    int i41 = i36 & 14;
                                    z4 = i41 != 4;
                                    rememberedValue3 = startRestartGroup.rememberedValue();
                                    if (!z4 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                                        rememberedValue3 = new Function1() { // from class: com.moneyfarm.ds.composables.TextFieldKt$$ExternalSyntheticLambda40
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                Unit MfTextField_WwzLCwM$lambda$42$lambda$24$lambda$23;
                                                MfTextField_WwzLCwM$lambda$42$lambda$24$lambda$23 = TextFieldKt.MfTextField_WwzLCwM$lambda$42$lambda$24$lambda$23(Function0.this, (KeyboardActionScope) obj);
                                                return MfTextField_WwzLCwM$lambda$42$lambda$24$lambda$23;
                                            }
                                        };
                                        startRestartGroup.updateRememberedValue(rememberedValue3);
                                    }
                                    Function1 function1 = (Function1) rememberedValue3;
                                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -858219716, "CC(remember):TextField.kt#9igjgp");
                                    z5 = i41 != 4;
                                    rememberedValue4 = startRestartGroup.rememberedValue();
                                    if (!z5 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                                        rememberedValue4 = new Function1() { // from class: com.moneyfarm.ds.composables.TextFieldKt$$ExternalSyntheticLambda41
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                Unit MfTextField_WwzLCwM$lambda$42$lambda$26$lambda$25;
                                                MfTextField_WwzLCwM$lambda$42$lambda$26$lambda$25 = TextFieldKt.MfTextField_WwzLCwM$lambda$42$lambda$26$lambda$25(Function0.this, (KeyboardActionScope) obj);
                                                return MfTextField_WwzLCwM$lambda$42$lambda$26$lambda$25;
                                            }
                                        };
                                        startRestartGroup.updateRememberedValue(rememberedValue4);
                                    }
                                    Function1 function12 = (Function1) rememberedValue4;
                                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -858221316, "CC(remember):TextField.kt#9igjgp");
                                    z6 = i41 != 4;
                                    rememberedValue5 = startRestartGroup.rememberedValue();
                                    if (!z6 || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                                        rememberedValue5 = new Function1() { // from class: com.moneyfarm.ds.composables.TextFieldKt$$ExternalSyntheticLambda42
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                Unit MfTextField_WwzLCwM$lambda$42$lambda$28$lambda$27;
                                                MfTextField_WwzLCwM$lambda$42$lambda$28$lambda$27 = TextFieldKt.MfTextField_WwzLCwM$lambda$42$lambda$28$lambda$27(Function0.this, (KeyboardActionScope) obj);
                                                return MfTextField_WwzLCwM$lambda$42$lambda$28$lambda$27;
                                            }
                                        };
                                        startRestartGroup.updateRememberedValue(rememberedValue5);
                                    }
                                    Function1 function13 = (Function1) rememberedValue5;
                                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -858217924, "CC(remember):TextField.kt#9igjgp");
                                    z7 = i41 != 4;
                                    rememberedValue6 = startRestartGroup.rememberedValue();
                                    if (!z7 || rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                                        rememberedValue6 = new Function1() { // from class: com.moneyfarm.ds.composables.TextFieldKt$$ExternalSyntheticLambda43
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                Unit MfTextField_WwzLCwM$lambda$42$lambda$30$lambda$29;
                                                MfTextField_WwzLCwM$lambda$42$lambda$30$lambda$29 = TextFieldKt.MfTextField_WwzLCwM$lambda$42$lambda$30$lambda$29(Function0.this, (KeyboardActionScope) obj);
                                                return MfTextField_WwzLCwM$lambda$42$lambda$30$lambda$29;
                                            }
                                        };
                                        startRestartGroup.updateRememberedValue(rememberedValue6);
                                    }
                                    Function1 function14 = (Function1) rememberedValue6;
                                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -858214532, "CC(remember):TextField.kt#9igjgp");
                                    z8 = i41 != 4;
                                    rememberedValue7 = startRestartGroup.rememberedValue();
                                    if (!z8 || rememberedValue7 == Composer.INSTANCE.getEmpty()) {
                                        rememberedValue7 = new Function1() { // from class: com.moneyfarm.ds.composables.TextFieldKt$$ExternalSyntheticLambda44
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                Unit MfTextField_WwzLCwM$lambda$42$lambda$32$lambda$31;
                                                MfTextField_WwzLCwM$lambda$42$lambda$32$lambda$31 = TextFieldKt.MfTextField_WwzLCwM$lambda$42$lambda$32$lambda$31(Function0.this, (KeyboardActionScope) obj);
                                                return MfTextField_WwzLCwM$lambda$42$lambda$32$lambda$31;
                                            }
                                        };
                                        startRestartGroup.updateRememberedValue(rememberedValue7);
                                    }
                                    Function1 function15 = (Function1) rememberedValue7;
                                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -858216260, "CC(remember):TextField.kt#9igjgp");
                                    z9 = i41 != 4;
                                    rememberedValue8 = startRestartGroup.rememberedValue();
                                    if (!z9 || rememberedValue8 == Composer.INSTANCE.getEmpty()) {
                                        rememberedValue8 = new Function1() { // from class: com.moneyfarm.ds.composables.TextFieldKt$$ExternalSyntheticLambda1
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                Unit MfTextField_WwzLCwM$lambda$42$lambda$34$lambda$33;
                                                MfTextField_WwzLCwM$lambda$42$lambda$34$lambda$33 = TextFieldKt.MfTextField_WwzLCwM$lambda$42$lambda$34$lambda$33(Function0.this, (KeyboardActionScope) obj);
                                                return MfTextField_WwzLCwM$lambda$42$lambda$34$lambda$33;
                                            }
                                        };
                                        startRestartGroup.updateRememberedValue(rememberedValue8);
                                    }
                                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                                    final Function2<? super Composer, ? super Integer, Unit> function217 = function212;
                                    final Function2<? super Composer, ? super Integer, Unit> function218 = function29;
                                    Function2<? super Composer, ? super Integer, Color> function219 = function211;
                                    Function2<? super Composer, ? super Integer, Unit> function220 = function213;
                                    Function0<Unit> function05 = function03;
                                    BasicTextFieldKt.BasicTextField(value, onValueChange, onFocusChanged, false, false, m8295copyp1EtxEg$default, keyboardOptions, new KeyboardActions(function1, function12, function13, function14, function15, (Function1) rememberedValue8), false, i38, 0, none, (Function1<? super TextLayoutResult, Unit>) null, (MutableInteractionSource) null, (Brush) solidColor, (Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(-858998330, true, new Function3() { // from class: com.moneyfarm.ds.composables.TextFieldKt$$ExternalSyntheticLambda2
                                        @Override // kotlin.jvm.functions.Function3
                                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                                            Unit MfTextField_WwzLCwM$lambda$42$lambda$40;
                                            MfTextField_WwzLCwM$lambda$42$lambda$40 = TextFieldKt.MfTextField_WwzLCwM$lambda$42$lambda$40(Function2.this, value, str3, function217, onValueChange, (Function2) obj, (Composer) obj2, ((Integer) obj3).intValue());
                                            return MfTextField_WwzLCwM$lambda$42$lambda$40;
                                        }
                                    }, startRestartGroup, 54), startRestartGroup, (i37 & WebSocketProtocol.PAYLOAD_SHORT) | ((i37 << 18) & 1879048192), ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 13592);
                                    composer2 = startRestartGroup;
                                    if (!z3) {
                                        composer2.startReplaceGroup(-858212184);
                                        ComposerKt.sourceInformation(composer2, "");
                                        function214 = function220;
                                        if (function214 == null) {
                                            composer2.startReplaceGroup(-834748290);
                                            composer2.endReplaceGroup();
                                        } else {
                                            composer2.startReplaceGroup(-834748289);
                                            ComposerKt.sourceInformation(composer2, "*266@11325L24");
                                            ErrorFooterProviders(function214, composer2, 0);
                                            Unit unit = Unit.INSTANCE;
                                            composer2.endReplaceGroup();
                                            Unit unit2 = Unit.INSTANCE;
                                        }
                                    } else {
                                        function214 = function220;
                                        composer2.startReplaceGroup(-845978721);
                                    }
                                    composer2.endReplaceGroup();
                                    ComposerKt.sourceInformationMarkerEnd(composer2);
                                    ComposerKt.sourceInformationMarkerEnd(composer2);
                                    composer2.endNode();
                                    ComposerKt.sourceInformationMarkerEnd(composer2);
                                    ComposerKt.sourceInformationMarkerEnd(composer2);
                                    ComposerKt.sourceInformationMarkerEnd(composer2);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                    function25 = function214;
                                    i26 = i38;
                                    visualTransformation3 = visualTransformation4;
                                    z2 = z3;
                                    modifier3 = modifier4;
                                    i27 = i39;
                                    i28 = i40;
                                    str2 = str3;
                                    function27 = function218;
                                    function28 = function217;
                                    function26 = function219;
                                    function02 = function05;
                                }
                            }
                            function212 = function24;
                            int i362 = i25;
                            Modifier modifier42 = modifier2;
                            startRestartGroup.endDefaults();
                            if (ComposerKt.isTraceInProgress()) {
                            }
                            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -217310245, "CC(remember):TextField.kt#9igjgp");
                            rememberedValue = startRestartGroup.rememberedValue();
                            if (rememberedValue != Composer.INSTANCE.getEmpty()) {
                            }
                            final MutableState mutableState2 = (MutableState) rememberedValue;
                            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                            Arrangement.HorizontalOrVertical m1080spacedBy0680j_42 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12348getXxsD9Ej5fM());
                            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                            Modifier.Companion companion2 = Modifier.INSTANCE;
                            int i372 = i7;
                            MeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(m1080spacedBy0680j_42, Alignment.INSTANCE.getStart(), startRestartGroup, 6);
                            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                            hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                            CompositionLocalMap currentCompositionLocalMap2 = startRestartGroup.getCurrentCompositionLocalMap();
                            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(startRestartGroup, companion2);
                            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                            final String str32 = str2;
                            int i382 = i29;
                            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                            if (!(startRestartGroup.getApplier() instanceof Applier)) {
                            }
                            startRestartGroup.startReusableNode();
                            if (!startRestartGroup.getInserting()) {
                            }
                            m5397constructorimpl = Updater.m5397constructorimpl(startRestartGroup);
                            Updater.m5404setimpl(m5397constructorimpl, columnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (!m5397constructorimpl.getInserting()) {
                            }
                            m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                            m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash2);
                            Updater.m5404setimpl(m5397constructorimpl, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -838223915, "C192@7827L10,193@7889L6,197@8031L6,211@8716L50,214@8975L7,257@10956L25,259@11058L25,258@11008L25,260@11114L25,262@11220L25,261@11166L25,215@9025L1758,189@7702L3567:TextField.kt#o4hur0");
                            TextStyle m8295copyp1EtxEg$default2 = TextStyle.m8295copyp1EtxEg$default(MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, 6).getBody1(), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getText().getLabel().m12666getRegular0d7_KjU(), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null);
                            Modifier clip2 = ClipKt.clip(SizeKt.fillMaxWidth$default(modifier42, 0.0f, 1, null), MoneyfarmTheme.INSTANCE.getShapes(startRestartGroup, 6).getSmall());
                            float m8848constructorimpl2 = Dp.m8848constructorimpl(1);
                            if (!z3) {
                            }
                            Modifier border2 = BorderKt.border(clip2, BorderStrokeKt.m676BorderStrokecXLIe8U(m8848constructorimpl2, m6114unboximpl), new MoneyfarmShapes(null, null, null, null, 15, null).getSmall());
                            if (z3) {
                            }
                            startRestartGroup.endReplaceGroup();
                            Modifier m646backgroundbw27NRU$default2 = BackgroundKt.m646backgroundbw27NRU$default(border2, m12638getRegular0d7_KjU, null, 2, null);
                            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -858294635, "CC(remember):TextField.kt#9igjgp");
                            rememberedValue2 = startRestartGroup.rememberedValue();
                            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            }
                            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                            Modifier onFocusChanged2 = FocusChangedModifierKt.onFocusChanged(m646backgroundbw27NRU$default2, (Function1) rememberedValue2);
                            if (value.length() <= 0) {
                            }
                            ProvidableCompositionLocal<TextSelectionColors> localTextSelectionColors2 = TextSelectionColorsKt.getLocalTextSelectionColors();
                            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                            Object consume2 = startRestartGroup.consume(localTextSelectionColors2);
                            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                            SolidColor solidColor2 = new SolidColor(((TextSelectionColors) consume2).getHandleColor(), null);
                            int i392 = m8525getTextPjHm6EE;
                            int i402 = m8465getDoneeUduSuo;
                            KeyboardOptions keyboardOptions2 = new KeyboardOptions(0, (Boolean) null, i392, i402, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 115, (DefaultConstructorMarker) null);
                            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -858222980, "CC(remember):TextField.kt#9igjgp");
                            int i412 = i362 & 14;
                            if (i412 != 4) {
                            }
                            rememberedValue3 = startRestartGroup.rememberedValue();
                            if (!z4) {
                            }
                            rememberedValue3 = new Function1() { // from class: com.moneyfarm.ds.composables.TextFieldKt$$ExternalSyntheticLambda40
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    Unit MfTextField_WwzLCwM$lambda$42$lambda$24$lambda$23;
                                    MfTextField_WwzLCwM$lambda$42$lambda$24$lambda$23 = TextFieldKt.MfTextField_WwzLCwM$lambda$42$lambda$24$lambda$23(Function0.this, (KeyboardActionScope) obj);
                                    return MfTextField_WwzLCwM$lambda$42$lambda$24$lambda$23;
                                }
                            };
                            startRestartGroup.updateRememberedValue(rememberedValue3);
                            Function1 function16 = (Function1) rememberedValue3;
                            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -858219716, "CC(remember):TextField.kt#9igjgp");
                            if (i412 != 4) {
                            }
                            rememberedValue4 = startRestartGroup.rememberedValue();
                            if (!z5) {
                            }
                            rememberedValue4 = new Function1() { // from class: com.moneyfarm.ds.composables.TextFieldKt$$ExternalSyntheticLambda41
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    Unit MfTextField_WwzLCwM$lambda$42$lambda$26$lambda$25;
                                    MfTextField_WwzLCwM$lambda$42$lambda$26$lambda$25 = TextFieldKt.MfTextField_WwzLCwM$lambda$42$lambda$26$lambda$25(Function0.this, (KeyboardActionScope) obj);
                                    return MfTextField_WwzLCwM$lambda$42$lambda$26$lambda$25;
                                }
                            };
                            startRestartGroup.updateRememberedValue(rememberedValue4);
                            Function1 function122 = (Function1) rememberedValue4;
                            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -858221316, "CC(remember):TextField.kt#9igjgp");
                            if (i412 != 4) {
                            }
                            rememberedValue5 = startRestartGroup.rememberedValue();
                            if (!z6) {
                            }
                            rememberedValue5 = new Function1() { // from class: com.moneyfarm.ds.composables.TextFieldKt$$ExternalSyntheticLambda42
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    Unit MfTextField_WwzLCwM$lambda$42$lambda$28$lambda$27;
                                    MfTextField_WwzLCwM$lambda$42$lambda$28$lambda$27 = TextFieldKt.MfTextField_WwzLCwM$lambda$42$lambda$28$lambda$27(Function0.this, (KeyboardActionScope) obj);
                                    return MfTextField_WwzLCwM$lambda$42$lambda$28$lambda$27;
                                }
                            };
                            startRestartGroup.updateRememberedValue(rememberedValue5);
                            Function1 function132 = (Function1) rememberedValue5;
                            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -858217924, "CC(remember):TextField.kt#9igjgp");
                            if (i412 != 4) {
                            }
                            rememberedValue6 = startRestartGroup.rememberedValue();
                            if (!z7) {
                            }
                            rememberedValue6 = new Function1() { // from class: com.moneyfarm.ds.composables.TextFieldKt$$ExternalSyntheticLambda43
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    Unit MfTextField_WwzLCwM$lambda$42$lambda$30$lambda$29;
                                    MfTextField_WwzLCwM$lambda$42$lambda$30$lambda$29 = TextFieldKt.MfTextField_WwzLCwM$lambda$42$lambda$30$lambda$29(Function0.this, (KeyboardActionScope) obj);
                                    return MfTextField_WwzLCwM$lambda$42$lambda$30$lambda$29;
                                }
                            };
                            startRestartGroup.updateRememberedValue(rememberedValue6);
                            Function1 function142 = (Function1) rememberedValue6;
                            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -858214532, "CC(remember):TextField.kt#9igjgp");
                            if (i412 != 4) {
                            }
                            rememberedValue7 = startRestartGroup.rememberedValue();
                            if (!z8) {
                            }
                            rememberedValue7 = new Function1() { // from class: com.moneyfarm.ds.composables.TextFieldKt$$ExternalSyntheticLambda44
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    Unit MfTextField_WwzLCwM$lambda$42$lambda$32$lambda$31;
                                    MfTextField_WwzLCwM$lambda$42$lambda$32$lambda$31 = TextFieldKt.MfTextField_WwzLCwM$lambda$42$lambda$32$lambda$31(Function0.this, (KeyboardActionScope) obj);
                                    return MfTextField_WwzLCwM$lambda$42$lambda$32$lambda$31;
                                }
                            };
                            startRestartGroup.updateRememberedValue(rememberedValue7);
                            Function1 function152 = (Function1) rememberedValue7;
                            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -858216260, "CC(remember):TextField.kt#9igjgp");
                            if (i412 != 4) {
                            }
                            rememberedValue8 = startRestartGroup.rememberedValue();
                            if (!z9) {
                            }
                            rememberedValue8 = new Function1() { // from class: com.moneyfarm.ds.composables.TextFieldKt$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    Unit MfTextField_WwzLCwM$lambda$42$lambda$34$lambda$33;
                                    MfTextField_WwzLCwM$lambda$42$lambda$34$lambda$33 = TextFieldKt.MfTextField_WwzLCwM$lambda$42$lambda$34$lambda$33(Function0.this, (KeyboardActionScope) obj);
                                    return MfTextField_WwzLCwM$lambda$42$lambda$34$lambda$33;
                                }
                            };
                            startRestartGroup.updateRememberedValue(rememberedValue8);
                            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                            final Function2 function2172 = function212;
                            final Function2 function2182 = function29;
                            Function2<? super Composer, ? super Integer, Color> function2192 = function211;
                            Function2<? super Composer, ? super Integer, Unit> function2202 = function213;
                            Function0<Unit> function052 = function03;
                            BasicTextFieldKt.BasicTextField(value, onValueChange, onFocusChanged2, false, false, m8295copyp1EtxEg$default2, keyboardOptions2, new KeyboardActions(function16, function122, function132, function142, function152, (Function1) rememberedValue8), false, i382, 0, none, (Function1<? super TextLayoutResult, Unit>) null, (MutableInteractionSource) null, (Brush) solidColor2, (Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(-858998330, true, new Function3() { // from class: com.moneyfarm.ds.composables.TextFieldKt$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function3
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    Unit MfTextField_WwzLCwM$lambda$42$lambda$40;
                                    MfTextField_WwzLCwM$lambda$42$lambda$40 = TextFieldKt.MfTextField_WwzLCwM$lambda$42$lambda$40(Function2.this, value, str32, function2172, onValueChange, (Function2) obj, (Composer) obj2, ((Integer) obj3).intValue());
                                    return MfTextField_WwzLCwM$lambda$42$lambda$40;
                                }
                            }, startRestartGroup, 54), startRestartGroup, (i372 & WebSocketProtocol.PAYLOAD_SHORT) | ((i372 << 18) & 1879048192), ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 13592);
                            composer2 = startRestartGroup;
                            if (!z3) {
                            }
                            composer2.endReplaceGroup();
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            composer2.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            if (ComposerKt.isTraceInProgress()) {
                            }
                            function25 = function214;
                            i26 = i382;
                            visualTransformation3 = visualTransformation4;
                            z2 = z3;
                            modifier3 = modifier42;
                            i27 = i392;
                            i28 = i402;
                            str2 = str32;
                            function27 = function2182;
                            function28 = function2172;
                            function26 = function2192;
                            function02 = function052;
                        } else {
                            composer2 = startRestartGroup;
                            composer2.skipToGroupEnd();
                            z2 = z;
                            function25 = function2;
                            i26 = i9;
                            i27 = i11;
                            i28 = i13;
                            visualTransformation3 = visualTransformation2;
                            modifier3 = modifier2;
                            function02 = function0;
                            function26 = function22;
                            function27 = function23;
                            function28 = function24;
                        }
                        endRestartGroup = composer2.endRestartGroup();
                        if (endRestartGroup != null) {
                            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.TextFieldKt$$ExternalSyntheticLambda3
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    Unit MfTextField_WwzLCwM$lambda$43;
                                    MfTextField_WwzLCwM$lambda$43 = TextFieldKt.MfTextField_WwzLCwM$lambda$43(value, onValueChange, modifier3, i26, i27, i28, visualTransformation3, str2, z2, function25, function02, function26, function27, function28, i4, i5, i6, (Composer) obj, ((Integer) obj2).intValue());
                                    return MfTextField_WwzLCwM$lambda$43;
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i18 = i17;
                    i19 = i6 & 1024;
                    if (i19 != 0) {
                    }
                    if ((i5 & 48) == 0) {
                    }
                    int i322 = i21;
                    i22 = i6 & 4096;
                    if (i22 != 0) {
                    }
                    i24 = i6 & 8192;
                    if (i24 != 0) {
                    }
                    if (startRestartGroup.shouldExecute((i7 & 306783379) == 306783378 || (i25 & 1171) != 1170, i7 & 1)) {
                    }
                    endRestartGroup = composer2.endRestartGroup();
                    if (endRestartGroup != null) {
                    }
                }
                i11 = i2;
                i12 = i6 & 32;
                if (i12 == 0) {
                }
                i14 = i6 & 64;
                if (i14 == 0) {
                }
                i15 = i6 & 128;
                if (i15 == 0) {
                }
                i16 = i6 & 256;
                if (i16 == 0) {
                }
                i17 = i6 & 512;
                if (i17 == 0) {
                }
                i18 = i17;
                i19 = i6 & 1024;
                if (i19 != 0) {
                }
                if ((i5 & 48) == 0) {
                }
                int i3222 = i21;
                i22 = i6 & 4096;
                if (i22 != 0) {
                }
                i24 = i6 & 8192;
                if (i24 != 0) {
                }
                if (startRestartGroup.shouldExecute((i7 & 306783379) == 306783378 || (i25 & 1171) != 1170, i7 & 1)) {
                }
                endRestartGroup = composer2.endRestartGroup();
                if (endRestartGroup != null) {
                }
            }
            i9 = i;
            i10 = i6 & 16;
            if (i10 != 0) {
            }
            i11 = i2;
            i12 = i6 & 32;
            if (i12 == 0) {
            }
            i14 = i6 & 64;
            if (i14 == 0) {
            }
            i15 = i6 & 128;
            if (i15 == 0) {
            }
            i16 = i6 & 256;
            if (i16 == 0) {
            }
            i17 = i6 & 512;
            if (i17 == 0) {
            }
            i18 = i17;
            i19 = i6 & 1024;
            if (i19 != 0) {
            }
            if ((i5 & 48) == 0) {
            }
            int i32222 = i21;
            i22 = i6 & 4096;
            if (i22 != 0) {
            }
            i24 = i6 & 8192;
            if (i24 != 0) {
            }
            if (startRestartGroup.shouldExecute((i7 & 306783379) == 306783378 || (i25 & 1171) != 1170, i7 & 1)) {
            }
            endRestartGroup = composer2.endRestartGroup();
            if (endRestartGroup != null) {
            }
        }
        modifier2 = modifier;
        i8 = i6 & 8;
        if (i8 == 0) {
        }
        i9 = i;
        i10 = i6 & 16;
        if (i10 != 0) {
        }
        i11 = i2;
        i12 = i6 & 32;
        if (i12 == 0) {
        }
        i14 = i6 & 64;
        if (i14 == 0) {
        }
        i15 = i6 & 128;
        if (i15 == 0) {
        }
        i16 = i6 & 256;
        if (i16 == 0) {
        }
        i17 = i6 & 512;
        if (i17 == 0) {
        }
        i18 = i17;
        i19 = i6 & 1024;
        if (i19 != 0) {
        }
        if ((i5 & 48) == 0) {
        }
        int i322222 = i21;
        i22 = i6 & 4096;
        if (i22 != 0) {
        }
        i24 = i6 & 8192;
        if (i24 != 0) {
        }
        if (startRestartGroup.shouldExecute((i7 & 306783379) == 306783378 || (i25 & 1171) != 1170, i7 & 1)) {
        }
        endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
        }
    }

    private static final boolean MfTextField_WwzLCwM$lambda$19(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void MfTextField_WwzLCwM$lambda$20(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MfTextField_WwzLCwM$lambda$42$lambda$22$lambda$21(MutableState mutableState, FocusState focusState) {
        Intrinsics.checkNotNullParameter(focusState, "focusState");
        MfTextField_WwzLCwM$lambda$20(mutableState, focusState.isFocused());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MfTextField_WwzLCwM$lambda$42$lambda$40(Function2 function2, String str, String str2, Function2 function22, final Function1 function1, Function2 innerTextField, Composer composer, int i) {
        int i2;
        String str3;
        int i3;
        String str4;
        String str5;
        String str6;
        String str7;
        int i4;
        Composer composer2 = composer;
        Intrinsics.checkNotNullParameter(innerTextField, "innerTextField");
        ComposerKt.sourceInformation(composer2, "CN(innerTextField)216@9061L1708:TextField.kt#o4hur0");
        if ((i & 6) == 0) {
            i2 = i | (composer2.changedInstance(innerTextField) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (!composer2.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-858998330, i2, -1, "com.moneyfarm.ds.composables.MfTextField.<anonymous>.<anonymous> (TextField.kt:216)");
            }
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer2, 48);
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer2, fillMaxWidth$default);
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
            Updater.m5404setimpl(m5397constructorimpl, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
            }
            Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer2, -1899593617, "C221@9271L580,236@9945L806:TextField.kt#o4hur0");
            if (function2 == null) {
                composer2.startReplaceGroup(-1899627657);
                composer2.endReplaceGroup();
            } else {
                composer2.startReplaceGroup(1601289674);
                ComposerKt.sourceInformation(composer2, "220@9242L8");
                function2.invoke(composer2, 0);
                composer2.endReplaceGroup();
                Unit unit = Unit.INSTANCE;
            }
            Modifier m1221padding3ABfNKs = PaddingKt.m1221padding3ABfNKs(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), Dimens.Spacing.INSTANCE.m12344getSD9Ej5fM());
            ComposerKt.sourceInformationMarkerStart(composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer2, m1221padding3ABfNKs);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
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
            ComposerKt.sourceInformationMarkerStart(composer2, 618430841, "C233@9813L16:TextField.kt#o4hur0");
            String str8 = str;
            if (str8.length() == 0 && str2 != null) {
                composer2.startReplaceGroup(618465126);
                ComposerKt.sourceInformation(composer2, "229@9636L10,230@9709L6,227@9530L232");
                str3 = str8;
                i3 = i2;
                str7 = "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo";
                str6 = "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh";
                str4 = "C101@5233L9:Row.kt#2w3rfo";
                str5 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                i4 = 844473419;
                TextKt.m2626Text4IGK_g(str2, (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(composer2, 6).getText().getLabel().m12661getLight0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer2, 6).getBody1(), composer, 0, 0, 65530);
                composer2 = composer;
            } else {
                str3 = str8;
                i3 = i2;
                str4 = "C101@5233L9:Row.kt#2w3rfo";
                str5 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                str6 = "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh";
                str7 = "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo";
                i4 = 844473419;
                composer2.startReplaceGroup(609031206);
            }
            composer2.endReplaceGroup();
            innerTextField.invoke(composer2, Integer.valueOf(i3 & 14));
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            Modifier m1259height3ABfNKs = SizeKt.m1259height3ABfNKs(Modifier.INSTANCE, Dimens.IconSize.INSTANCE.m12335getUniconDefaultD9Ej5fM());
            ComposerKt.sourceInformationMarkerStart(composer2, i4, str7);
            MeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composer2, 0);
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, str6);
            int hashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap3 = composer2.getCurrentCompositionLocalMap();
            Modifier materializeModifier3 = ComposedModifierKt.materializeModifier(composer2, m1259height3ABfNKs);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer2, -553112988, str5);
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
            Updater.m5404setimpl(m5397constructorimpl3, rowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl3.getInserting() || !Intrinsics.areEqual(m5397constructorimpl3.rememberedValue(), Integer.valueOf(hashCode3))) {
                m5397constructorimpl3.updateRememberedValue(Integer.valueOf(hashCode3));
                m5397constructorimpl3.apply(Integer.valueOf(hashCode3), setCompositeKeyHash3);
            }
            Updater.m5404setimpl(m5397constructorimpl3, materializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, str4);
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer2, -1161141860, "C:TextField.kt#o4hur0");
            if (function22 == null) {
                composer2.startReplaceGroup(-1161147845);
                composer2.endReplaceGroup();
            } else {
                composer2.startReplaceGroup(101090950);
                ComposerKt.sourceInformation(composer2, "239@10094L8");
                function22.invoke(composer2, 0);
                composer2.endReplaceGroup();
                Unit unit2 = Unit.INSTANCE;
            }
            if (str3.length() <= 0) {
                composer2.startReplaceGroup(-1171162332);
            } else {
                composer2.startReplaceGroup(-1161073630);
                ComposerKt.sourceInformation(composer2, "242@10235L21,241@10181L522");
                ComposerKt.sourceInformationMarkerStart(composer2, 101095475, "CC(remember):TextField.kt#9igjgp");
                boolean changed = composer2.changed(function1);
                Object rememberedValue = composer2.rememberedValue();
                if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function0() { // from class: com.moneyfarm.ds.composables.TextFieldKt$$ExternalSyntheticLambda11
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit MfTextField_WwzLCwM$lambda$42$lambda$40$lambda$39$lambda$38$lambda$37$lambda$36;
                            MfTextField_WwzLCwM$lambda$42$lambda$40$lambda$39$lambda$38$lambda$37$lambda$36 = TextFieldKt.MfTextField_WwzLCwM$lambda$42$lambda$40$lambda$39$lambda$38$lambda$37$lambda$36(Function1.this);
                            return MfTextField_WwzLCwM$lambda$42$lambda$40$lambda$39$lambda$38$lambda$37$lambda$36;
                        }
                    };
                    composer2.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                IconButtonKt.IconButton((Function0) rememberedValue, null, false, null, ComposableSingletons$TextFieldKt.INSTANCE.m11899getLambda$1464269081$designSystem_playStoreRelease(), composer2, 24576, 14);
            }
            composer2.endReplaceGroup();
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
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MfTextField_WwzLCwM$lambda$42$lambda$40$lambda$39$lambda$38$lambda$37$lambda$36(Function1 function1) {
        function1.invoke("");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MfTextField_WwzLCwM$lambda$42$lambda$24$lambda$23(Function0 function0, KeyboardActionScope KeyboardActions) {
        Intrinsics.checkNotNullParameter(KeyboardActions, "$this$KeyboardActions");
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MfTextField_WwzLCwM$lambda$42$lambda$28$lambda$27(Function0 function0, KeyboardActionScope KeyboardActions) {
        Intrinsics.checkNotNullParameter(KeyboardActions, "$this$KeyboardActions");
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MfTextField_WwzLCwM$lambda$42$lambda$26$lambda$25(Function0 function0, KeyboardActionScope KeyboardActions) {
        Intrinsics.checkNotNullParameter(KeyboardActions, "$this$KeyboardActions");
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MfTextField_WwzLCwM$lambda$42$lambda$30$lambda$29(Function0 function0, KeyboardActionScope KeyboardActions) {
        Intrinsics.checkNotNullParameter(KeyboardActions, "$this$KeyboardActions");
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MfTextField_WwzLCwM$lambda$42$lambda$34$lambda$33(Function0 function0, KeyboardActionScope KeyboardActions) {
        Intrinsics.checkNotNullParameter(KeyboardActions, "$this$KeyboardActions");
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MfTextField_WwzLCwM$lambda$42$lambda$32$lambda$31(Function0 function0, KeyboardActionScope KeyboardActions) {
        Intrinsics.checkNotNullParameter(KeyboardActions, "$this$KeyboardActions");
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    private static final void ErrorFooterProviders(final Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i) {
        int i2;
        Composer startRestartGroup = composer.startRestartGroup(-890609269);
        ComposerKt.sourceInformation(startRestartGroup, "C(ErrorFooterProviders)N(content)273@11523L6,274@11594L10,272@11451L186:TextField.kt#o4hur0");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(function2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-890609269, i2, -1, "com.moneyfarm.ds.composables.ErrorFooterProviders (TextField.kt:272)");
            }
            CompositionLocalKt.CompositionLocalProvider((ProvidedValue<?>[]) new ProvidedValue[]{ContentColorKt.getLocalContentColor().provides(Color.m6094boximpl(MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getText().getLabel().m12663getNegative0d7_KjU())), TextKt.getLocalTextStyle().provides(MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, 6).getFooter1())}, function2, startRestartGroup, ((i2 << 3) & b.p) | ProvidedValue.$stable);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.TextFieldKt$$ExternalSyntheticLambda21
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit ErrorFooterProviders$lambda$44;
                    ErrorFooterProviders$lambda$44 = TextFieldKt.ErrorFooterProviders$lambda$44(Function2.this, i, (Composer) obj, ((Integer) obj2).intValue());
                    return ErrorFooterProviders$lambda$44;
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:161:0x06d4  */
    /* JADX WARN: Removed duplicated region for block: B:164:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:197:0x06bb  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01c6  */
    /* renamed from: MfTextField-uWq5Gpg, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m12201MfTextFielduWq5Gpg(final TextFieldValue value, final Function1<? super TextFieldValue, Unit> onValueChange, Modifier modifier, int i, int i2, int i3, VisualTransformation visualTransformation, String str, boolean z, Function2<? super Composer, ? super Integer, Unit> function2, Function0<Unit> function0, Function2<? super Composer, ? super Integer, Unit> function22, Function2<? super Composer, ? super Integer, Unit> function23, Composer composer, final int i4, final int i5, final int i6) {
        int i7;
        Modifier modifier2;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        VisualTransformation visualTransformation2;
        int i15;
        final String str2;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        Composer composer2;
        final boolean z2;
        final Function2<? super Composer, ? super Integer, Unit> function24;
        final int i26;
        final int i27;
        final int i28;
        final VisualTransformation visualTransformation3;
        final Modifier modifier3;
        final Function0<Unit> function02;
        final Function2<? super Composer, ? super Integer, Unit> function25;
        final Function2<? super Composer, ? super Integer, Unit> function26;
        ScopeUpdateScope endRestartGroup;
        int i29;
        int i30;
        int i31;
        long m12587getRegular0d7_KjU;
        long m12638getRegular0d7_KjU;
        Function2<? super Composer, ? super Integer, Unit> function27;
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(onValueChange, "onValueChange");
        Composer startRestartGroup = composer.startRestartGroup(1771208941);
        ComposerKt.sourceInformation(startRestartGroup, "C(MfTextField)N(value,onValueChange,modifier,maxLines,keyboardType:c#ui.text.input.KeyboardType,imeAction:c#ui.text.input.ImeAction,visualTransformation,hint,hasError,errorFooter,onImeAction,leadingIcon,trailingIcon)294@12255L34,296@12295L3866:TextField.kt#o4hur0");
        if ((i4 & 6) == 0) {
            i7 = (startRestartGroup.changed(value) ? 4 : 2) | i4;
        } else {
            i7 = i4;
        }
        if ((i4 & 48) == 0) {
            i7 |= startRestartGroup.changedInstance(onValueChange) ? 32 : 16;
        }
        int i32 = i6 & 4;
        if (i32 != 0) {
            i7 |= 384;
        } else if ((i4 & 384) == 0) {
            modifier2 = modifier;
            i7 |= startRestartGroup.changed(modifier2) ? 256 : 128;
            i8 = i6 & 8;
            if (i8 == 0) {
                i7 |= 3072;
            } else if ((i4 & 3072) == 0) {
                i9 = i;
                i7 |= startRestartGroup.changed(i9) ? 2048 : 1024;
                i10 = i6 & 16;
                if (i10 != 0) {
                    i7 |= 24576;
                } else if ((i4 & 24576) == 0) {
                    i11 = i2;
                    i7 |= startRestartGroup.changed(i11) ? 16384 : 8192;
                    i12 = i6 & 32;
                    if (i12 == 0) {
                        i7 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                        i13 = i3;
                    } else {
                        i13 = i3;
                        if ((i4 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                            i7 |= startRestartGroup.changed(i13) ? 131072 : 65536;
                        }
                    }
                    i14 = i6 & 64;
                    if (i14 == 0) {
                        i7 |= 1572864;
                        visualTransformation2 = visualTransformation;
                    } else {
                        visualTransformation2 = visualTransformation;
                        if ((i4 & 1572864) == 0) {
                            i7 |= startRestartGroup.changed(visualTransformation2) ? 1048576 : 524288;
                        }
                    }
                    i15 = i6 & 128;
                    if (i15 == 0) {
                        i7 |= 12582912;
                        str2 = str;
                    } else {
                        str2 = str;
                        if ((i4 & 12582912) == 0) {
                            i7 |= startRestartGroup.changed(str2) ? 8388608 : 4194304;
                        }
                    }
                    i16 = i6 & 256;
                    if (i16 == 0) {
                        i7 |= 100663296;
                    } else if ((i4 & 100663296) == 0) {
                        i7 |= startRestartGroup.changed(z) ? AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL : 33554432;
                    }
                    i17 = i6 & 512;
                    if (i17 == 0) {
                        i7 |= 805306368;
                    } else if ((i4 & 805306368) == 0) {
                        i18 = i17;
                        i7 |= startRestartGroup.changedInstance(function2) ? SQLiteDatabase.ENABLE_WRITE_AHEAD_LOGGING : SQLiteDatabase.CREATE_IF_NECESSARY;
                        i19 = i6 & 1024;
                        if (i19 != 0) {
                            i21 = i5 | 6;
                            i20 = i19;
                        } else if ((i5 & 6) == 0) {
                            i20 = i19;
                            i21 = i5 | (startRestartGroup.changedInstance(function0) ? 4 : 2);
                        } else {
                            i20 = i19;
                            i21 = i5;
                        }
                        i22 = i6 & 2048;
                        if (i22 != 0) {
                            i21 |= 48;
                            i23 = i22;
                        } else if ((i5 & 48) == 0) {
                            i23 = i22;
                            i21 |= startRestartGroup.changedInstance(function22) ? 32 : 16;
                        } else {
                            i23 = i22;
                        }
                        int i33 = i21;
                        i24 = i6 & 4096;
                        if (i24 != 0) {
                            i25 = i33 | 384;
                        } else {
                            int i34 = i33;
                            if ((i5 & 384) == 0) {
                                i34 |= startRestartGroup.changedInstance(function23) ? 256 : 128;
                            }
                            i25 = i34;
                        }
                        if (!startRestartGroup.shouldExecute((i7 & 306783379) == 306783378 || (i25 & 147) != 146, i7 & 1)) {
                            composer2 = startRestartGroup;
                            composer2.skipToGroupEnd();
                            z2 = z;
                            function24 = function2;
                            i26 = i9;
                            i27 = i11;
                            i28 = i13;
                            visualTransformation3 = visualTransformation2;
                            modifier3 = modifier2;
                            function02 = function0;
                            function25 = function22;
                            function26 = function23;
                        } else {
                            if (i32 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i8 != 0) {
                                i30 = Integer.MAX_VALUE;
                                i29 = i15;
                            } else {
                                i29 = i15;
                                i30 = i9;
                            }
                            int m8525getTextPjHm6EE = i10 != 0 ? KeyboardType.INSTANCE.m8525getTextPjHm6EE() : i11;
                            int m8465getDoneeUduSuo = i12 != 0 ? ImeAction.INSTANCE.m8465getDoneeUduSuo() : i13;
                            VisualTransformation none = i14 != 0 ? VisualTransformation.INSTANCE.getNone() : visualTransformation2;
                            if (i29 != 0) {
                                str2 = null;
                            }
                            boolean z3 = i16 != 0 ? false : z;
                            Function2<? super Composer, ? super Integer, Unit> function28 = i18 != 0 ? null : function2;
                            final Function0<Unit> function03 = i20 != 0 ? null : function0;
                            Function2<? super Composer, ? super Integer, Unit> function29 = i23 != 0 ? null : function22;
                            Function2<? super Composer, ? super Integer, Unit> function210 = i24 != 0 ? null : function23;
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1771208941, i7, i25, "com.moneyfarm.ds.composables.MfTextField (TextField.kt:293)");
                            }
                            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1324762831, "CC(remember):TextField.kt#9igjgp");
                            Object rememberedValue = startRestartGroup.rememberedValue();
                            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                                i31 = i25;
                                rememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                                startRestartGroup.updateRememberedValue(rememberedValue);
                            } else {
                                i31 = i25;
                            }
                            final MutableState mutableState = (MutableState) rememberedValue;
                            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                            Arrangement.HorizontalOrVertical m1080spacedBy0680j_4 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12348getXxsD9Ej5fM());
                            Function2<? super Composer, ? super Integer, Unit> function211 = function28;
                            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                            Modifier.Companion companion = Modifier.INSTANCE;
                            int i35 = m8525getTextPjHm6EE;
                            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(m1080spacedBy0680j_4, Alignment.INSTANCE.getStart(), startRestartGroup, 6);
                            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
                            Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, companion);
                            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                            int i36 = i7;
                            final String str3 = str2;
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
                            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1178349033, "C302@12515L10,303@12577L6,320@13382L50,323@13646L7,369@15750L25,371@15852L25,370@15802L25,372@15908L25,374@16014L25,373@15960L25,324@13696L1881,299@12390L3673:TextField.kt#o4hur0");
                            TextStyle m8295copyp1EtxEg$default = TextStyle.m8295copyp1EtxEg$default(MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, 6).getBody1(), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getText().getLabel().m12666getRegular0d7_KjU(), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null);
                            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(modifier2, 0.0f, 1, null);
                            float m8848constructorimpl = Dp.m8848constructorimpl(1);
                            if (z3) {
                                startRestartGroup.startReplaceGroup(-869282883);
                                ComposerKt.sourceInformation(startRestartGroup, "311@12857L6");
                                m12587getRegular0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getInterface().getFeedback().getNegative().m12548getStrong0d7_KjU();
                                startRestartGroup.endReplaceGroup();
                            } else if (MfTextField_uWq5Gpg$lambda$46(mutableState)) {
                                startRestartGroup.startReplaceGroup(-869280003);
                                ComposerKt.sourceInformation(startRestartGroup, "312@12957L6");
                                long m12588getStrong0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getInterface().getNeutral().m12588getStrong0d7_KjU();
                                startRestartGroup.endReplaceGroup();
                                m12587getRegular0d7_KjU = m12588getStrong0d7_KjU;
                            } else {
                                startRestartGroup.startReplaceGroup(-869277282);
                                ComposerKt.sourceInformation(startRestartGroup, "313@13042L6");
                                m12587getRegular0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getInterface().getNeutral().m12587getRegular0d7_KjU();
                                startRestartGroup.endReplaceGroup();
                            }
                            Modifier border = BorderKt.border(fillMaxWidth$default, BorderStrokeKt.m676BorderStrokecXLIe8U(m8848constructorimpl, m12587getRegular0d7_KjU), new MoneyfarmShapes(null, null, null, null, 15, null).getSmall());
                            if (z3) {
                                startRestartGroup.startReplaceGroup(-869270177);
                                ComposerKt.sourceInformation(startRestartGroup, "319@13254L6");
                                m12638getRegular0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getInterface().getFeedback().getNegative().m12546getLightest0d7_KjU();
                            } else {
                                startRestartGroup.startReplaceGroup(-869268578);
                                ComposerKt.sourceInformation(startRestartGroup, "319@13320L6");
                                m12638getRegular0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getSpace().getSurface().m12638getRegular0d7_KjU();
                            }
                            startRestartGroup.endReplaceGroup();
                            Modifier m646backgroundbw27NRU$default = BackgroundKt.m646backgroundbw27NRU$default(border, m12638getRegular0d7_KjU, null, 2, null);
                            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -869267223, "CC(remember):TextField.kt#9igjgp");
                            Object rememberedValue2 = startRestartGroup.rememberedValue();
                            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                rememberedValue2 = new Function1() { // from class: com.moneyfarm.ds.composables.TextFieldKt$$ExternalSyntheticLambda24
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        Unit MfTextField_uWq5Gpg$lambda$70$lambda$49$lambda$48;
                                        MfTextField_uWq5Gpg$lambda$70$lambda$49$lambda$48 = TextFieldKt.MfTextField_uWq5Gpg$lambda$70$lambda$49$lambda$48(MutableState.this, (FocusState) obj);
                                        return MfTextField_uWq5Gpg$lambda$70$lambda$49$lambda$48;
                                    }
                                };
                                startRestartGroup.updateRememberedValue(rememberedValue2);
                            }
                            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                            Modifier onFocusChanged = FocusChangedModifierKt.onFocusChanged(m646backgroundbw27NRU$default, (Function1) rememberedValue2);
                            VisualTransformation none2 = value.getText().length() > 0 ? none : VisualTransformation.INSTANCE.getNone();
                            ProvidableCompositionLocal<TextSelectionColors> localTextSelectionColors = TextSelectionColorsKt.getLocalTextSelectionColors();
                            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                            Object consume = startRestartGroup.consume(localTextSelectionColors);
                            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                            SolidColor solidColor = new SolidColor(((TextSelectionColors) consume).getHandleColor(), null);
                            int i37 = m8465getDoneeUduSuo;
                            KeyboardOptions keyboardOptions = new KeyboardOptions(0, (Boolean) null, i35, i37, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 115, (DefaultConstructorMarker) null);
                            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -869191472, "CC(remember):TextField.kt#9igjgp");
                            int i38 = i31 & 14;
                            boolean z4 = i38 == 4;
                            Object rememberedValue3 = startRestartGroup.rememberedValue();
                            if (z4 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                                rememberedValue3 = new Function1() { // from class: com.moneyfarm.ds.composables.TextFieldKt$$ExternalSyntheticLambda25
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        Unit MfTextField_uWq5Gpg$lambda$70$lambda$51$lambda$50;
                                        MfTextField_uWq5Gpg$lambda$70$lambda$51$lambda$50 = TextFieldKt.MfTextField_uWq5Gpg$lambda$70$lambda$51$lambda$50(Function0.this, (KeyboardActionScope) obj);
                                        return MfTextField_uWq5Gpg$lambda$70$lambda$51$lambda$50;
                                    }
                                };
                                startRestartGroup.updateRememberedValue(rememberedValue3);
                            }
                            Function1 function1 = (Function1) rememberedValue3;
                            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -869188208, "CC(remember):TextField.kt#9igjgp");
                            boolean z5 = i38 == 4;
                            Object rememberedValue4 = startRestartGroup.rememberedValue();
                            if (z5 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                                rememberedValue4 = new Function1() { // from class: com.moneyfarm.ds.composables.TextFieldKt$$ExternalSyntheticLambda26
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        Unit MfTextField_uWq5Gpg$lambda$70$lambda$53$lambda$52;
                                        MfTextField_uWq5Gpg$lambda$70$lambda$53$lambda$52 = TextFieldKt.MfTextField_uWq5Gpg$lambda$70$lambda$53$lambda$52(Function0.this, (KeyboardActionScope) obj);
                                        return MfTextField_uWq5Gpg$lambda$70$lambda$53$lambda$52;
                                    }
                                };
                                startRestartGroup.updateRememberedValue(rememberedValue4);
                            }
                            Function1 function12 = (Function1) rememberedValue4;
                            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -869189808, "CC(remember):TextField.kt#9igjgp");
                            boolean z6 = i38 == 4;
                            Object rememberedValue5 = startRestartGroup.rememberedValue();
                            if (z6 || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                                rememberedValue5 = new Function1() { // from class: com.moneyfarm.ds.composables.TextFieldKt$$ExternalSyntheticLambda27
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        Unit MfTextField_uWq5Gpg$lambda$70$lambda$55$lambda$54;
                                        MfTextField_uWq5Gpg$lambda$70$lambda$55$lambda$54 = TextFieldKt.MfTextField_uWq5Gpg$lambda$70$lambda$55$lambda$54(Function0.this, (KeyboardActionScope) obj);
                                        return MfTextField_uWq5Gpg$lambda$70$lambda$55$lambda$54;
                                    }
                                };
                                startRestartGroup.updateRememberedValue(rememberedValue5);
                            }
                            Function1 function13 = (Function1) rememberedValue5;
                            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -869186416, "CC(remember):TextField.kt#9igjgp");
                            boolean z7 = i38 == 4;
                            Object rememberedValue6 = startRestartGroup.rememberedValue();
                            if (z7 || rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                                rememberedValue6 = new Function1() { // from class: com.moneyfarm.ds.composables.TextFieldKt$$ExternalSyntheticLambda28
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        Unit MfTextField_uWq5Gpg$lambda$70$lambda$57$lambda$56;
                                        MfTextField_uWq5Gpg$lambda$70$lambda$57$lambda$56 = TextFieldKt.MfTextField_uWq5Gpg$lambda$70$lambda$57$lambda$56(Function0.this, (KeyboardActionScope) obj);
                                        return MfTextField_uWq5Gpg$lambda$70$lambda$57$lambda$56;
                                    }
                                };
                                startRestartGroup.updateRememberedValue(rememberedValue6);
                            }
                            Function1 function14 = (Function1) rememberedValue6;
                            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -869183024, "CC(remember):TextField.kt#9igjgp");
                            boolean z8 = i38 == 4;
                            Object rememberedValue7 = startRestartGroup.rememberedValue();
                            if (z8 || rememberedValue7 == Composer.INSTANCE.getEmpty()) {
                                rememberedValue7 = new Function1() { // from class: com.moneyfarm.ds.composables.TextFieldKt$$ExternalSyntheticLambda29
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        Unit MfTextField_uWq5Gpg$lambda$70$lambda$59$lambda$58;
                                        MfTextField_uWq5Gpg$lambda$70$lambda$59$lambda$58 = TextFieldKt.MfTextField_uWq5Gpg$lambda$70$lambda$59$lambda$58(Function0.this, (KeyboardActionScope) obj);
                                        return MfTextField_uWq5Gpg$lambda$70$lambda$59$lambda$58;
                                    }
                                };
                                startRestartGroup.updateRememberedValue(rememberedValue7);
                            }
                            Function1 function15 = (Function1) rememberedValue7;
                            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -869184752, "CC(remember):TextField.kt#9igjgp");
                            boolean z9 = i38 == 4;
                            Object rememberedValue8 = startRestartGroup.rememberedValue();
                            if (z9 || rememberedValue8 == Composer.INSTANCE.getEmpty()) {
                                rememberedValue8 = new Function1() { // from class: com.moneyfarm.ds.composables.TextFieldKt$$ExternalSyntheticLambda30
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        Unit MfTextField_uWq5Gpg$lambda$70$lambda$61$lambda$60;
                                        MfTextField_uWq5Gpg$lambda$70$lambda$61$lambda$60 = TextFieldKt.MfTextField_uWq5Gpg$lambda$70$lambda$61$lambda$60(Function0.this, (KeyboardActionScope) obj);
                                        return MfTextField_uWq5Gpg$lambda$70$lambda$61$lambda$60;
                                    }
                                };
                                startRestartGroup.updateRememberedValue(rememberedValue8);
                            }
                            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                            final Function2<? super Composer, ? super Integer, Unit> function212 = function29;
                            final Function2<? super Composer, ? super Integer, Unit> function213 = function210;
                            final Modifier modifier4 = modifier2;
                            Function0<Unit> function04 = function03;
                            BasicTextFieldKt.BasicTextField(value, onValueChange, onFocusChanged, false, false, m8295copyp1EtxEg$default, keyboardOptions, new KeyboardActions(function1, function12, function13, function14, function15, (Function1) rememberedValue8), false, i30, 0, none2, (Function1<? super TextLayoutResult, Unit>) null, (MutableInteractionSource) null, (Brush) solidColor, (Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(1877090394, true, new Function3() { // from class: com.moneyfarm.ds.composables.TextFieldKt$$ExternalSyntheticLambda31
                                @Override // kotlin.jvm.functions.Function3
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    Unit MfTextField_uWq5Gpg$lambda$70$lambda$68;
                                    MfTextField_uWq5Gpg$lambda$70$lambda$68 = TextFieldKt.MfTextField_uWq5Gpg$lambda$70$lambda$68(Function2.this, modifier4, value, str3, function213, onValueChange, (Function2) obj, (Composer) obj2, ((Integer) obj3).intValue());
                                    return MfTextField_uWq5Gpg$lambda$70$lambda$68;
                                }
                            }, startRestartGroup, 54), startRestartGroup, (i36 & WebSocketProtocol.PAYLOAD_SHORT) | ((i36 << 18) & 1879048192), ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 13592);
                            composer2 = startRestartGroup;
                            if (z3) {
                                composer2.startReplaceGroup(-869180676);
                                ComposerKt.sourceInformation(composer2, "");
                                function27 = function211;
                                if (function27 == null) {
                                    composer2.startReplaceGroup(-1174771542);
                                    composer2.endReplaceGroup();
                                } else {
                                    composer2.startReplaceGroup(-1174771541);
                                    ComposerKt.sourceInformation(composer2, "*378@16119L24");
                                    ErrorFooterProviders(function27, composer2, 0);
                                    Unit unit = Unit.INSTANCE;
                                    composer2.endReplaceGroup();
                                    Unit unit2 = Unit.INSTANCE;
                                }
                            } else {
                                function27 = function211;
                                composer2.startReplaceGroup(-1190757621);
                            }
                            composer2.endReplaceGroup();
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            composer2.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            i26 = i30;
                            function24 = function27;
                            modifier3 = modifier4;
                            visualTransformation3 = none;
                            z2 = z3;
                            str2 = str3;
                            i27 = i35;
                            i28 = i37;
                            function25 = function212;
                            function26 = function213;
                            function02 = function04;
                        }
                        endRestartGroup = composer2.endRestartGroup();
                        if (endRestartGroup != null) {
                            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.TextFieldKt$$ExternalSyntheticLambda32
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    Unit MfTextField_uWq5Gpg$lambda$71;
                                    MfTextField_uWq5Gpg$lambda$71 = TextFieldKt.MfTextField_uWq5Gpg$lambda$71(TextFieldValue.this, onValueChange, modifier3, i26, i27, i28, visualTransformation3, str2, z2, function24, function02, function25, function26, i4, i5, i6, (Composer) obj, ((Integer) obj2).intValue());
                                    return MfTextField_uWq5Gpg$lambda$71;
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i18 = i17;
                    i19 = i6 & 1024;
                    if (i19 != 0) {
                    }
                    i22 = i6 & 2048;
                    if (i22 != 0) {
                    }
                    int i332 = i21;
                    i24 = i6 & 4096;
                    if (i24 != 0) {
                    }
                    if (!startRestartGroup.shouldExecute((i7 & 306783379) == 306783378 || (i25 & 147) != 146, i7 & 1)) {
                    }
                    endRestartGroup = composer2.endRestartGroup();
                    if (endRestartGroup != null) {
                    }
                }
                i11 = i2;
                i12 = i6 & 32;
                if (i12 == 0) {
                }
                i14 = i6 & 64;
                if (i14 == 0) {
                }
                i15 = i6 & 128;
                if (i15 == 0) {
                }
                i16 = i6 & 256;
                if (i16 == 0) {
                }
                i17 = i6 & 512;
                if (i17 == 0) {
                }
                i18 = i17;
                i19 = i6 & 1024;
                if (i19 != 0) {
                }
                i22 = i6 & 2048;
                if (i22 != 0) {
                }
                int i3322 = i21;
                i24 = i6 & 4096;
                if (i24 != 0) {
                }
                if (!startRestartGroup.shouldExecute((i7 & 306783379) == 306783378 || (i25 & 147) != 146, i7 & 1)) {
                }
                endRestartGroup = composer2.endRestartGroup();
                if (endRestartGroup != null) {
                }
            }
            i9 = i;
            i10 = i6 & 16;
            if (i10 != 0) {
            }
            i11 = i2;
            i12 = i6 & 32;
            if (i12 == 0) {
            }
            i14 = i6 & 64;
            if (i14 == 0) {
            }
            i15 = i6 & 128;
            if (i15 == 0) {
            }
            i16 = i6 & 256;
            if (i16 == 0) {
            }
            i17 = i6 & 512;
            if (i17 == 0) {
            }
            i18 = i17;
            i19 = i6 & 1024;
            if (i19 != 0) {
            }
            i22 = i6 & 2048;
            if (i22 != 0) {
            }
            int i33222 = i21;
            i24 = i6 & 4096;
            if (i24 != 0) {
            }
            if (!startRestartGroup.shouldExecute((i7 & 306783379) == 306783378 || (i25 & 147) != 146, i7 & 1)) {
            }
            endRestartGroup = composer2.endRestartGroup();
            if (endRestartGroup != null) {
            }
        }
        modifier2 = modifier;
        i8 = i6 & 8;
        if (i8 == 0) {
        }
        i9 = i;
        i10 = i6 & 16;
        if (i10 != 0) {
        }
        i11 = i2;
        i12 = i6 & 32;
        if (i12 == 0) {
        }
        i14 = i6 & 64;
        if (i14 == 0) {
        }
        i15 = i6 & 128;
        if (i15 == 0) {
        }
        i16 = i6 & 256;
        if (i16 == 0) {
        }
        i17 = i6 & 512;
        if (i17 == 0) {
        }
        i18 = i17;
        i19 = i6 & 1024;
        if (i19 != 0) {
        }
        i22 = i6 & 2048;
        if (i22 != 0) {
        }
        int i332222 = i21;
        i24 = i6 & 4096;
        if (i24 != 0) {
        }
        if (!startRestartGroup.shouldExecute((i7 & 306783379) == 306783378 || (i25 & 147) != 146, i7 & 1)) {
        }
        endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
        }
    }

    private static final boolean MfTextField_uWq5Gpg$lambda$46(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void MfTextField_uWq5Gpg$lambda$47(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MfTextField_uWq5Gpg$lambda$70$lambda$49$lambda$48(MutableState mutableState, FocusState focusState) {
        Intrinsics.checkNotNullParameter(focusState, "focusState");
        MfTextField_uWq5Gpg$lambda$47(mutableState, focusState.isFocused());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MfTextField_uWq5Gpg$lambda$70$lambda$68(Function2 function2, Modifier modifier, TextFieldValue textFieldValue, String str, Function2 function22, final Function1 function1, Function2 innerTextField, Composer composer, int i) {
        int i2;
        boolean z;
        int i3;
        String str2;
        String str3;
        String str4;
        String str5;
        int i4;
        Composer composer2 = composer;
        Intrinsics.checkNotNullParameter(innerTextField, "innerTextField");
        ComposerKt.sourceInformation(composer2, "CN(innerTextField)325@13732L1831:TextField.kt#o4hur0");
        if ((i & 6) == 0) {
            i2 = i | (composer2.changedInstance(innerTextField) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (!composer2.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1877090394, i2, -1, "com.moneyfarm.ds.composables.MfTextField.<anonymous>.<anonymous> (TextField.kt:325)");
            }
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer2, 48);
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer2, fillMaxWidth$default);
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
            Updater.m5404setimpl(m5397constructorimpl, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
            }
            Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer2, 291776064, "C334@14112L585,348@14718L827:TextField.kt#o4hur0");
            if (function2 == null) {
                z = false;
                composer2.startReplaceGroup(277935276);
            } else {
                composer2.startReplaceGroup(291755014);
                ComposerKt.sourceInformation(composer2, "330@13951L118");
                Modifier m1225paddingqDBjuR0$default = PaddingKt.m1225paddingqDBjuR0$default(modifier, Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM(), 0.0f, 0.0f, 0.0f, 14, null);
                ComposerKt.sourceInformationMarkerStart(composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer2, m1225paddingqDBjuR0$default);
                z = false;
                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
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
                ComposerKt.sourceInformationMarkerStart(composer2, -1277226943, "C331@14030L13:TextField.kt#o4hur0");
                function2.invoke(composer2, 0);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
            }
            composer2.endReplaceGroup();
            Modifier m1221padding3ABfNKs = PaddingKt.m1221padding3ABfNKs(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), Dimens.Spacing.INSTANCE.m12344getSD9Ej5fM());
            ComposerKt.sourceInformationMarkerStart(composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            boolean z2 = z;
            MeasurePolicy maybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), z2);
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, z2 ? 1 : 0));
            CompositionLocalMap currentCompositionLocalMap3 = composer2.getCurrentCompositionLocalMap();
            Modifier materializeModifier3 = ComposedModifierKt.materializeModifier(composer2, m1221padding3ABfNKs);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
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
            Updater.m5404setimpl(m5397constructorimpl3, maybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl3.getInserting() || !Intrinsics.areEqual(m5397constructorimpl3.rememberedValue(), Integer.valueOf(hashCode3))) {
                m5397constructorimpl3.updateRememberedValue(Integer.valueOf(hashCode3));
                m5397constructorimpl3.apply(Integer.valueOf(hashCode3), setCompositeKeyHash3);
            }
            Updater.m5404setimpl(m5397constructorimpl3, materializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer2, -413814272, "C346@14659L16:TextField.kt#o4hur0");
            if (textFieldValue.getText().length() != 0 || str == null) {
                i3 = i2;
                str2 = "C101@5233L9:Row.kt#2w3rfo";
                str3 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                str4 = "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh";
                str5 = "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo";
                i4 = 844473419;
                composer2.startReplaceGroup(-428016334);
            } else {
                composer2.startReplaceGroup(-413775182);
                ComposerKt.sourceInformation(composer2, "342@14482L10,343@14555L6,340@14376L232");
                i3 = i2;
                str4 = "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh";
                str2 = "C101@5233L9:Row.kt#2w3rfo";
                str3 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                str5 = "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo";
                i4 = 844473419;
                TextKt.m2626Text4IGK_g(str, (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(composer2, 6).getText().getLabel().m12661getLight0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer2, 6).getBody1(), composer, 0, 0, 65530);
                composer2 = composer;
            }
            composer2.endReplaceGroup();
            innerTextField.invoke(composer2, Integer.valueOf(i3 & 14));
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            Modifier m1259height3ABfNKs = SizeKt.m1259height3ABfNKs(Modifier.INSTANCE, Dimens.IconSize.INSTANCE.m12335getUniconDefaultD9Ej5fM());
            ComposerKt.sourceInformationMarkerStart(composer2, i4, str5);
            MeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composer2, 0);
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, str4);
            int hashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap4 = composer2.getCurrentCompositionLocalMap();
            Modifier materializeModifier4 = ComposedModifierKt.materializeModifier(composer2, m1259height3ABfNKs);
            Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer2, -553112988, str3);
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
            Updater.m5404setimpl(m5397constructorimpl4, rowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl4.getInserting() || !Intrinsics.areEqual(m5397constructorimpl4.rememberedValue(), Integer.valueOf(hashCode4))) {
                m5397constructorimpl4.updateRememberedValue(Integer.valueOf(hashCode4));
                m5397constructorimpl4.apply(Integer.valueOf(hashCode4), setCompositeKeyHash4);
            }
            Updater.m5404setimpl(m5397constructorimpl4, materializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, str2);
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer2, -394596077, "C:TextField.kt#o4hur0");
            if (function22 == null) {
                composer2.startReplaceGroup(-394602713);
                composer2.endReplaceGroup();
            } else {
                composer2.startReplaceGroup(1926933530);
                ComposerKt.sourceInformation(composer2, "351@14867L8");
                function22.invoke(composer2, 0);
                composer2.endReplaceGroup();
                Unit unit = Unit.INSTANCE;
            }
            if (textFieldValue.getText().length() <= 0) {
                composer2.startReplaceGroup(-409352016);
            } else {
                composer2.startReplaceGroup(-394523042);
                ComposerKt.sourceInformation(composer2, "354@15013L37,353@14959L538");
                ComposerKt.sourceInformationMarkerStart(composer2, 1926938231, "CC(remember):TextField.kt#9igjgp");
                boolean changed = composer2.changed(function1);
                Object rememberedValue = composer2.rememberedValue();
                if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function0() { // from class: com.moneyfarm.ds.composables.TextFieldKt$$ExternalSyntheticLambda17
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit MfTextField_uWq5Gpg$lambda$70$lambda$68$lambda$67$lambda$66$lambda$65$lambda$64;
                            MfTextField_uWq5Gpg$lambda$70$lambda$68$lambda$67$lambda$66$lambda$65$lambda$64 = TextFieldKt.MfTextField_uWq5Gpg$lambda$70$lambda$68$lambda$67$lambda$66$lambda$65$lambda$64(Function1.this);
                            return MfTextField_uWq5Gpg$lambda$70$lambda$68$lambda$67$lambda$66$lambda$65$lambda$64;
                        }
                    };
                    composer2.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                IconButtonKt.IconButton((Function0) rememberedValue, null, false, null, ComposableSingletons$TextFieldKt.INSTANCE.getLambda$822630139$designSystem_playStoreRelease(), composer2, 24576, 14);
            }
            composer2.endReplaceGroup();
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
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MfTextField_uWq5Gpg$lambda$70$lambda$68$lambda$67$lambda$66$lambda$65$lambda$64(Function1 function1) {
        function1.invoke(new TextFieldValue("", 0L, (TextRange) null, 6, (DefaultConstructorMarker) null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MfTextField_uWq5Gpg$lambda$70$lambda$51$lambda$50(Function0 function0, KeyboardActionScope KeyboardActions) {
        Intrinsics.checkNotNullParameter(KeyboardActions, "$this$KeyboardActions");
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MfTextField_uWq5Gpg$lambda$70$lambda$55$lambda$54(Function0 function0, KeyboardActionScope KeyboardActions) {
        Intrinsics.checkNotNullParameter(KeyboardActions, "$this$KeyboardActions");
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MfTextField_uWq5Gpg$lambda$70$lambda$53$lambda$52(Function0 function0, KeyboardActionScope KeyboardActions) {
        Intrinsics.checkNotNullParameter(KeyboardActions, "$this$KeyboardActions");
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MfTextField_uWq5Gpg$lambda$70$lambda$57$lambda$56(Function0 function0, KeyboardActionScope KeyboardActions) {
        Intrinsics.checkNotNullParameter(KeyboardActions, "$this$KeyboardActions");
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MfTextField_uWq5Gpg$lambda$70$lambda$61$lambda$60(Function0 function0, KeyboardActionScope KeyboardActions) {
        Intrinsics.checkNotNullParameter(KeyboardActions, "$this$KeyboardActions");
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MfTextField_uWq5Gpg$lambda$70$lambda$59$lambda$58(Function0 function0, KeyboardActionScope KeyboardActions) {
        Intrinsics.checkNotNullParameter(KeyboardActions, "$this$KeyboardActions");
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static final void MfTextFieldPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-273513215);
        ComposerKt.sourceInformation(startRestartGroup, "C(MfTextFieldPreview)386@16303L421:TextField.kt#o4hur0");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-273513215, i, -1, "com.moneyfarm.ds.composables.MfTextFieldPreview (TextField.kt:386)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$TextFieldKt.INSTANCE.m11898getLambda$1088675835$designSystem_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.TextFieldKt$$ExternalSyntheticLambda20
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit MfTextFieldPreview$lambda$72;
                    MfTextFieldPreview$lambda$72 = TextFieldKt.MfTextFieldPreview$lambda$72(i, (Composer) obj, ((Integer) obj2).intValue());
                    return MfTextFieldPreview$lambda$72;
                }
            });
        }
    }

    public static final void MfTextFieldHintPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-1870443352);
        ComposerKt.sourceInformation(startRestartGroup, "C(MfTextFieldHintPreview)407@16868L470:TextField.kt#o4hur0");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1870443352, i, -1, "com.moneyfarm.ds.composables.MfTextFieldHintPreview (TextField.kt:407)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$TextFieldKt.INSTANCE.getLambda$199214508$designSystem_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.TextFieldKt$$ExternalSyntheticLambda18
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit MfTextFieldHintPreview$lambda$73;
                    MfTextFieldHintPreview$lambda$73 = TextFieldKt.MfTextFieldHintPreview$lambda$73(i, (Composer) obj, ((Integer) obj2).intValue());
                    return MfTextFieldHintPreview$lambda$73;
                }
            });
        }
    }

    public static final void MfTextFieldErrorPreview(@PreviewParameter(provider = ErrorFooterPreviewProvider.class) final Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i) {
        int i2;
        Composer startRestartGroup = composer.startRestartGroup(-1674670908);
        ComposerKt.sourceInformation(startRestartGroup, "C(MfTextFieldErrorPreview)N(errorFooter)436@17837L555,436@17822L570:TextField.kt#o4hur0");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(function2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1674670908, i2, -1, "com.moneyfarm.ds.composables.MfTextFieldErrorPreview (TextField.kt:436)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(1341676488, true, new Function2() { // from class: com.moneyfarm.ds.composables.TextFieldKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit MfTextFieldErrorPreview$lambda$81;
                    MfTextFieldErrorPreview$lambda$81 = TextFieldKt.MfTextFieldErrorPreview$lambda$81(Function2.this, (Composer) obj, ((Integer) obj2).intValue());
                    return MfTextFieldErrorPreview$lambda$81;
                }
            }, startRestartGroup, 54), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.TextFieldKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit MfTextFieldErrorPreview$lambda$82;
                    MfTextFieldErrorPreview$lambda$82 = TextFieldKt.MfTextFieldErrorPreview$lambda$82(Function2.this, i, (Composer) obj, ((Integer) obj2).intValue());
                    return MfTextFieldErrorPreview$lambda$82;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MfTextFieldErrorPreview$lambda$81(final Function2 function2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C437@17855L40,439@17940L6,440@17977L413,438@17900L490:TextField.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1341676488, i, -1, "com.moneyfarm.ds.composables.MfTextFieldErrorPreview.<anonymous> (TextField.kt:437)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, 860916784, "CC(remember):TextField.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("Some text", null, 2, null);
                composer.updateRememberedValue(rememberedValue);
            }
            final MutableState mutableState = (MutableState) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            SurfaceKt.m2553SurfaceFjzlyU(null, null, MoneyfarmTheme.INSTANCE.getColors(composer, 6).getSpace().getSecondary().m12634getRegular0d7_KjU(), 0L, null, 0.0f, ComposableLambdaKt.rememberComposableLambda(-56644860, true, new Function2() { // from class: com.moneyfarm.ds.composables.TextFieldKt$$ExternalSyntheticLambda23
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit MfTextFieldErrorPreview$lambda$81$lambda$80;
                    MfTextFieldErrorPreview$lambda$81$lambda$80 = TextFieldKt.MfTextFieldErrorPreview$lambda$81$lambda$80(Function2.this, mutableState, (Composer) obj, ((Integer) obj2).intValue());
                    return MfTextFieldErrorPreview$lambda$81$lambda$80;
                }
            }, composer, 54), composer, 1572864, 59);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    private static final String MfTextFieldErrorPreview$lambda$81$lambda$75(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MfTextFieldErrorPreview$lambda$81$lambda$80(Function2 function2, final MutableState mutableState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C441@17987L397:TextField.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-56644860, i, -1, "com.moneyfarm.ds.composables.MfTextFieldErrorPreview.<anonymous>.<anonymous> (TextField.kt:441)");
            }
            Modifier m1221padding3ABfNKs = PaddingKt.m1221padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
            ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, m1221padding3ABfNKs);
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
            ComposerKt.sourceInformationMarkerStart(composer, -1723187030, "C448@18198L13,446@18123L251:TextField.kt#o4hur0");
            String MfTextFieldErrorPreview$lambda$81$lambda$75 = MfTextFieldErrorPreview$lambda$81$lambda$75(mutableState);
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composer, -609773845, "CC(remember):TextField.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.ds.composables.TextFieldKt$$ExternalSyntheticLambda22
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit MfTextFieldErrorPreview$lambda$81$lambda$80$lambda$79$lambda$78$lambda$77;
                        MfTextFieldErrorPreview$lambda$81$lambda$80$lambda$79$lambda$78$lambda$77 = TextFieldKt.MfTextFieldErrorPreview$lambda$81$lambda$80$lambda$79$lambda$78$lambda$77(MutableState.this, (String) obj);
                        return MfTextFieldErrorPreview$lambda$81$lambda$80$lambda$79$lambda$78$lambda$77;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            m12200MfTextFieldWwzLCwM(MfTextFieldErrorPreview$lambda$81$lambda$75, (Function1) rememberedValue, fillMaxWidth$default, 0, 0, 0, null, null, true, function2, null, null, null, null, composer, 100663728, 0, 15608);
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
    public static final Unit MfTextFieldErrorPreview$lambda$81$lambda$80$lambda$79$lambda$78$lambda$77(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x04a6  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x04b6  */
    /* JADX WARN: Removed duplicated region for block: B:94:? A[RETURN, SYNTHETIC] */
    /* renamed from: MfLargeTextField-Dp13Hfc, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m12199MfLargeTextFieldDp13Hfc(final String value, final Function1<? super String, Unit> onValueChange, Modifier modifier, int i, int i2, String str, boolean z, Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i3, final int i4) {
        int i5;
        Modifier modifier2;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        String str2;
        int i11;
        final boolean z2;
        int i12;
        Composer composer2;
        final Function2<? super Composer, ? super Integer, Unit> function22;
        final Modifier modifier3;
        final int i13;
        final int i14;
        final String str3;
        ScopeUpdateScope endRestartGroup;
        long m12587getRegular0d7_KjU;
        long m12638getRegular0d7_KjU;
        Function2<? super Composer, ? super Integer, Unit> function23;
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(onValueChange, "onValueChange");
        Composer startRestartGroup = composer.startRestartGroup(-1008116129);
        ComposerKt.sourceInformation(startRestartGroup, "C(MfLargeTextField)N(value,onValueChange,modifier,lines,keyboardType:c#ui.text.input.KeyboardType,hint,hasError,errorFooter)470@18832L34,471@18902L10,472@18985L7,474@19039L2103:TextField.kt#o4hur0");
        if ((i3 & 6) == 0) {
            i5 = (startRestartGroup.changed(value) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= startRestartGroup.changedInstance(onValueChange) ? 32 : 16;
        }
        int i15 = i4 & 4;
        if (i15 != 0) {
            i5 |= 384;
        } else if ((i3 & 384) == 0) {
            modifier2 = modifier;
            i5 |= startRestartGroup.changed(modifier2) ? 256 : 128;
            i6 = i4 & 8;
            if (i6 == 0) {
                i5 |= 3072;
            } else if ((i3 & 3072) == 0) {
                i7 = i;
                i5 |= startRestartGroup.changed(i7) ? 2048 : 1024;
                i8 = i4 & 16;
                if (i8 != 0) {
                    i5 |= 24576;
                } else if ((i3 & 24576) == 0) {
                    i9 = i2;
                    i5 |= startRestartGroup.changed(i9) ? 16384 : 8192;
                    i10 = i4 & 32;
                    if (i10 == 0) {
                        i5 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                    } else if ((196608 & i3) == 0) {
                        str2 = str;
                        i5 |= startRestartGroup.changed(str2) ? 131072 : 65536;
                        i11 = i4 & 64;
                        if (i11 != 0) {
                            i5 |= 1572864;
                            z2 = z;
                        } else {
                            z2 = z;
                            if ((i3 & 1572864) == 0) {
                                i5 |= startRestartGroup.changed(z2) ? 1048576 : 524288;
                            }
                        }
                        i12 = i4 & 128;
                        if (i12 != 0) {
                            i5 |= 12582912;
                        } else if ((i3 & 12582912) == 0) {
                            i5 |= startRestartGroup.changedInstance(function2) ? 8388608 : 4194304;
                        }
                        if (!startRestartGroup.shouldExecute((i5 & 4793491) != 4793490, i5 & 1)) {
                            composer2 = startRestartGroup;
                            composer2.skipToGroupEnd();
                            function22 = function2;
                            modifier3 = modifier2;
                            i13 = i7;
                            i14 = i9;
                            str3 = str2;
                        } else {
                            Modifier.Companion companion = i15 != 0 ? Modifier.INSTANCE : modifier2;
                            int i16 = i6 != 0 ? 6 : i7;
                            int m8525getTextPjHm6EE = i8 != 0 ? KeyboardType.INSTANCE.m8525getTextPjHm6EE() : i9;
                            final String str4 = i10 != 0 ? null : str2;
                            boolean z3 = i11 != 0 ? false : z2;
                            Function2<? super Composer, ? super Integer, Unit> function24 = i12 != 0 ? null : function2;
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1008116129, i5, -1, "com.moneyfarm.ds.composables.MfLargeTextField (TextField.kt:469)");
                            }
                            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1863019489, "CC(remember):TextField.kt#9igjgp");
                            Object rememberedValue = startRestartGroup.rememberedValue();
                            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                                rememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                                startRestartGroup.updateRememberedValue(rememberedValue);
                            }
                            final MutableState mutableState = (MutableState) rememberedValue;
                            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                            TextStyle body1 = MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, 6).getBody1();
                            ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
                            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                            Object consume = startRestartGroup.consume(localDensity);
                            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                            float m8848constructorimpl = Dp.m8848constructorimpl(((Density) consume).mo803toDpGaN1DYA(body1.m8321getLineHeightXSAIIZE()) * i16);
                            Arrangement.HorizontalOrVertical m1080spacedBy0680j_4 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12348getXxsD9Ej5fM());
                            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                            Modifier.Companion companion2 = Modifier.INSTANCE;
                            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(m1080spacedBy0680j_4, Alignment.INSTANCE.getStart(), startRestartGroup, 6);
                            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
                            Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, companion2);
                            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                            int i17 = i5;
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
                            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1949260008, "C481@19299L6,500@20181L50,502@20327L7,503@20377L581,477@19134L1910:TextField.kt#o4hur0");
                            TextStyle m8295copyp1EtxEg$default = TextStyle.m8295copyp1EtxEg$default(body1, MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getText().getLabel().m12666getRegular0d7_KjU(), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, TextAlign.INSTANCE.m8709getStarte0LSkKk(), 0, 0L, null, null, null, 0, 0, null, 16744446, null);
                            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                            float m8848constructorimpl2 = Dp.m8848constructorimpl(1);
                            if (z3) {
                                startRestartGroup.startReplaceGroup(62894223);
                                ComposerKt.sourceInformation(startRestartGroup, "490@19624L6");
                                m12587getRegular0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getInterface().getFeedback().getNegative().m12548getStrong0d7_KjU();
                                startRestartGroup.endReplaceGroup();
                            } else if (MfLargeTextField_Dp13Hfc$lambda$84(mutableState)) {
                                startRestartGroup.startReplaceGroup(62897103);
                                ComposerKt.sourceInformation(startRestartGroup, "491@19724L6");
                                m12587getRegular0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getInterface().getNeutral().m12588getStrong0d7_KjU();
                                startRestartGroup.endReplaceGroup();
                            } else {
                                startRestartGroup.startReplaceGroup(62899824);
                                ComposerKt.sourceInformation(startRestartGroup, "492@19809L6");
                                m12587getRegular0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getInterface().getNeutral().m12587getRegular0d7_KjU();
                                startRestartGroup.endReplaceGroup();
                            }
                            Modifier m1259height3ABfNKs = SizeKt.m1259height3ABfNKs(BorderKt.border(fillMaxWidth$default, BorderStrokeKt.m676BorderStrokecXLIe8U(m8848constructorimpl2, m12587getRegular0d7_KjU), new MoneyfarmShapes(null, null, null, null, 15, null).getSmall()), m8848constructorimpl);
                            if (z3) {
                                startRestartGroup.startReplaceGroup(62907953);
                                ComposerKt.sourceInformation(startRestartGroup, "499@20053L6");
                                m12638getRegular0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getInterface().getFeedback().getNegative().m12546getLightest0d7_KjU();
                            } else {
                                startRestartGroup.startReplaceGroup(62909552);
                                ComposerKt.sourceInformation(startRestartGroup, "499@20119L6");
                                m12638getRegular0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getSpace().getSurface().m12638getRegular0d7_KjU();
                            }
                            startRestartGroup.endReplaceGroup();
                            Modifier m646backgroundbw27NRU$default = BackgroundKt.m646backgroundbw27NRU$default(m1259height3ABfNKs, m12638getRegular0d7_KjU, null, 2, null);
                            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 62910907, "CC(remember):TextField.kt#9igjgp");
                            Object rememberedValue2 = startRestartGroup.rememberedValue();
                            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                rememberedValue2 = new Function1() { // from class: com.moneyfarm.ds.composables.TextFieldKt$$ExternalSyntheticLambda9
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        Unit MfLargeTextField_Dp13Hfc$lambda$92$lambda$88$lambda$87;
                                        MfLargeTextField_Dp13Hfc$lambda$92$lambda$88$lambda$87 = TextFieldKt.MfLargeTextField_Dp13Hfc$lambda$92$lambda$88$lambda$87(MutableState.this, (FocusState) obj);
                                        return MfLargeTextField_Dp13Hfc$lambda$92$lambda$88$lambda$87;
                                    }
                                };
                                startRestartGroup.updateRememberedValue(rememberedValue2);
                            }
                            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                            Modifier then = FocusChangedModifierKt.onFocusChanged(m646backgroundbw27NRU$default, (Function1) rememberedValue2).then(companion);
                            ProvidableCompositionLocal<TextSelectionColors> localTextSelectionColors = TextSelectionColorsKt.getLocalTextSelectionColors();
                            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                            Object consume2 = startRestartGroup.consume(localTextSelectionColors);
                            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                            Function2<? super Composer, ? super Integer, Unit> function25 = function24;
                            int i18 = i16;
                            String str5 = str4;
                            Modifier modifier4 = companion;
                            BasicTextFieldKt.BasicTextField(value, onValueChange, then, false, false, m8295copyp1EtxEg$default, new KeyboardOptions(0, (Boolean) null, m8525getTextPjHm6EE, 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null), (KeyboardActions) null, false, 0, 0, (VisualTransformation) null, (Function1<? super TextLayoutResult, Unit>) null, (MutableInteractionSource) null, (Brush) new SolidColor(((TextSelectionColors) consume2).getHandleColor(), null), (Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(-500883892, true, new Function3() { // from class: com.moneyfarm.ds.composables.TextFieldKt$$ExternalSyntheticLambda10
                                @Override // kotlin.jvm.functions.Function3
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    Unit MfLargeTextField_Dp13Hfc$lambda$92$lambda$90;
                                    MfLargeTextField_Dp13Hfc$lambda$92$lambda$90 = TextFieldKt.MfLargeTextField_Dp13Hfc$lambda$92$lambda$90(value, str4, (Function2) obj, (Composer) obj2, ((Integer) obj3).intValue());
                                    return MfLargeTextField_Dp13Hfc$lambda$92$lambda$90;
                                }
                            }, startRestartGroup, 54), startRestartGroup, i17 & WebSocketProtocol.PAYLOAD_SHORT, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 16280);
                            composer2 = startRestartGroup;
                            if (z3) {
                                composer2.startReplaceGroup(62939278);
                                ComposerKt.sourceInformation(composer2, "");
                                function23 = function25;
                                if (function23 == null) {
                                    composer2.startReplaceGroup(1951143256);
                                    composer2.endReplaceGroup();
                                } else {
                                    composer2.startReplaceGroup(1951143257);
                                    ComposerKt.sourceInformation(composer2, "*522@21100L24");
                                    ErrorFooterProviders(function23, composer2, 0);
                                    Unit unit = Unit.INSTANCE;
                                    composer2.endReplaceGroup();
                                    Unit unit2 = Unit.INSTANCE;
                                }
                            } else {
                                function23 = function25;
                                composer2.startReplaceGroup(1930216025);
                            }
                            composer2.endReplaceGroup();
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            composer2.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            function22 = function23;
                            modifier3 = modifier4;
                            str3 = str5;
                            i14 = m8525getTextPjHm6EE;
                            i13 = i18;
                            z2 = z3;
                        }
                        endRestartGroup = composer2.endRestartGroup();
                        if (endRestartGroup != null) {
                            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.TextFieldKt$$ExternalSyntheticLambda12
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    Unit MfLargeTextField_Dp13Hfc$lambda$93;
                                    MfLargeTextField_Dp13Hfc$lambda$93 = TextFieldKt.MfLargeTextField_Dp13Hfc$lambda$93(value, onValueChange, modifier3, i13, i14, str3, z2, function22, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                                    return MfLargeTextField_Dp13Hfc$lambda$93;
                                }
                            });
                            return;
                        }
                        return;
                    }
                    str2 = str;
                    i11 = i4 & 64;
                    if (i11 != 0) {
                    }
                    i12 = i4 & 128;
                    if (i12 != 0) {
                    }
                    if (!startRestartGroup.shouldExecute((i5 & 4793491) != 4793490, i5 & 1)) {
                    }
                    endRestartGroup = composer2.endRestartGroup();
                    if (endRestartGroup != null) {
                    }
                }
                i9 = i2;
                i10 = i4 & 32;
                if (i10 == 0) {
                }
                str2 = str;
                i11 = i4 & 64;
                if (i11 != 0) {
                }
                i12 = i4 & 128;
                if (i12 != 0) {
                }
                if (!startRestartGroup.shouldExecute((i5 & 4793491) != 4793490, i5 & 1)) {
                }
                endRestartGroup = composer2.endRestartGroup();
                if (endRestartGroup != null) {
                }
            }
            i7 = i;
            i8 = i4 & 16;
            if (i8 != 0) {
            }
            i9 = i2;
            i10 = i4 & 32;
            if (i10 == 0) {
            }
            str2 = str;
            i11 = i4 & 64;
            if (i11 != 0) {
            }
            i12 = i4 & 128;
            if (i12 != 0) {
            }
            if (!startRestartGroup.shouldExecute((i5 & 4793491) != 4793490, i5 & 1)) {
            }
            endRestartGroup = composer2.endRestartGroup();
            if (endRestartGroup != null) {
            }
        }
        modifier2 = modifier;
        i6 = i4 & 8;
        if (i6 == 0) {
        }
        i7 = i;
        i8 = i4 & 16;
        if (i8 != 0) {
        }
        i9 = i2;
        i10 = i4 & 32;
        if (i10 == 0) {
        }
        str2 = str;
        i11 = i4 & 64;
        if (i11 != 0) {
        }
        i12 = i4 & 128;
        if (i12 != 0) {
        }
        if (!startRestartGroup.shouldExecute((i5 & 4793491) != 4793490, i5 & 1)) {
        }
        endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
        }
    }

    private static final boolean MfLargeTextField_Dp13Hfc$lambda$84(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void MfLargeTextField_Dp13Hfc$lambda$85(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MfLargeTextField_Dp13Hfc$lambda$92$lambda$88$lambda$87(MutableState mutableState, FocusState focusState) {
        Intrinsics.checkNotNullParameter(focusState, "focusState");
        MfLargeTextField_Dp13Hfc$lambda$85(mutableState, focusState.isFocused());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MfLargeTextField_Dp13Hfc$lambda$92$lambda$90(String str, String str2, Function2 innerTextField, Composer composer, int i) {
        int i2;
        int i3;
        Composer composer2 = composer;
        Intrinsics.checkNotNullParameter(innerTextField, "innerTextField");
        ComposerKt.sourceInformation(composer2, "CN(innerTextField)504@20413L531:TextField.kt#o4hur0");
        if ((i & 6) == 0) {
            i2 = i | (composer2.changedInstance(innerTextField) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (!composer2.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-500883892, i2, -1, "com.moneyfarm.ds.composables.MfLargeTextField.<anonymous>.<anonymous> (TextField.kt:504)");
            }
            Modifier m1221padding3ABfNKs = PaddingKt.m1221padding3ABfNKs(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12344getSD9Ej5fM());
            ComposerKt.sourceInformationMarkerStart(composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer2, m1221padding3ABfNKs);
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
            Updater.m5404setimpl(m5397constructorimpl, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
            }
            Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer2, -143029141, "C516@20910L16:TextField.kt#o4hur0");
            if (str.length() != 0 || str2 == null) {
                i3 = i2;
                composer2.startReplaceGroup(-163463908);
            } else {
                composer2.startReplaceGroup(-142994732);
                ComposerKt.sourceInformation(composer2, "512@20749L10,513@20818L6,510@20651L216");
                i3 = i2;
                TextKt.m2626Text4IGK_g(str2, (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(composer2, 6).getText().getLabel().m12661getLight0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer2, 6).getBody1(), composer2, 0, 0, 65530);
                composer2 = composer2;
            }
            composer2.endReplaceGroup();
            innerTextField.invoke(composer2, Integer.valueOf(i3 & 14));
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final void MfLargeTextFieldPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(1553865140);
        ComposerKt.sourceInformation(startRestartGroup, "C(MfLargeTextFieldPreview)530@21289L491:TextField.kt#o4hur0");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1553865140, i, -1, "com.moneyfarm.ds.composables.MfLargeTextFieldPreview (TextField.kt:530)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$TextFieldKt.INSTANCE.getLambda$1288749360$designSystem_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.TextFieldKt$$ExternalSyntheticLambda19
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit MfLargeTextFieldPreview$lambda$94;
                    MfLargeTextFieldPreview$lambda$94 = TextFieldKt.MfLargeTextFieldPreview$lambda$94(i, (Composer) obj, ((Integer) obj2).intValue());
                    return MfLargeTextFieldPreview$lambda$94;
                }
            });
        }
    }

    public static final void MfLargeTextFieldHintPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-1084272677);
        ComposerKt.sourceInformation(startRestartGroup, "C(MfLargeTextFieldHintPreview)552@21929L475:TextField.kt#o4hur0");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1084272677, i, -1, "com.moneyfarm.ds.composables.MfLargeTextFieldHintPreview (TextField.kt:552)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$TextFieldKt.INSTANCE.getLambda$2126109015$designSystem_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.TextFieldKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit MfLargeTextFieldHintPreview$lambda$95;
                    MfLargeTextFieldHintPreview$lambda$95 = TextFieldKt.MfLargeTextFieldHintPreview$lambda$95(i, (Composer) obj, ((Integer) obj2).intValue());
                    return MfLargeTextFieldHintPreview$lambda$95;
                }
            });
        }
    }

    public static final void MfLargeTextFieldErrorPreview(@PreviewParameter(provider = ErrorFooterPreviewProvider.class) final Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i) {
        int i2;
        Composer startRestartGroup = composer.startRestartGroup(308541559);
        ComposerKt.sourceInformation(startRestartGroup, "C(MfLargeTextFieldErrorPreview)N(errorFooter)574@22660L560,574@22645L575:TextField.kt#o4hur0");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(function2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(308541559, i2, -1, "com.moneyfarm.ds.composables.MfLargeTextFieldErrorPreview (TextField.kt:574)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1774785549, true, new Function2() { // from class: com.moneyfarm.ds.composables.TextFieldKt$$ExternalSyntheticLambda15
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit MfLargeTextFieldErrorPreview$lambda$103;
                    MfLargeTextFieldErrorPreview$lambda$103 = TextFieldKt.MfLargeTextFieldErrorPreview$lambda$103(Function2.this, (Composer) obj, ((Integer) obj2).intValue());
                    return MfLargeTextFieldErrorPreview$lambda$103;
                }
            }, startRestartGroup, 54), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.TextFieldKt$$ExternalSyntheticLambda16
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit MfLargeTextFieldErrorPreview$lambda$104;
                    MfLargeTextFieldErrorPreview$lambda$104 = TextFieldKt.MfLargeTextFieldErrorPreview$lambda$104(Function2.this, i, (Composer) obj, ((Integer) obj2).intValue());
                    return MfLargeTextFieldErrorPreview$lambda$104;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MfLargeTextFieldErrorPreview$lambda$103(final Function2 function2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C575@22678L40,577@22763L6,578@22800L418,576@22723L495:TextField.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1774785549, i, -1, "com.moneyfarm.ds.composables.MfLargeTextFieldErrorPreview.<anonymous> (TextField.kt:575)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, -466895461, "CC(remember):TextField.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("Some text", null, 2, null);
                composer.updateRememberedValue(rememberedValue);
            }
            final MutableState mutableState = (MutableState) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            SurfaceKt.m2553SurfaceFjzlyU(null, null, MoneyfarmTheme.INSTANCE.getColors(composer, 6).getSpace().getSecondary().m12634getRegular0d7_KjU(), 0L, null, 0.0f, ComposableLambdaKt.rememberComposableLambda(-282344905, true, new Function2() { // from class: com.moneyfarm.ds.composables.TextFieldKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit MfLargeTextFieldErrorPreview$lambda$103$lambda$102;
                    MfLargeTextFieldErrorPreview$lambda$103$lambda$102 = TextFieldKt.MfLargeTextFieldErrorPreview$lambda$103$lambda$102(Function2.this, mutableState, (Composer) obj, ((Integer) obj2).intValue());
                    return MfLargeTextFieldErrorPreview$lambda$103$lambda$102;
                }
            }, composer, 54), composer, 1572864, 59);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    private static final String MfLargeTextFieldErrorPreview$lambda$103$lambda$97(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MfLargeTextFieldErrorPreview$lambda$103$lambda$102(Function2 function2, final MutableState mutableState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C579@22810L402:TextField.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-282344905, i, -1, "com.moneyfarm.ds.composables.MfLargeTextFieldErrorPreview.<anonymous>.<anonymous> (TextField.kt:579)");
            }
            Modifier m1221padding3ABfNKs = PaddingKt.m1221padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
            ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, m1221padding3ABfNKs);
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
            ComposerKt.sourceInformationMarkerStart(composer, 668676582, "C586@23026L13,584@22946L256:TextField.kt#o4hur0");
            String MfLargeTextFieldErrorPreview$lambda$103$lambda$97 = MfLargeTextFieldErrorPreview$lambda$103$lambda$97(mutableState);
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composer, 852856522, "CC(remember):TextField.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.ds.composables.TextFieldKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit MfLargeTextFieldErrorPreview$lambda$103$lambda$102$lambda$101$lambda$100$lambda$99;
                        MfLargeTextFieldErrorPreview$lambda$103$lambda$102$lambda$101$lambda$100$lambda$99 = TextFieldKt.MfLargeTextFieldErrorPreview$lambda$103$lambda$102$lambda$101$lambda$100$lambda$99(MutableState.this, (String) obj);
                        return MfLargeTextFieldErrorPreview$lambda$103$lambda$102$lambda$101$lambda$100$lambda$99;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            m12199MfLargeTextFieldDp13Hfc(MfLargeTextFieldErrorPreview$lambda$103$lambda$97, (Function1) rememberedValue, fillMaxWidth$default, 0, 0, null, true, function2, composer, 1573296, 56);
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
    public static final Unit MfLargeTextFieldErrorPreview$lambda$103$lambda$102$lambda$101$lambda$100$lambda$99(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }
}
