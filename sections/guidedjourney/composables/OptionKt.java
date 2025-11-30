package com.moneyfarm.sections.guidedjourney.composables;

import androidx.appcompat.app.AppCompatDelegate;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.FlowLayoutKt;
import androidx.compose.foundation.layout.FlowRowScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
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
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.profileinstaller.ProfileVerifier;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.IconInterface;
import com.moneyfarm.ds.composables.ChevronKt;
import com.moneyfarm.ds.composables.MfTag;
import com.moneyfarm.ds.composables.SpacersKt;
import com.moneyfarm.ds.composables.UniconKt;
import com.moneyfarm.ds.composables.models.CardBorder;
import com.moneyfarm.ds.composables.models.Tag;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.sections.guidedjourney.shared.OptionStyle;
import com.salesforce.marketingcloud.analytics.stats.b;
import io.sentry.rrweb.RRWebVideoEvent;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Option.kt */
@Metadata(d1 = {"\u0000D\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b \u001ag\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0014H\u0007¢\u0006\u0002\u0010\u0015\u001a\u001f\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\u0018\u0010\u0019\u001a \u0010\u001a\u001a\u00020\u00062\u0011\u0010\u001b\u001a\r\u0012\u0004\u0012\u00020\u00060\u0014¢\u0006\u0002\b\u001cH\u0003¢\u0006\u0002\u0010\u001d\u001a\u0015\u0010\u001e\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\nH\u0007¢\u0006\u0002\u0010\u001f\u001a\r\u0010 \u001a\u00020\u0006H\u0001¢\u0006\u0002\u0010!\u001a\r\u0010\"\u001a\u00020\u0006H\u0001¢\u0006\u0002\u0010!\u001a\r\u0010#\u001a\u00020\u0006H\u0001¢\u0006\u0002\u0010!\u001a\u0015\u0010$\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\nH\u0007¢\u0006\u0002\u0010\u001f\u001a\r\u0010%\u001a\u00020\u0006H\u0001¢\u0006\u0002\u0010!\u001a\r\u0010&\u001a\u00020\u0006H\u0001¢\u0006\u0002\u0010!\u001a\r\u0010'\u001a\u00020\u0006H\u0001¢\u0006\u0002\u0010!\u001a\u0015\u0010(\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\nH\u0007¢\u0006\u0002\u0010\u001f\u001a\r\u0010)\u001a\u00020\u0006H\u0001¢\u0006\u0002\u0010!\u001a\r\u0010*\u001a\u00020\u0006H\u0001¢\u0006\u0002\u0010!\u001a\r\u0010+\u001a\u00020\u0006H\u0001¢\u0006\u0002\u0010!\u001a\u0015\u0010,\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\nH\u0007¢\u0006\u0002\u0010\u001f\u001a\r\u0010-\u001a\u00020\u0006H\u0001¢\u0006\u0002\u0010!\u001a\r\u0010.\u001a\u00020\u0006H\u0001¢\u0006\u0002\u0010!\u001a\r\u0010/\u001a\u00020\u0006H\u0001¢\u0006\u0002\u0010!\u001a\u0015\u00100\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\nH\u0007¢\u0006\u0002\u0010\u001f\u001a\r\u00101\u001a\u00020\u0006H\u0001¢\u0006\u0002\u0010!\u001a\r\u00102\u001a\u00020\u0006H\u0001¢\u0006\u0002\u0010!\u001a\r\u00103\u001a\u00020\u0006H\u0001¢\u0006\u0002\u0010!\u001a\u0015\u00104\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\nH\u0007¢\u0006\u0002\u0010\u001f\u001a\r\u00105\u001a\u00020\u0006H\u0001¢\u0006\u0002\u0010!\u001a\r\u00106\u001a\u00020\u0006H\u0001¢\u0006\u0002\u0010!\u001a\r\u00107\u001a\u00020\u0006H\u0001¢\u0006\u0002\u0010!\u001a\u0015\u00108\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\nH\u0007¢\u0006\u0002\u0010\u001f\u001a\r\u00109\u001a\u00020\u0006H\u0001¢\u0006\u0002\u0010!\u001a\r\u0010:\u001a\u00020\u0006H\u0001¢\u0006\u0002\u0010!\u001a\r\u0010;\u001a\u00020\u0006H\u0001¢\u0006\u0002\u0010!\"\u0010\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0003\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0004\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002¨\u0006<"}, d2 = {"ICON_SIZE_CHOICE", "Landroidx/compose/ui/unit/Dp;", "F", "ICON_SIZE_GRID", "ICON_SIZE_LIST", "Option", "", "modifier", "Landroidx/compose/ui/Modifier;", "style", "Lcom/moneyfarm/sections/guidedjourney/shared/OptionStyle;", "icon", "Lcom/moneyfarm/ds/IconInterface;", "title", "", "subtitle", "tags", "", "Lcom/moneyfarm/ds/composables/models/Tag;", "onClick", "Lkotlin/Function0;", "(Landroidx/compose/ui/Modifier;Lcom/moneyfarm/sections/guidedjourney/shared/OptionStyle;Lcom/moneyfarm/ds/IconInterface;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "Icon", RRWebVideoEvent.JsonKeys.SIZE, "Icon-ziNgDLE", "(Lcom/moneyfarm/ds/IconInterface;FLandroidx/compose/runtime/Composer;I)V", "Preview", "content", "Landroidx/compose/runtime/Composable;", "(Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "OptionSingleLineContent", "(Lcom/moneyfarm/sections/guidedjourney/shared/OptionStyle;Landroidx/compose/runtime/Composer;I)V", "OptionStyleChoiceSingleLineContentPreview", "(Landroidx/compose/runtime/Composer;I)V", "OptionStyleGridSingleLineContentPreview", "OptionStyleListSingleLineContentPreview", "OptionMultiLineContent", "OptionStyleChoiceMultiLineContentPreview", "OptionStyleGridMultiLineContentPreview", "OptionStyleListMultiLineContentPreview", "OptionNoIconContent", "OptionStyleChoiceNoIconContentPreview", "OptionStyleGridNoIconContentPreview", "OptionStyleListNoIconContentPreview", "OptionNoTagsContent", "OptionStyleChoiceNoTagsContentPreview", "OptionStyleGridNoTagsContentPreview", "OptionStyleListNoTagsContentPreview", "OptionTitleAndIconContent", "OptionStyleChoiceTitleAndIconContentPreview", "OptionStyleGridTitleAndIconContentPreview", "OptionStyleListTitleAndIconContentPreview", "OptionTextAndIconContent", "OptionStyleChoiceTextAndIconContentPreview", "OptionStyleGridTextAndIconContentPreview", "OptionStyleListTextAndIconContentPreview", "OptionTextOnlyContent", "OptionStyleChoiceTextOnlyContentPreview", "OptionStyleGridTextOnlyContentPreview", "OptionStyleListTextOnlyContentPreview", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class OptionKt {
    private static final float ICON_SIZE_CHOICE = Dp.m8848constructorimpl(40);
    private static final float ICON_SIZE_GRID;
    private static final float ICON_SIZE_LIST;

    /* compiled from: Option.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[OptionStyle.values().length];
            try {
                iArr[OptionStyle.Choice.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OptionStyle.Grid.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[OptionStyle.List.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Icon_ziNgDLE$lambda$12(IconInterface iconInterface, float f, int i, Composer composer, int i2) {
        m18857IconziNgDLE(iconInterface, f, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Option$lambda$11(Modifier modifier, OptionStyle optionStyle, IconInterface iconInterface, String str, String str2, List list, Function0 function0, int i, int i2, Composer composer, int i3) {
        Option(modifier, optionStyle, iconInterface, str, str2, list, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OptionMultiLineContent$lambda$23(OptionStyle optionStyle, int i, Composer composer, int i2) {
        OptionMultiLineContent(optionStyle, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OptionNoIconContent$lambda$27(OptionStyle optionStyle, int i, Composer composer, int i2) {
        OptionNoIconContent(optionStyle, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OptionNoTagsContent$lambda$31(OptionStyle optionStyle, int i, Composer composer, int i2) {
        OptionNoTagsContent(optionStyle, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OptionSingleLineContent$lambda$17(OptionStyle optionStyle, int i, Composer composer, int i2) {
        OptionSingleLineContent(optionStyle, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OptionStyleChoiceMultiLineContentPreview$lambda$24(int i, Composer composer, int i2) {
        OptionStyleChoiceMultiLineContentPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OptionStyleChoiceNoIconContentPreview$lambda$28(int i, Composer composer, int i2) {
        OptionStyleChoiceNoIconContentPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OptionStyleChoiceNoTagsContentPreview$lambda$32(int i, Composer composer, int i2) {
        OptionStyleChoiceNoTagsContentPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OptionStyleChoiceSingleLineContentPreview$lambda$18(int i, Composer composer, int i2) {
        OptionStyleChoiceSingleLineContentPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OptionStyleChoiceTextAndIconContentPreview$lambda$40(int i, Composer composer, int i2) {
        OptionStyleChoiceTextAndIconContentPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OptionStyleChoiceTextOnlyContentPreview$lambda$44(int i, Composer composer, int i2) {
        OptionStyleChoiceTextOnlyContentPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OptionStyleChoiceTitleAndIconContentPreview$lambda$36(int i, Composer composer, int i2) {
        OptionStyleChoiceTitleAndIconContentPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OptionStyleGridMultiLineContentPreview$lambda$25(int i, Composer composer, int i2) {
        OptionStyleGridMultiLineContentPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OptionStyleGridNoIconContentPreview$lambda$29(int i, Composer composer, int i2) {
        OptionStyleGridNoIconContentPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OptionStyleGridNoTagsContentPreview$lambda$33(int i, Composer composer, int i2) {
        OptionStyleGridNoTagsContentPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OptionStyleGridSingleLineContentPreview$lambda$19(int i, Composer composer, int i2) {
        OptionStyleGridSingleLineContentPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OptionStyleGridTextAndIconContentPreview$lambda$41(int i, Composer composer, int i2) {
        OptionStyleGridTextAndIconContentPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OptionStyleGridTextOnlyContentPreview$lambda$45(int i, Composer composer, int i2) {
        OptionStyleGridTextOnlyContentPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OptionStyleGridTitleAndIconContentPreview$lambda$37(int i, Composer composer, int i2) {
        OptionStyleGridTitleAndIconContentPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OptionStyleListMultiLineContentPreview$lambda$26(int i, Composer composer, int i2) {
        OptionStyleListMultiLineContentPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OptionStyleListNoIconContentPreview$lambda$30(int i, Composer composer, int i2) {
        OptionStyleListNoIconContentPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OptionStyleListNoTagsContentPreview$lambda$34(int i, Composer composer, int i2) {
        OptionStyleListNoTagsContentPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OptionStyleListSingleLineContentPreview$lambda$20(int i, Composer composer, int i2) {
        OptionStyleListSingleLineContentPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OptionStyleListTextAndIconContentPreview$lambda$42(int i, Composer composer, int i2) {
        OptionStyleListTextAndIconContentPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OptionStyleListTextOnlyContentPreview$lambda$46(int i, Composer composer, int i2) {
        OptionStyleListTextOnlyContentPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OptionStyleListTitleAndIconContentPreview$lambda$38(int i, Composer composer, int i2) {
        OptionStyleListTitleAndIconContentPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OptionTextAndIconContent$lambda$39(OptionStyle optionStyle, int i, Composer composer, int i2) {
        OptionTextAndIconContent(optionStyle, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OptionTextOnlyContent$lambda$43(OptionStyle optionStyle, int i, Composer composer, int i2) {
        OptionTextOnlyContent(optionStyle, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OptionTitleAndIconContent$lambda$35(OptionStyle optionStyle, int i, Composer composer, int i2) {
        OptionTitleAndIconContent(optionStyle, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview$lambda$16(Function2 function2, int i, Composer composer, int i2) {
        Preview(function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x070f  */
    /* JADX WARN: Removed duplicated region for block: B:123:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x06fb  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00f9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void Option(Modifier modifier, OptionStyle optionStyle, IconInterface iconInterface, String str, String str2, List<Tag> list, Function0<Unit> function0, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        IconInterface iconInterface2;
        int i4;
        int i5;
        String str3;
        int i6;
        final List<Tag> list2;
        int i7;
        Composer composer2;
        final OptionStyle optionStyle2;
        final Function0<Unit> function02;
        final List<Tag> list3;
        final Modifier modifier3;
        final IconInterface iconInterface3;
        final String str4;
        ScopeUpdateScope endRestartGroup;
        TextStyle body2;
        float f;
        TextStyle h6;
        Function0<Unit> function03;
        Modifier m687clickableoSLSa3U$default;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        Composer startRestartGroup = composer.startRestartGroup(-82062638);
        ComposerKt.sourceInformation(startRestartGroup, "C(Option)N(modifier,style,icon,title,subtitle,tags,onClick)82@2853L6,84@2924L6,87@3029L6,88@3106L12,89@3165L6,80@2787L2615:Option.kt#6rgw39");
        int i13 = i2 & 1;
        if (i13 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = (startRestartGroup.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        int i14 = i2 & 2;
        if (i14 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= startRestartGroup.changed(optionStyle == null ? -1 : optionStyle.ordinal()) ? 32 : 16;
        }
        int i15 = i2 & 4;
        if (i15 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            iconInterface2 = iconInterface;
            i3 |= startRestartGroup.changedInstance(iconInterface2) ? 256 : 128;
            i4 = i2 & 8;
            if (i4 == 0) {
                i3 |= 3072;
            } else if ((i & 3072) == 0) {
                i3 |= startRestartGroup.changed(str) ? 2048 : 1024;
                i5 = i2 & 16;
                if (i5 != 0) {
                    i3 |= 24576;
                } else if ((i & 24576) == 0) {
                    str3 = str2;
                    i3 |= startRestartGroup.changed(str3) ? 16384 : 8192;
                    i6 = i2 & 32;
                    if (i6 == 0) {
                        i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                        list2 = list;
                    } else {
                        list2 = list;
                        if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                            i3 |= startRestartGroup.changedInstance(list2) ? 131072 : 65536;
                        }
                    }
                    i7 = i2 & 64;
                    if (i7 == 0) {
                        i3 |= 1572864;
                    } else if ((i & 1572864) == 0) {
                        i3 |= startRestartGroup.changedInstance(function0) ? 1048576 : 524288;
                    }
                    if (startRestartGroup.shouldExecute((i3 & 599187) == 599186, i3 & 1)) {
                        composer2 = startRestartGroup;
                        composer2.skipToGroupEnd();
                        optionStyle2 = optionStyle;
                        function02 = function0;
                        list3 = list2;
                        modifier3 = modifier2;
                        iconInterface3 = iconInterface2;
                        str4 = str;
                    } else {
                        Modifier.Companion companion = i13 != 0 ? Modifier.INSTANCE : modifier2;
                        OptionStyle optionStyle3 = i14 != 0 ? OptionStyle.Choice : optionStyle;
                        IconInterface iconInterface4 = i15 != 0 ? null : iconInterface2;
                        String str5 = i4 != 0 ? null : str;
                        String str6 = i5 != 0 ? null : str3;
                        if (i6 != 0) {
                            list2 = CollectionsKt.emptyList();
                        }
                        Function0<Unit> function04 = i7 != 0 ? null : function0;
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-82062638, i3, -1, "com.moneyfarm.sections.guidedjourney.composables.Option (Option.kt:54)");
                        }
                        if (str5 == null) {
                            startRestartGroup.startReplaceGroup(-891264927);
                            ComposerKt.sourceInformation(startRestartGroup, "58@2270L10");
                            body2 = MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getBody1();
                            startRestartGroup.endReplaceGroup();
                        } else {
                            startRestartGroup.startReplaceGroup(-891212351);
                            ComposerKt.sourceInformation(startRestartGroup, "60@2323L10");
                            body2 = MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getBody2();
                            startRestartGroup.endReplaceGroup();
                        }
                        int i16 = WhenMappings.$EnumSwitchMapping$0[optionStyle3.ordinal()];
                        if (i16 == 1) {
                            startRestartGroup.startReplaceGroup(-891113337);
                            ComposerKt.sourceInformation(startRestartGroup, "66@2478L10");
                            f = ICON_SIZE_CHOICE;
                            h6 = MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getH6();
                            startRestartGroup.endReplaceGroup();
                            Unit unit = Unit.INSTANCE;
                        } else if (i16 == 2) {
                            startRestartGroup.startReplaceGroup(-890979355);
                            ComposerKt.sourceInformation(startRestartGroup, "71@2611L10");
                            f = ICON_SIZE_GRID;
                            h6 = MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getLabel2();
                            startRestartGroup.endReplaceGroup();
                            Unit unit2 = Unit.INSTANCE;
                        } else {
                            if (i16 != 3) {
                                startRestartGroup.startReplaceGroup(-1552767360);
                                startRestartGroup.endReplaceGroup();
                                throw new NoWhenBranchMatchedException();
                            }
                            startRestartGroup.startReplaceGroup(-890843451);
                            ComposerKt.sourceInformation(startRestartGroup, "76@2748L10");
                            f = ICON_SIZE_LIST;
                            h6 = MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getLabel2();
                            startRestartGroup.endReplaceGroup();
                            Unit unit3 = Unit.INSTANCE;
                        }
                        TextStyle textStyle = h6;
                        Modifier m658borderxT4_qwU = BorderKt.m658borderxT4_qwU(BackgroundKt.m646backgroundbw27NRU$default(ClipKt.clip(companion, MoneyfarmTheme.INSTANCE.getShapes(startRestartGroup, MoneyfarmTheme.$stable).getMedium()), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getSpace().getSecondary().m12634getRegular0d7_KjU(), null, 2, null), CardBorder.Default.INSTANCE.getBorderStroke(startRestartGroup, 6).getWidth(), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getInterface().getNeutral().m12585getLight0d7_KjU(), MoneyfarmTheme.INSTANCE.getShapes(startRestartGroup, MoneyfarmTheme.$stable).getMedium());
                        if (function04 == null) {
                            m687clickableoSLSa3U$default = m658borderxT4_qwU;
                            function03 = function04;
                        } else {
                            function03 = function04;
                            m687clickableoSLSa3U$default = ClickableKt.m687clickableoSLSa3U$default(m658borderxT4_qwU, false, null, null, null, function04, 15, null);
                        }
                        Modifier m1221padding3ABfNKs = PaddingKt.m1221padding3ABfNKs(m687clickableoSLSa3U$default, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
                        Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, startRestartGroup, 48);
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                        CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
                        Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, m1221padding3ABfNKs);
                        Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                        Modifier modifier4 = companion;
                        OptionStyle optionStyle4 = optionStyle3;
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
                        Updater.m5404setimpl(m5397constructorimpl, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                            m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                            m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
                        }
                        Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, -979234765, "C109@3730L1491:Option.kt#6rgw39");
                        int i17 = WhenMappings.$EnumSwitchMapping$0[optionStyle4.ordinal()];
                        if (i17 == 1) {
                            startRestartGroup.startReplaceGroup(-979239540);
                            ComposerKt.sourceInformation(startRestartGroup, "");
                            if (iconInterface4 == null) {
                                startRestartGroup.startReplaceGroup(-979239541);
                                startRestartGroup.endReplaceGroup();
                            } else {
                                startRestartGroup.startReplaceGroup(-979239540);
                                ComposerKt.sourceInformation(startRestartGroup, "*97@3463L34,98@3514L9");
                                m18857IconziNgDLE(iconInterface4, f, startRestartGroup, (i3 >> 6) & 14);
                                SpacersKt.Spacer8(startRestartGroup, 0);
                                Unit unit4 = Unit.INSTANCE;
                                startRestartGroup.endReplaceGroup();
                                Unit unit5 = Unit.INSTANCE;
                            }
                            startRestartGroup.endReplaceGroup();
                        } else if (i17 == 2) {
                            startRestartGroup.startReplaceGroup(-979113494);
                            startRestartGroup.endReplaceGroup();
                            Unit unit6 = Unit.INSTANCE;
                        } else {
                            if (i17 != 3) {
                                startRestartGroup.startReplaceGroup(-1832705212);
                                startRestartGroup.endReplaceGroup();
                                throw new NoWhenBranchMatchedException();
                            }
                            startRestartGroup.startReplaceGroup(-979068885);
                            ComposerKt.sourceInformation(startRestartGroup, "");
                            if (iconInterface4 == null) {
                                startRestartGroup.startReplaceGroup(-979068886);
                                startRestartGroup.endReplaceGroup();
                            } else {
                                startRestartGroup.startReplaceGroup(-979068885);
                                ComposerKt.sourceInformation(startRestartGroup, "*104@3635L34,105@3686L10");
                                m18857IconziNgDLE(iconInterface4, f, startRestartGroup, (i3 >> 6) & 14);
                                SpacersKt.Spacer16(startRestartGroup, 0);
                                Unit unit7 = Unit.INSTANCE;
                                startRestartGroup.endReplaceGroup();
                                Unit unit8 = Unit.INSTANCE;
                            }
                            startRestartGroup.endReplaceGroup();
                        }
                        Modifier weight$default = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), startRestartGroup, 0);
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                        CompositionLocalMap currentCompositionLocalMap2 = startRestartGroup.getCurrentCompositionLocalMap();
                        Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(startRestartGroup, weight$default);
                        Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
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
                        Updater.m5404setimpl(m5397constructorimpl2, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5404setimpl(m5397constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (m5397constructorimpl2.getInserting() || !Intrinsics.areEqual(m5397constructorimpl2.rememberedValue(), Integer.valueOf(hashCode2))) {
                            m5397constructorimpl2.updateRememberedValue(Integer.valueOf(hashCode2));
                            m5397constructorimpl2.apply(Integer.valueOf(hashCode2), setCompositeKeyHash2);
                        }
                        Updater.m5404setimpl(m5397constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, -742003382, "C:Option.kt#6rgw39");
                        int i18 = WhenMappings.$EnumSwitchMapping$0[optionStyle4.ordinal()];
                        if (i18 == 1) {
                            i8 = 3;
                            i9 = 0;
                            startRestartGroup.startReplaceGroup(-741993804);
                            startRestartGroup.endReplaceGroup();
                            Unit unit9 = Unit.INSTANCE;
                        } else if (i18 != 2) {
                            i8 = 3;
                            if (i18 != 3) {
                                startRestartGroup.startReplaceGroup(-2102146703);
                                startRestartGroup.endReplaceGroup();
                                throw new NoWhenBranchMatchedException();
                            }
                            startRestartGroup.startReplaceGroup(-741803340);
                            startRestartGroup.endReplaceGroup();
                            Unit unit10 = Unit.INSTANCE;
                            i9 = 0;
                        } else {
                            i8 = 3;
                            startRestartGroup.startReplaceGroup(-741944886);
                            ComposerKt.sourceInformation(startRestartGroup, "");
                            if (iconInterface4 == null) {
                                startRestartGroup.startReplaceGroup(-741944887);
                                startRestartGroup.endReplaceGroup();
                                i9 = 0;
                            } else {
                                startRestartGroup.startReplaceGroup(-741944886);
                                ComposerKt.sourceInformation(startRestartGroup, "*117@3947L34,118@4002L9");
                                m18857IconziNgDLE(iconInterface4, f, startRestartGroup, (i3 >> 6) & 14);
                                i9 = 0;
                                SpacersKt.Spacer8(startRestartGroup, 0);
                                Unit unit11 = Unit.INSTANCE;
                                startRestartGroup.endReplaceGroup();
                                Unit unit12 = Unit.INSTANCE;
                            }
                            startRestartGroup.endReplaceGroup();
                        }
                        if (list2.isEmpty()) {
                            composer2 = startRestartGroup;
                            i10 = i8;
                            i11 = i9;
                            i12 = 1;
                            composer2.startReplaceGroup(-745838858);
                        } else {
                            startRestartGroup.startReplaceGroup(-741733869);
                            ComposerKt.sourceInformation(startRestartGroup, "128@4334L213,125@4138L409");
                            Arrangement.HorizontalOrVertical m1080spacedBy0680j_4 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12348getXxsD9Ej5fM());
                            Arrangement.HorizontalOrVertical m1080spacedBy0680j_42 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12348getXxsD9Ej5fM());
                            ComposableLambda rememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1067593684, true, new Function3() { // from class: com.moneyfarm.sections.guidedjourney.composables.OptionKt$$ExternalSyntheticLambda26
                                @Override // kotlin.jvm.functions.Function3
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    Unit Option$lambda$10$lambda$9$lambda$6;
                                    Option$lambda$10$lambda$9$lambda$6 = OptionKt.Option$lambda$10$lambda$9$lambda$6(list2, (FlowRowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                                    return Option$lambda$10$lambda$9$lambda$6;
                                }
                            }, startRestartGroup, 54);
                            i11 = i9;
                            i10 = i8;
                            i12 = 1;
                            FlowLayoutKt.FlowRow(null, m1080spacedBy0680j_4, m1080spacedBy0680j_42, null, 0, 0, rememberComposableLambda, startRestartGroup, 1572864, 57);
                            composer2 = startRestartGroup;
                            if (str5 == null && str6 == null) {
                                composer2.startReplaceGroup(-745838858);
                            } else {
                                composer2.startReplaceGroup(-741269179);
                                ComposerKt.sourceInformation(composer2, "137@4626L9");
                                SpacersKt.Spacer4(composer2, i11);
                            }
                            composer2.endReplaceGroup();
                        }
                        composer2.endReplaceGroup();
                        if (str5 == null) {
                            composer2.startReplaceGroup(-741178350);
                            composer2.endReplaceGroup();
                        } else {
                            composer2.startReplaceGroup(-741178349);
                            ComposerKt.sourceInformation(composer2, "*145@4833L6,142@4710L166");
                            Composer composer3 = composer2;
                            TextKt.m2626Text4IGK_g(str5, (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(composer2, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, textStyle, composer3, (i3 >> 9) & 14, 0, 65530);
                            composer2 = composer3;
                            if (str6 != null) {
                                composer2.startReplaceGroup(-1564349844);
                                ComposerKt.sourceInformation(composer2, "149@4938L9");
                                SpacersKt.Spacer4(composer2, i11);
                            } else {
                                composer2.startReplaceGroup(-1569229027);
                            }
                            composer2.endReplaceGroup();
                            Unit unit13 = Unit.INSTANCE;
                            composer2.endReplaceGroup();
                            Unit unit14 = Unit.INSTANCE;
                        }
                        if (str6 == null) {
                            composer2.startReplaceGroup(-740868443);
                            composer2.endReplaceGroup();
                            str3 = str6;
                        } else {
                            composer2.startReplaceGroup(-740868442);
                            ComposerKt.sourceInformation(composer2, "*157@5150L6,154@5025L172");
                            Composer composer4 = composer2;
                            String str7 = str6;
                            TextKt.m2626Text4IGK_g(str7, (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(composer2, MoneyfarmTheme.$stable).getText().getParagraph().m12679getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, body2, composer4, (i3 >> 12) & 14, 0, 65530);
                            str3 = str7;
                            composer2 = composer4;
                            Unit unit15 = Unit.INSTANCE;
                            composer2.endReplaceGroup();
                            Unit unit16 = Unit.INSTANCE;
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        int i19 = WhenMappings.$EnumSwitchMapping$0[optionStyle4.ordinal()];
                        if (i19 == i12) {
                            composer2.startReplaceGroup(-1832644904);
                            ComposerKt.sourceInformation(composer2, "163@5280L34");
                            ChevronKt.m11403ChevronFNF3uiM(null, null, 0L, composer2, 6, 6);
                            composer2.endReplaceGroup();
                            Unit unit17 = Unit.INSTANCE;
                        } else if (i19 == 2) {
                            composer2.startReplaceGroup(-977350710);
                            composer2.endReplaceGroup();
                            Unit unit18 = Unit.INSTANCE;
                        } else {
                            if (i19 != i10) {
                                composer2.startReplaceGroup(-1832646341);
                                composer2.endReplaceGroup();
                                throw new NoWhenBranchMatchedException();
                            }
                            composer2.startReplaceGroup(-977314998);
                            composer2.endReplaceGroup();
                            Unit unit19 = Unit.INSTANCE;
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
                        IconInterface iconInterface5 = iconInterface4;
                        list3 = list2;
                        iconInterface3 = iconInterface5;
                        str4 = str5;
                        function02 = function03;
                        modifier3 = modifier4;
                        optionStyle2 = optionStyle4;
                    }
                    final String str8 = str3;
                    endRestartGroup = composer2.endRestartGroup();
                    if (endRestartGroup == null) {
                        endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.guidedjourney.composables.OptionKt$$ExternalSyntheticLambda27
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                Unit Option$lambda$11;
                                Option$lambda$11 = OptionKt.Option$lambda$11(Modifier.this, optionStyle2, iconInterface3, str4, str8, list3, function02, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                                return Option$lambda$11;
                            }
                        });
                        return;
                    }
                    return;
                }
                str3 = str2;
                i6 = i2 & 32;
                if (i6 == 0) {
                }
                i7 = i2 & 64;
                if (i7 == 0) {
                }
                if (startRestartGroup.shouldExecute((i3 & 599187) == 599186, i3 & 1)) {
                }
                final String str82 = str3;
                endRestartGroup = composer2.endRestartGroup();
                if (endRestartGroup == null) {
                }
            }
            i5 = i2 & 16;
            if (i5 != 0) {
            }
            str3 = str2;
            i6 = i2 & 32;
            if (i6 == 0) {
            }
            i7 = i2 & 64;
            if (i7 == 0) {
            }
            if (startRestartGroup.shouldExecute((i3 & 599187) == 599186, i3 & 1)) {
            }
            final String str822 = str3;
            endRestartGroup = composer2.endRestartGroup();
            if (endRestartGroup == null) {
            }
        }
        iconInterface2 = iconInterface;
        i4 = i2 & 8;
        if (i4 == 0) {
        }
        i5 = i2 & 16;
        if (i5 != 0) {
        }
        str3 = str2;
        i6 = i2 & 32;
        if (i6 == 0) {
        }
        i7 = i2 & 64;
        if (i7 == 0) {
        }
        if (startRestartGroup.shouldExecute((i3 & 599187) == 599186, i3 & 1)) {
        }
        final String str8222 = str3;
        endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Option$lambda$10$lambda$9$lambda$6(List list, FlowRowScope FlowRow, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(FlowRow, "$this$FlowRow");
        ComposerKt.sourceInformation(composer, "C*130@4436L71,130@4408L99:Option.kt#6rgw39");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1067593684, i, -1, "com.moneyfarm.sections.guidedjourney.composables.Option.<anonymous>.<anonymous>.<anonymous> (Option.kt:129)");
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                final Tag tag = (Tag) it.next();
                MfTag.INSTANCE.WithText(tag.getStyle(), null, null, ComposableLambdaKt.rememberComposableLambda(-876860334, true, new Function2() { // from class: com.moneyfarm.sections.guidedjourney.composables.OptionKt$$ExternalSyntheticLambda23
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit Option$lambda$10$lambda$9$lambda$6$lambda$5$lambda$4;
                        Option$lambda$10$lambda$9$lambda$6$lambda$5$lambda$4 = OptionKt.Option$lambda$10$lambda$9$lambda$6$lambda$5$lambda$4(Tag.this, (Composer) obj, ((Integer) obj2).intValue());
                        return Option$lambda$10$lambda$9$lambda$6$lambda$5$lambda$4;
                    }
                }, composer, 54), composer, (MfTag.$stable << 12) | 3072, 6);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Option$lambda$10$lambda$9$lambda$6$lambda$5$lambda$4(Tag tag, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C131@4466L15:Option.kt#6rgw39");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-876860334, i, -1, "com.moneyfarm.sections.guidedjourney.composables.Option.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (Option.kt:131)");
            }
            TextKt.m2626Text4IGK_g(tag.getLabel(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* renamed from: Icon-ziNgDLE, reason: not valid java name */
    private static final void m18857IconziNgDLE(final IconInterface iconInterface, final float f, Composer composer, final int i) {
        int i2;
        Composer startRestartGroup = composer.startRestartGroup(1573472879);
        ComposerKt.sourceInformation(startRestartGroup, "C(Icon)N(icon,size:c#ui.unit.Dp)177@5608L6,178@5681L6,173@5468L253:Option.kt#6rgw39");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(iconInterface) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changed(f) ? 32 : 16;
        }
        if (!startRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1573472879, i2, -1, "com.moneyfarm.sections.guidedjourney.composables.Icon (Option.kt:173)");
            }
            UniconKt.m12228UniconWithRoundBGlqbfp2Q(iconInterface, null, SizeKt.m1273size3ABfNKs(Modifier.INSTANCE, f), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getInterface().getFeedback().getTip().m12566getLightest0d7_KjU(), 0.0f, MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getInterface().getFeedback().getTip().m12568getStrong0d7_KjU(), false, 0, startRestartGroup, (i2 & 14) | 48, 208);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.guidedjourney.composables.OptionKt$$ExternalSyntheticLambda30
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Icon_ziNgDLE$lambda$12;
                    Icon_ziNgDLE$lambda$12 = OptionKt.Icon_ziNgDLE$lambda$12(IconInterface.this, f, i, (Composer) obj, ((Integer) obj2).intValue());
                    return Icon_ziNgDLE$lambda$12;
                }
            });
        }
    }

    private static final void Preview(final Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i) {
        int i2;
        Composer startRestartGroup = composer.startRestartGroup(-1311539413);
        ComposerKt.sourceInformation(startRestartGroup, "C(Preview)N(content)183@5809L140,183@5794L155:Option.kt#6rgw39");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(function2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1311539413, i2, -1, "com.moneyfarm.sections.guidedjourney.composables.Preview (Option.kt:182)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(2000916647, true, new Function2() { // from class: com.moneyfarm.sections.guidedjourney.composables.OptionKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Preview$lambda$15;
                    Preview$lambda$15 = OptionKt.Preview$lambda$15(Function2.this, (Composer) obj, ((Integer) obj2).intValue());
                    return Preview$lambda$15;
                }
            }, startRestartGroup, 54), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.guidedjourney.composables.OptionKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Preview$lambda$16;
                    Preview$lambda$16 = OptionKt.Preview$lambda$16(Function2.this, i, (Composer) obj, ((Integer) obj2).intValue());
                    return Preview$lambda$16;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview$lambda$15(final Function2 function2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C184@5827L116,184@5819L124:Option.kt#6rgw39");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2000916647, i, -1, "com.moneyfarm.sections.guidedjourney.composables.Preview.<anonymous> (Option.kt:184)");
            }
            SurfaceKt.m2553SurfaceFjzlyU(null, null, 0L, 0L, null, 0.0f, ComposableLambdaKt.rememberComposableLambda(1602627819, true, new Function2() { // from class: com.moneyfarm.sections.guidedjourney.composables.OptionKt$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Preview$lambda$15$lambda$14;
                    Preview$lambda$15$lambda$14 = OptionKt.Preview$lambda$15$lambda$14(Function2.this, (Composer) obj, ((Integer) obj2).intValue());
                    return Preview$lambda$15$lambda$14;
                }
            }, composer, 54), composer, 1572864, 63);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview$lambda$15$lambda$14(Function2 function2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C185@5841L92:Option.kt#6rgw39");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1602627819, i, -1, "com.moneyfarm.sections.guidedjourney.composables.Preview.<anonymous>.<anonymous> (Option.kt:185)");
            }
            Modifier m1221padding3ABfNKs = PaddingKt.m1221padding3ABfNKs(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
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
            ComposerKt.sourceInformationMarkerStart(composer, -834863799, "C186@5910L9:Option.kt#6rgw39");
            function2.invoke(composer, 0);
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

    public static final void OptionSingleLineContent(final OptionStyle style, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(style, "style");
        Composer startRestartGroup = composer.startRestartGroup(-2004938214);
        ComposerKt.sourceInformation(startRestartGroup, "C(OptionSingleLineContent)N(style)194@6034L253:Option.kt#6rgw39");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(style.ordinal()) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2004938214, i2, -1, "com.moneyfarm.sections.guidedjourney.composables.OptionSingleLineContent (Option.kt:194)");
            }
            Option(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), style, HugeIcons.INSTANCE.getIcon("filter-horizontal"), "Option title", "Option subtitle", CollectionsKt.listOf(new Tag(MfTag.Style.Info, "Tag label", null, 4, null)), null, startRestartGroup, ((i2 << 3) & b.p) | 27654 | (HugeIcons.$stable << 6) | (Tag.$stable << 15), 64);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.guidedjourney.composables.OptionKt$$ExternalSyntheticLambda21
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit OptionSingleLineContent$lambda$17;
                    OptionSingleLineContent$lambda$17 = OptionKt.OptionSingleLineContent$lambda$17(OptionStyle.this, i, (Composer) obj, ((Integer) obj2).intValue());
                    return OptionSingleLineContent$lambda$17;
                }
            });
        }
    }

    public static final void OptionStyleChoiceSingleLineContentPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-996578182);
        ComposerKt.sourceInformation(startRestartGroup, "C(OptionStyleChoiceSingleLineContentPreview)209@6446L97:Option.kt#6rgw39");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-996578182, i, -1, "com.moneyfarm.sections.guidedjourney.composables.OptionStyleChoiceSingleLineContentPreview (Option.kt:208)");
            }
            Preview(ComposableSingletons$OptionKt.INSTANCE.m18777getLambda$2075014633$app_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.guidedjourney.composables.OptionKt$$ExternalSyntheticLambda24
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit OptionStyleChoiceSingleLineContentPreview$lambda$18;
                    OptionStyleChoiceSingleLineContentPreview$lambda$18 = OptionKt.OptionStyleChoiceSingleLineContentPreview$lambda$18(i, (Composer) obj, ((Integer) obj2).intValue());
                    return OptionStyleChoiceSingleLineContentPreview$lambda$18;
                }
            });
        }
    }

    public static final void OptionStyleGridSingleLineContentPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(44280927);
        ComposerKt.sourceInformation(startRestartGroup, "C(OptionStyleGridSingleLineContentPreview)220@6702L95:Option.kt#6rgw39");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(44280927, i, -1, "com.moneyfarm.sections.guidedjourney.composables.OptionStyleGridSingleLineContentPreview (Option.kt:219)");
            }
            Preview(ComposableSingletons$OptionKt.INSTANCE.getLambda$1830866236$app_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.guidedjourney.composables.OptionKt$$ExternalSyntheticLambda22
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit OptionStyleGridSingleLineContentPreview$lambda$19;
                    OptionStyleGridSingleLineContentPreview$lambda$19 = OptionKt.OptionStyleGridSingleLineContentPreview$lambda$19(i, (Composer) obj, ((Integer) obj2).intValue());
                    return OptionStyleGridSingleLineContentPreview$lambda$19;
                }
            });
        }
    }

    public static final void OptionStyleListSingleLineContentPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-331891785);
        ComposerKt.sourceInformation(startRestartGroup, "C(OptionStyleListSingleLineContentPreview)231@6956L95:Option.kt#6rgw39");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-331891785, i, -1, "com.moneyfarm.sections.guidedjourney.composables.OptionStyleListSingleLineContentPreview (Option.kt:230)");
            }
            Preview(ComposableSingletons$OptionKt.INSTANCE.getLambda$1454693524$app_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.guidedjourney.composables.OptionKt$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit OptionStyleListSingleLineContentPreview$lambda$20;
                    OptionStyleListSingleLineContentPreview$lambda$20 = OptionKt.OptionStyleListSingleLineContentPreview$lambda$20(i, (Composer) obj, ((Integer) obj2).intValue());
                    return OptionStyleListSingleLineContentPreview$lambda$20;
                }
            });
        }
    }

    public static final void OptionMultiLineContent(final OptionStyle style, Composer composer, final int i) {
        Intrinsics.checkNotNullParameter(style, "style");
        Composer startRestartGroup = composer.startRestartGroup(167333);
        ComposerKt.sourceInformation(startRestartGroup, "C(OptionMultiLineContent)N(style)240@7135L376:Option.kt#6rgw39");
        int i2 = (i & 6) == 0 ? (startRestartGroup.changed(style.ordinal()) ? 4 : 2) | i : i;
        if (!startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(167333, i2, -1, "com.moneyfarm.sections.guidedjourney.composables.OptionMultiLineContent (Option.kt:240)");
            }
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            HugeIcons icon = HugeIcons.INSTANCE.getIcon("filter-horizontal");
            List createListBuilder = CollectionsKt.createListBuilder();
            for (int i3 = 0; i3 < 7; i3++) {
                createListBuilder.add(new Tag(MfTag.Style.Info, "Tag label", null, 4, null));
            }
            Unit unit = Unit.INSTANCE;
            Option(fillMaxWidth$default, style, icon, "Option with very very very very very very very very long title", "Option with very very very very very very very very long subtitle", CollectionsKt.build(createListBuilder), null, startRestartGroup, ((i2 << 3) & b.p) | 27654 | (HugeIcons.$stable << 6), 64);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.guidedjourney.composables.OptionKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit OptionMultiLineContent$lambda$23;
                    OptionMultiLineContent$lambda$23 = OptionKt.OptionMultiLineContent$lambda$23(OptionStyle.this, i, (Composer) obj, ((Integer) obj2).intValue());
                    return OptionMultiLineContent$lambda$23;
                }
            });
        }
    }

    public static final void OptionStyleChoiceMultiLineContentPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(539626285);
        ComposerKt.sourceInformation(startRestartGroup, "C(OptionStyleChoiceMultiLineContentPreview)255@7669L96:Option.kt#6rgw39");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(539626285, i, -1, "com.moneyfarm.sections.guidedjourney.composables.OptionStyleChoiceMultiLineContentPreview (Option.kt:254)");
            }
            Preview(ComposableSingletons$OptionKt.INSTANCE.getLambda$89196016$app_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.guidedjourney.composables.OptionKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit OptionStyleChoiceMultiLineContentPreview$lambda$24;
                    OptionStyleChoiceMultiLineContentPreview$lambda$24 = OptionKt.OptionStyleChoiceMultiLineContentPreview$lambda$24(i, (Composer) obj, ((Integer) obj2).intValue());
                    return OptionStyleChoiceMultiLineContentPreview$lambda$24;
                }
            });
        }
    }

    public static final void OptionStyleGridMultiLineContentPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-812270936);
        ComposerKt.sourceInformation(startRestartGroup, "C(OptionStyleGridMultiLineContentPreview)266@7923L94:Option.kt#6rgw39");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-812270936, i, -1, "com.moneyfarm.sections.guidedjourney.composables.OptionStyleGridMultiLineContentPreview (Option.kt:265)");
            }
            Preview(ComposableSingletons$OptionKt.INSTANCE.m18775getLambda$2001565141$app_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.guidedjourney.composables.OptionKt$$ExternalSyntheticLambda17
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit OptionStyleGridMultiLineContentPreview$lambda$25;
                    OptionStyleGridMultiLineContentPreview$lambda$25 = OptionKt.OptionStyleGridMultiLineContentPreview$lambda$25(i, (Composer) obj, ((Integer) obj2).intValue());
                    return OptionStyleGridMultiLineContentPreview$lambda$25;
                }
            });
        }
    }

    public static final void OptionStyleListMultiLineContentPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-1240047536);
        ComposerKt.sourceInformation(startRestartGroup, "C(OptionStyleListMultiLineContentPreview)277@8175L94:Option.kt#6rgw39");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1240047536, i, -1, "com.moneyfarm.sections.guidedjourney.composables.OptionStyleListMultiLineContentPreview (Option.kt:276)");
            }
            Preview(ComposableSingletons$OptionKt.INSTANCE.getLambda$1865625555$app_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.guidedjourney.composables.OptionKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit OptionStyleListMultiLineContentPreview$lambda$26;
                    OptionStyleListMultiLineContentPreview$lambda$26 = OptionKt.OptionStyleListMultiLineContentPreview$lambda$26(i, (Composer) obj, ((Integer) obj2).intValue());
                    return OptionStyleListMultiLineContentPreview$lambda$26;
                }
            });
        }
    }

    public static final void OptionNoIconContent(OptionStyle style, Composer composer, final int i) {
        int i2;
        final OptionStyle optionStyle;
        Intrinsics.checkNotNullParameter(style, "style");
        Composer startRestartGroup = composer.startRestartGroup(1117488152);
        ComposerKt.sourceInformation(startRestartGroup, "C(OptionNoIconContent)N(style)286@8350L214:Option.kt#6rgw39");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(style.ordinal()) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            optionStyle = style;
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1117488152, i2, -1, "com.moneyfarm.sections.guidedjourney.composables.OptionNoIconContent (Option.kt:286)");
            }
            optionStyle = style;
            Option(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), optionStyle, null, "Option title", "Option subtitle", CollectionsKt.listOf(new Tag(MfTag.Style.Info, "Tag label", null, 4, null)), null, startRestartGroup, ((i2 << 3) & b.p) | 27654 | (Tag.$stable << 15), 68);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.guidedjourney.composables.OptionKt$$ExternalSyntheticLambda31
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit OptionNoIconContent$lambda$27;
                    OptionNoIconContent$lambda$27 = OptionKt.OptionNoIconContent$lambda$27(OptionStyle.this, i, (Composer) obj, ((Integer) obj2).intValue());
                    return OptionNoIconContent$lambda$27;
                }
            });
        }
    }

    public static final void OptionStyleChoiceNoIconContentPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(733651832);
        ComposerKt.sourceInformation(startRestartGroup, "C(OptionStyleChoiceNoIconContentPreview)300@8719L93:Option.kt#6rgw39");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(733651832, i, -1, "com.moneyfarm.sections.guidedjourney.composables.OptionStyleChoiceNoIconContentPreview (Option.kt:299)");
            }
            Preview(ComposableSingletons$OptionKt.INSTANCE.m18773getLambda$1244375147$app_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.guidedjourney.composables.OptionKt$$ExternalSyntheticLambda20
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit OptionStyleChoiceNoIconContentPreview$lambda$28;
                    OptionStyleChoiceNoIconContentPreview$lambda$28 = OptionKt.OptionStyleChoiceNoIconContentPreview$lambda$28(i, (Composer) obj, ((Integer) obj2).intValue());
                    return OptionStyleChoiceNoIconContentPreview$lambda$28;
                }
            });
        }
    }

    public static final void OptionStyleGridNoIconContentPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(2093129181);
        ComposerKt.sourceInformation(startRestartGroup, "C(OptionStyleGridNoIconContentPreview)311@8967L91:Option.kt#6rgw39");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2093129181, i, -1, "com.moneyfarm.sections.guidedjourney.composables.OptionStyleGridNoIconContentPreview (Option.kt:310)");
            }
            Preview(ComposableSingletons$OptionKt.INSTANCE.m18774getLambda$1895516870$app_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.guidedjourney.composables.OptionKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit OptionStyleGridNoIconContentPreview$lambda$29;
                    OptionStyleGridNoIconContentPreview$lambda$29 = OptionKt.OptionStyleGridNoIconContentPreview$lambda$29(i, (Composer) obj, ((Integer) obj2).intValue());
                    return OptionStyleGridNoIconContentPreview$lambda$29;
                }
            });
        }
    }

    public static final void OptionStyleListNoIconContentPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-55305931);
        ComposerKt.sourceInformation(startRestartGroup, "C(OptionStyleListNoIconContentPreview)322@9213L91:Option.kt#6rgw39");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-55305931, i, -1, "com.moneyfarm.sections.guidedjourney.composables.OptionStyleListNoIconContentPreview (Option.kt:321)");
            }
            Preview(ComposableSingletons$OptionKt.INSTANCE.getLambda$251015314$app_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.guidedjourney.composables.OptionKt$$ExternalSyntheticLambda14
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit OptionStyleListNoIconContentPreview$lambda$30;
                    OptionStyleListNoIconContentPreview$lambda$30 = OptionKt.OptionStyleListNoIconContentPreview$lambda$30(i, (Composer) obj, ((Integer) obj2).intValue());
                    return OptionStyleListNoIconContentPreview$lambda$30;
                }
            });
        }
    }

    public static final void OptionNoTagsContent(OptionStyle style, Composer composer, final int i) {
        int i2;
        final OptionStyle optionStyle;
        Intrinsics.checkNotNullParameter(style, "style");
        Composer startRestartGroup = composer.startRestartGroup(-1778791496);
        ComposerKt.sourceInformation(startRestartGroup, "C(OptionNoTagsContent)N(style)331@9385L168:Option.kt#6rgw39");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(style.ordinal()) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            optionStyle = style;
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1778791496, i2, -1, "com.moneyfarm.sections.guidedjourney.composables.OptionNoTagsContent (Option.kt:331)");
            }
            optionStyle = style;
            Option(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), optionStyle, HugeIcons.INSTANCE.getIcon("filter-horizontal"), "Option title", "Option subtitle", null, null, startRestartGroup, ((i2 << 3) & b.p) | 27654 | (HugeIcons.$stable << 6), 96);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.guidedjourney.composables.OptionKt$$ExternalSyntheticLambda15
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit OptionNoTagsContent$lambda$31;
                    OptionNoTagsContent$lambda$31 = OptionKt.OptionNoTagsContent$lambda$31(OptionStyle.this, i, (Composer) obj, ((Integer) obj2).intValue());
                    return OptionNoTagsContent$lambda$31;
                }
            });
        }
    }

    public static final void OptionStyleChoiceNoTagsContentPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(1672330008);
        ComposerKt.sourceInformation(startRestartGroup, "C(OptionStyleChoiceNoTagsContentPreview)343@9708L93:Option.kt#6rgw39");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1672330008, i, -1, "com.moneyfarm.sections.guidedjourney.composables.OptionStyleChoiceNoTagsContentPreview (Option.kt:342)");
            }
            Preview(ComposableSingletons$OptionKt.INSTANCE.m18778getLambda$305696971$app_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.guidedjourney.composables.OptionKt$$ExternalSyntheticLambda34
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit OptionStyleChoiceNoTagsContentPreview$lambda$32;
                    OptionStyleChoiceNoTagsContentPreview$lambda$32 = OptionKt.OptionStyleChoiceNoTagsContentPreview$lambda$32(i, (Composer) obj, ((Integer) obj2).intValue());
                    return OptionStyleChoiceNoTagsContentPreview$lambda$32;
                }
            });
        }
    }

    public static final void OptionStyleGridNoTagsContentPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-1263159939);
        ComposerKt.sourceInformation(startRestartGroup, "C(OptionStyleGridNoTagsContentPreview)354@9956L91:Option.kt#6rgw39");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1263159939, i, -1, "com.moneyfarm.sections.guidedjourney.composables.OptionStyleGridNoTagsContentPreview (Option.kt:353)");
            }
            Preview(ComposableSingletons$OptionKt.INSTANCE.m18780getLambda$956838694$app_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.guidedjourney.composables.OptionKt$$ExternalSyntheticLambda16
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit OptionStyleGridNoTagsContentPreview$lambda$33;
                    OptionStyleGridNoTagsContentPreview$lambda$33 = OptionKt.OptionStyleGridNoTagsContentPreview$lambda$33(i, (Composer) obj, ((Integer) obj2).intValue());
                    return OptionStyleGridNoTagsContentPreview$lambda$33;
                }
            });
        }
    }

    public static final void OptionStyleListNoTagsContentPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(883372245);
        ComposerKt.sourceInformation(startRestartGroup, "C(OptionStyleListNoTagsContentPreview)365@10202L91:Option.kt#6rgw39");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(883372245, i, -1, "com.moneyfarm.sections.guidedjourney.composables.OptionStyleListNoTagsContentPreview (Option.kt:364)");
            }
            Preview(ComposableSingletons$OptionKt.INSTANCE.getLambda$1189693490$app_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.guidedjourney.composables.OptionKt$$ExternalSyntheticLambda19
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit OptionStyleListNoTagsContentPreview$lambda$34;
                    OptionStyleListNoTagsContentPreview$lambda$34 = OptionKt.OptionStyleListNoTagsContentPreview$lambda$34(i, (Composer) obj, ((Integer) obj2).intValue());
                    return OptionStyleListNoTagsContentPreview$lambda$34;
                }
            });
        }
    }

    public static final void OptionTitleAndIconContent(OptionStyle style, Composer composer, final int i) {
        int i2;
        final OptionStyle optionStyle;
        Intrinsics.checkNotNullParameter(style, "style");
        Composer startRestartGroup = composer.startRestartGroup(710795382);
        ComposerKt.sourceInformation(startRestartGroup, "C(OptionTitleAndIconContent)N(style)374@10380L134:Option.kt#6rgw39");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(style.ordinal()) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            optionStyle = style;
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(710795382, i2, -1, "com.moneyfarm.sections.guidedjourney.composables.OptionTitleAndIconContent (Option.kt:374)");
            }
            optionStyle = style;
            Option(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), optionStyle, HugeIcons.INSTANCE.getIcon("filter-horizontal"), "Option title", null, null, null, startRestartGroup, ((i2 << 3) & b.p) | 3078 | (HugeIcons.$stable << 6), b.p);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.guidedjourney.composables.OptionKt$$ExternalSyntheticLambda18
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit OptionTitleAndIconContent$lambda$35;
                    OptionTitleAndIconContent$lambda$35 = OptionKt.OptionTitleAndIconContent$lambda$35(OptionStyle.this, i, (Composer) obj, ((Integer) obj2).intValue());
                    return OptionTitleAndIconContent$lambda$35;
                }
            });
        }
    }

    public static final void OptionStyleChoiceTitleAndIconContentPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(1087626710);
        ComposerKt.sourceInformation(startRestartGroup, "C(OptionStyleChoiceTitleAndIconContentPreview)385@10675L99:Option.kt#6rgw39");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1087626710, i, -1, "com.moneyfarm.sections.guidedjourney.composables.OptionStyleChoiceTitleAndIconContentPreview (Option.kt:384)");
            }
            Preview(ComposableSingletons$OptionKt.INSTANCE.m18776getLambda$202684365$app_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.guidedjourney.composables.OptionKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit OptionStyleChoiceTitleAndIconContentPreview$lambda$36;
                    OptionStyleChoiceTitleAndIconContentPreview$lambda$36 = OptionKt.OptionStyleChoiceTitleAndIconContentPreview$lambda$36(i, (Composer) obj, ((Integer) obj2).intValue());
                    return OptionStyleChoiceTitleAndIconContentPreview$lambda$36;
                }
            });
        }
    }

    public static final void OptionStyleGridTitleAndIconContentPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(625850491);
        ComposerKt.sourceInformation(startRestartGroup, "C(OptionStyleGridTitleAndIconContentPreview)396@10935L97:Option.kt#6rgw39");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(625850491, i, -1, "com.moneyfarm.sections.guidedjourney.composables.OptionStyleGridTitleAndIconContentPreview (Option.kt:395)");
            }
            Preview(ComposableSingletons$OptionKt.INSTANCE.m18779getLambda$452585960$app_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.guidedjourney.composables.OptionKt$$ExternalSyntheticLambda33
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit OptionStyleGridTitleAndIconContentPreview$lambda$37;
                    OptionStyleGridTitleAndIconContentPreview$lambda$37 = OptionKt.OptionStyleGridTitleAndIconContentPreview$lambda$37(i, (Composer) obj, ((Integer) obj2).intValue());
                    return OptionStyleGridTitleAndIconContentPreview$lambda$37;
                }
            });
        }
    }

    public static final void OptionStyleListTitleAndIconContentPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-98872877);
        ComposerKt.sourceInformation(startRestartGroup, "C(OptionStyleListTitleAndIconContentPreview)407@11193L97:Option.kt#6rgw39");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-98872877, i, -1, "com.moneyfarm.sections.guidedjourney.composables.OptionStyleListTitleAndIconContentPreview (Option.kt:406)");
            }
            Preview(ComposableSingletons$OptionKt.INSTANCE.m18772getLambda$1177309328$app_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.guidedjourney.composables.OptionKt$$ExternalSyntheticLambda28
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit OptionStyleListTitleAndIconContentPreview$lambda$38;
                    OptionStyleListTitleAndIconContentPreview$lambda$38 = OptionKt.OptionStyleListTitleAndIconContentPreview$lambda$38(i, (Composer) obj, ((Integer) obj2).intValue());
                    return OptionStyleListTitleAndIconContentPreview$lambda$38;
                }
            });
        }
    }

    public static final void OptionTextAndIconContent(OptionStyle style, Composer composer, final int i) {
        int i2;
        final OptionStyle optionStyle;
        Intrinsics.checkNotNullParameter(style, "style");
        Composer startRestartGroup = composer.startRestartGroup(1165919643);
        ComposerKt.sourceInformation(startRestartGroup, "C(OptionTextAndIconContent)N(style)416@11376L140:Option.kt#6rgw39");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(style.ordinal()) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            optionStyle = style;
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1165919643, i2, -1, "com.moneyfarm.sections.guidedjourney.composables.OptionTextAndIconContent (Option.kt:416)");
            }
            optionStyle = style;
            Option(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), optionStyle, HugeIcons.INSTANCE.getIcon("filter-horizontal"), null, "Option subtitle", null, null, startRestartGroup, ((i2 << 3) & b.p) | 24582 | (HugeIcons.$stable << 6), 104);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.guidedjourney.composables.OptionKt$$ExternalSyntheticLambda25
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit OptionTextAndIconContent$lambda$39;
                    OptionTextAndIconContent$lambda$39 = OptionKt.OptionTextAndIconContent$lambda$39(OptionStyle.this, i, (Composer) obj, ((Integer) obj2).intValue());
                    return OptionTextAndIconContent$lambda$39;
                }
            });
        }
    }

    public static final void OptionStyleChoiceTextAndIconContentPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-878200541);
        ComposerKt.sourceInformation(startRestartGroup, "C(OptionStyleChoiceTextAndIconContentPreview)427@11676L98:Option.kt#6rgw39");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-878200541, i, -1, "com.moneyfarm.sections.guidedjourney.composables.OptionStyleChoiceTextAndIconContentPreview (Option.kt:426)");
            }
            Preview(ComposableSingletons$OptionKt.INSTANCE.getLambda$50007846$app_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.guidedjourney.composables.OptionKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit OptionStyleChoiceTextAndIconContentPreview$lambda$40;
                    OptionStyleChoiceTextAndIconContentPreview$lambda$40 = OptionKt.OptionStyleChoiceTextAndIconContentPreview$lambda$40(i, (Composer) obj, ((Integer) obj2).intValue());
                    return OptionStyleChoiceTextAndIconContentPreview$lambda$40;
                }
            });
        }
    }

    public static final void OptionStyleGridTextAndIconContentPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(1323660766);
        ComposerKt.sourceInformation(startRestartGroup, "C(OptionStyleGridTextAndIconContentPreview)438@11934L96:Option.kt#6rgw39");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1323660766, i, -1, "com.moneyfarm.sections.guidedjourney.composables.OptionStyleGridTextAndIconContentPreview (Option.kt:437)");
            }
            Preview(ComposableSingletons$OptionKt.INSTANCE.getLambda$873230497$app_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.guidedjourney.composables.OptionKt$$ExternalSyntheticLambda29
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit OptionStyleGridTextAndIconContentPreview$lambda$41;
                    OptionStyleGridTextAndIconContentPreview$lambda$41 = OptionKt.OptionStyleGridTextAndIconContentPreview$lambda$41(i, (Composer) obj, ((Integer) obj2).intValue());
                    return OptionStyleGridTextAndIconContentPreview$lambda$41;
                }
            });
        }
    }

    public static final void OptionStyleListTextAndIconContentPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-1747758714);
        ComposerKt.sourceInformation(startRestartGroup, "C(OptionStyleListTextAndIconContentPreview)449@12190L96:Option.kt#6rgw39");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1747758714, i, -1, "com.moneyfarm.sections.guidedjourney.composables.OptionStyleListTextAndIconContentPreview (Option.kt:448)");
            }
            Preview(ComposableSingletons$OptionKt.INSTANCE.getLambda$2096778313$app_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.guidedjourney.composables.OptionKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit OptionStyleListTextAndIconContentPreview$lambda$42;
                    OptionStyleListTextAndIconContentPreview$lambda$42 = OptionKt.OptionStyleListTextAndIconContentPreview$lambda$42(i, (Composer) obj, ((Integer) obj2).intValue());
                    return OptionStyleListTextAndIconContentPreview$lambda$42;
                }
            });
        }
    }

    public static final void OptionTextOnlyContent(OptionStyle style, Composer composer, final int i) {
        int i2;
        final OptionStyle optionStyle;
        Intrinsics.checkNotNullParameter(style, "style");
        Composer startRestartGroup = composer.startRestartGroup(230131575);
        ComposerKt.sourceInformation(startRestartGroup, "C(OptionTextOnlyContent)N(style)458@12369L101:Option.kt#6rgw39");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(style.ordinal()) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            optionStyle = style;
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(230131575, i2, -1, "com.moneyfarm.sections.guidedjourney.composables.OptionTextOnlyContent (Option.kt:458)");
            }
            optionStyle = style;
            Option(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), optionStyle, null, null, "Option subtitle", null, null, startRestartGroup, ((i2 << 3) & b.p) | 24582, AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.guidedjourney.composables.OptionKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit OptionTextOnlyContent$lambda$43;
                    OptionTextOnlyContent$lambda$43 = OptionKt.OptionTextOnlyContent$lambda$43(OptionStyle.this, i, (Composer) obj, ((Integer) obj2).intValue());
                    return OptionTextOnlyContent$lambda$43;
                }
            });
        }
    }

    public static final void OptionStyleChoiceTextOnlyContentPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-1122647209);
        ComposerKt.sourceInformation(startRestartGroup, "C(OptionStyleChoiceTextOnlyContentPreview)468@12627L95:Option.kt#6rgw39");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1122647209, i, -1, "com.moneyfarm.sections.guidedjourney.composables.OptionStyleChoiceTextOnlyContentPreview (Option.kt:467)");
            }
            Preview(ComposableSingletons$OptionKt.INSTANCE.getLambda$663938100$app_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.guidedjourney.composables.OptionKt$$ExternalSyntheticLambda32
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit OptionStyleChoiceTextOnlyContentPreview$lambda$44;
                    OptionStyleChoiceTextOnlyContentPreview$lambda$44 = OptionKt.OptionStyleChoiceTextOnlyContentPreview$lambda$44(i, (Composer) obj, ((Integer) obj2).intValue());
                    return OptionStyleChoiceTextOnlyContentPreview$lambda$44;
                }
            });
        }
    }

    public static final void OptionStyleGridTextOnlyContentPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-334972804);
        ComposerKt.sourceInformation(startRestartGroup, "C(OptionStyleGridTextOnlyContentPreview)479@12879L93:Option.kt#6rgw39");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-334972804, i, -1, "com.moneyfarm.sections.guidedjourney.composables.OptionStyleGridTextOnlyContentPreview (Option.kt:478)");
            }
            Preview(ComposableSingletons$OptionKt.INSTANCE.getLambda$1981967513$app_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.guidedjourney.composables.OptionKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit OptionStyleGridTextOnlyContentPreview$lambda$45;
                    OptionStyleGridTextOnlyContentPreview$lambda$45 = OptionKt.OptionStyleGridTextOnlyContentPreview$lambda$45(i, (Composer) obj, ((Integer) obj2).intValue());
                    return OptionStyleGridTextOnlyContentPreview$lambda$45;
                }
            });
        }
    }

    public static final void OptionStyleListTextOnlyContentPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(898153940);
        ComposerKt.sourceInformation(startRestartGroup, "C(OptionStyleListTextOnlyContentPreview)490@13129L93:Option.kt#6rgw39");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(898153940, i, -1, "com.moneyfarm.sections.guidedjourney.composables.OptionStyleListTextOnlyContentPreview (Option.kt:489)");
            }
            Preview(ComposableSingletons$OptionKt.INSTANCE.m18771getLambda$1079873039$app_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.guidedjourney.composables.OptionKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit OptionStyleListTextOnlyContentPreview$lambda$46;
                    OptionStyleListTextOnlyContentPreview$lambda$46 = OptionKt.OptionStyleListTextOnlyContentPreview$lambda$46(i, (Composer) obj, ((Integer) obj2).intValue());
                    return OptionStyleListTextOnlyContentPreview$lambda$46;
                }
            });
        }
    }

    static {
        float f = 32;
        ICON_SIZE_GRID = Dp.m8848constructorimpl(f);
        ICON_SIZE_LIST = Dp.m8848constructorimpl(f);
    }
}
