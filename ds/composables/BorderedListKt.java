package com.moneyfarm.ds.composables;

import android.content.Context;
import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.ExitTransition;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.IntrinsicKt;
import androidx.compose.foundation.layout.IntrinsicSize;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.TextKt;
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
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.draw.RotateKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.OnRemeasuredModifierKt;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.InspectionModeKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntSize;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.PointerIconCompat;
import androidx.exifinterface.media.ExifInterface;
import coil3.compose.SingletonAsyncImageKt;
import coil3.request.ImageRequest;
import coil3.request.ImageRequests_androidKt;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.components.models.Illustration;
import com.moneyfarm.ds.composables.models.BorderedListData;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.onfido.android.sdk.capture.component.active.video.capture.presentation.capture.camera.facedetector.FaceDetectorAvcMLKit;
import com.salesforce.marketingcloud.analytics.stats.b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.random.RandomKt;
import kotlin.ranges.IntRange;

/* compiled from: BorderedList.kt */
@Metadata(d1 = {"\u0000Z\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\u001aC\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00010\nH\u0007¢\u0006\u0002\u0010\f\u001a\u001f\u0010\r\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0005\u001a\u00020\u0006H\u0007¢\u0006\u0002\u0010\u0010\u001a1\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\b2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00010\nH\u0003¢\u0006\u0002\u0010\u0013\u001a1\u0010\u0014\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\b2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00010\nH\u0003¢\u0006\u0002\u0010\u0015\u001a\u001f\u0010\u0016\u001a\u00020\u00012\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0003¢\u0006\u0004\b\u001b\u0010\u001c\u001a+\u0010\u001d\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 2\b\b\u0002\u0010\u0005\u001a\u00020\u0006H\u0003¢\u0006\u0004\b!\u0010\"\u001a\r\u0010#\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010$\u001a\u000e\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0007¨\u0006&²\u0006\n\u0010\u0019\u001a\u00020\u001aX\u008a\u008e\u0002²\u0006\n\u0010\u0019\u001a\u00020\u001aX\u008a\u008e\u0002²\u0006\n\u0010'\u001a\u00020(X\u008a\u0084\u0002"}, d2 = {"BorderedList", "", "data", "", "Lcom/moneyfarm/ds/composables/models/BorderedListData;", "modifier", "Landroidx/compose/ui/Modifier;", "privateMode", "", "onAction", "Lkotlin/Function1;", "Lcom/moneyfarm/ds/composables/models/BorderedListData$Item;", "(Ljava/util/List;Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "BorderedListSkeleton", "itemsCount", "", "(ILandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "WrapperItem", "Lcom/moneyfarm/ds/composables/models/BorderedListData$WrapperItem;", "(Lcom/moneyfarm/ds/composables/models/BorderedListData$WrapperItem;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "Item", "(Lcom/moneyfarm/ds/composables/models/BorderedListData$Item;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "Border", TypedValues.Custom.S_COLOR, "Landroidx/compose/ui/graphics/Color;", "height", "Landroidx/compose/ui/unit/Dp;", "Border-CLU3JFs", "(JFLandroidx/compose/runtime/Composer;I)V", "Picture", "Lcom/moneyfarm/ds/components/models/Illustration$Url;", "placeholderData", "Lcom/moneyfarm/ds/components/models/Illustration$Drawable;", "Picture-f-n3egQ", "(Ljava/lang/String;Lcom/moneyfarm/ds/components/models/Illustration$Drawable;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "BorderedListPreview", "(Landroidx/compose/runtime/Composer;I)V", "previewData", "designSystem_playStoreRelease", "arrowRotation", ""}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class BorderedListKt {

    /* compiled from: BorderedList.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[BorderedListData.Item.Style.values().length];
            try {
                iArr[BorderedListData.Item.Style.Primary.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[BorderedListData.Item.Style.Secondary.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Border_CLU3JFs$lambda$45(long j, float f, int i, Composer composer, int i2) {
        m11367BorderCLU3JFs(j, f, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BorderedList$lambda$2(List list, Modifier modifier, boolean z, Function1 function1, int i, int i2, Composer composer, int i3) {
        BorderedList(list, modifier, z, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BorderedListPreview$lambda$49(int i, Composer composer, int i2) {
        BorderedListPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BorderedListSkeleton$lambda$12(int i, Modifier modifier, int i2, int i3, Composer composer, int i4) {
        BorderedListSkeleton(i, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Item$lambda$44(BorderedListData.Item item, boolean z, Function1 function1, int i, Composer composer, int i2) {
        Item(item, z, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Picture_f_n3egQ$lambda$48(String str, Illustration.Drawable drawable, Modifier modifier, int i, int i2, Composer composer, int i3) {
        m11368Picturefn3egQ(str, drawable, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WrapperItem$lambda$21(BorderedListData.WrapperItem wrapperItem, boolean z, Function1 function1, int i, Composer composer, int i2) {
        WrapperItem(wrapperItem, z, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void BorderedList(final List<? extends BorderedListData> data, Modifier modifier, boolean z, final Function1<? super BorderedListData.Item, Unit> onAction, Composer composer, final int i, final int i2) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        Composer startRestartGroup = composer.startRestartGroup(1492907200);
        ComposerKt.sourceInformation(startRestartGroup, "C(BorderedList)N(data,modifier,privateMode,onAction)62@2824L387:BorderedList.kt#o4hur0");
        int i3 = (i & 6) == 0 ? (startRestartGroup.changedInstance(data) ? 4 : 2) | i : i;
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= startRestartGroup.changed(modifier) ? 32 : 16;
        }
        int i5 = i2 & 4;
        if (i5 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= startRestartGroup.changed(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= startRestartGroup.changedInstance(onAction) ? 2048 : 1024;
        }
        if (!startRestartGroup.shouldExecute((i3 & 1171) != 1170, i3 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (i4 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (i5 != 0) {
                z = false;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1492907200, i3, -1, "com.moneyfarm.ds.composables.BorderedList (BorderedList.kt:61)");
            }
            Arrangement.HorizontalOrVertical m1080spacedBy0680j_4 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM());
            int i6 = i3 >> 3;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(m1080spacedBy0680j_4, Alignment.INSTANCE.getStart(), startRestartGroup, 6);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, modifier);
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
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 35468683, "C:BorderedList.kt#o4hur0");
            startRestartGroup.startReplaceGroup(1109522963);
            ComposerKt.sourceInformation(startRestartGroup, "");
            for (BorderedListData borderedListData : data) {
                if (borderedListData instanceof BorderedListData.WrapperItem) {
                    startRestartGroup.startReplaceGroup(-394383538);
                    ComposerKt.sourceInformation(startRestartGroup, "68@3020L70");
                    WrapperItem((BorderedListData.WrapperItem) borderedListData, z, onAction, startRestartGroup, i6 & PointerIconCompat.TYPE_TEXT);
                    startRestartGroup.endReplaceGroup();
                } else {
                    if (!(borderedListData instanceof BorderedListData.Item)) {
                        startRestartGroup.startReplaceGroup(-394384859);
                        startRestartGroup.endReplaceGroup();
                        throw new NoWhenBranchMatchedException();
                    }
                    startRestartGroup.startReplaceGroup(-394380409);
                    ComposerKt.sourceInformation(startRestartGroup, "69@3118L63");
                    Item((BorderedListData.Item) borderedListData, z, onAction, startRestartGroup, i6 & PointerIconCompat.TYPE_TEXT);
                    startRestartGroup.endReplaceGroup();
                }
            }
            startRestartGroup.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            startRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        final Modifier modifier2 = modifier;
        final boolean z2 = z;
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.BorderedListKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit BorderedList$lambda$2;
                    BorderedList$lambda$2 = BorderedListKt.BorderedList$lambda$2(data, modifier2, z2, onAction, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return BorderedList$lambda$2;
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x049b  */
    /* JADX WARN: Removed duplicated region for block: B:74:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0492  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void BorderedListSkeleton(final int i, Modifier modifier, Composer composer, final int i2, final int i3) {
        int i4;
        final Modifier modifier2;
        ScopeUpdateScope endRestartGroup;
        int i5 = i;
        Composer startRestartGroup = composer.startRestartGroup(-667206779);
        ComposerKt.sourceInformation(startRestartGroup, "C(BorderedListSkeleton)N(itemsCount,modifier)77@3306L1643:BorderedList.kt#o4hur0");
        int i6 = 4;
        if ((i2 & 6) == 0) {
            i4 = i2 | (startRestartGroup.changed(i5) ? 4 : 2);
        } else {
            i4 = i2;
        }
        int i7 = i3 & 2;
        if (i7 != 0) {
            i4 |= 48;
        } else if ((i2 & 48) == 0) {
            modifier2 = modifier;
            i4 |= startRestartGroup.changed(modifier2) ? 32 : 16;
            int i8 = 0;
            int i9 = 1;
            if (startRestartGroup.shouldExecute((i4 & 19) == 18, i4 & 1)) {
                startRestartGroup.skipToGroupEnd();
            } else {
                Modifier.Companion companion = i7 != 0 ? Modifier.INSTANCE : modifier2;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-667206779, i4, -1, "com.moneyfarm.ds.composables.BorderedListSkeleton (BorderedList.kt:76)");
                }
                Arrangement.HorizontalOrVertical m1080spacedBy0680j_4 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM());
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(m1080spacedBy0680j_4, Alignment.INSTANCE.getStart(), startRestartGroup, 6);
                int i10 = -1159599143;
                String str = "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh";
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
                Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, companion);
                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                Modifier modifier3 = companion;
                int i11 = -553112988;
                String str2 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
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
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1555359338, "C:BorderedList.kt#o4hur0");
                startRestartGroup.startReplaceGroup(-781111111);
                ComposerKt.sourceInformation(startRestartGroup, "*82@3462L1471");
                int i12 = 0;
                while (i12 < i5) {
                    Modifier height = IntrinsicKt.height(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, i9, null), IntrinsicSize.Min);
                    Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, startRestartGroup, 48);
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, i10, str);
                    int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, i8));
                    CompositionLocalMap currentCompositionLocalMap2 = startRestartGroup.getCurrentCompositionLocalMap();
                    Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(startRestartGroup, height);
                    Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, i11, str2);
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
                    Updater.m5404setimpl(m5397constructorimpl2, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5404setimpl(m5397constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (m5397constructorimpl2.getInserting() || !Intrinsics.areEqual(m5397constructorimpl2.rememberedValue(), Integer.valueOf(hashCode2))) {
                        m5397constructorimpl2.updateRememberedValue(Integer.valueOf(hashCode2));
                        m5397constructorimpl2.apply(Integer.valueOf(hashCode2), setCompositeKeyHash2);
                    }
                    Updater.m5404setimpl(m5397constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -523374165, "C92@3830L66,88@3682L232,95@3932L10,100@4094L66,101@4246L7,102@4298L10,103@4360L6,97@3960L443,106@4421L38,111@4611L66,112@4762L7,113@4814L10,114@4876L6,108@4477L442:BorderedList.kt#o4hur0");
                    float f = 2;
                    int i13 = i6;
                    String str3 = str;
                    String str4 = str2;
                    int i14 = i8;
                    int i15 = i12;
                    Modifier modifier4 = modifier3;
                    BoxKt.Box(MfShimmerKt.m12098mfShimmerFAJjwEA(SizeKt.fillMaxHeight$default(SizeKt.m1278width3ABfNKs(Modifier.INSTANCE, Dp.m8848constructorimpl(i6)), 0.0f, 1, null), true, 0L, RoundedCornerShapeKt.m1586RoundedCornerShape0680j_4(Dp.m8848constructorimpl(f)), 0L, null, null, startRestartGroup, 54, 58), startRestartGroup, i14);
                    SpacersKt.Spacer12(startRestartGroup, i14);
                    Modifier m12098mfShimmerFAJjwEA = MfShimmerKt.m12098mfShimmerFAJjwEA(PaddingKt.m1223paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM(), 1, null), true, 0L, RoundedCornerShapeKt.m1586RoundedCornerShape0680j_4(Dp.m8848constructorimpl(f)), 0L, null, null, startRestartGroup, 54, 58);
                    IntRange intRange = new IntRange(1, RandomKt.nextInt(Random.INSTANCE, new IntRange(10, 20)));
                    ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRange, 10));
                    Iterator<Integer> it = intRange.iterator();
                    while (it.hasNext()) {
                        ((IntIterator) it).nextInt();
                        arrayList.add(ExifInterface.GPS_MEASUREMENT_IN_PROGRESS);
                    }
                    ArrayList arrayList2 = arrayList;
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1784249098, "CC(remember):BorderedList.kt#9igjgp");
                    Object rememberedValue = startRestartGroup.rememberedValue();
                    if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                        rememberedValue = new Function1() { // from class: com.moneyfarm.ds.composables.BorderedListKt$$ExternalSyntheticLambda13
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                CharSequence BorderedListSkeleton$lambda$11$lambda$10$lambda$9$lambda$5$lambda$4;
                                BorderedListSkeleton$lambda$11$lambda$10$lambda$9$lambda$5$lambda$4 = BorderedListKt.BorderedListSkeleton$lambda$11$lambda$10$lambda$9$lambda$5$lambda$4((String) obj);
                                return BorderedListSkeleton$lambda$11$lambda$10$lambda$9$lambda$5$lambda$4;
                            }
                        };
                        startRestartGroup.updateRememberedValue(rememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    Composer composer2 = startRestartGroup;
                    TextKt.m2626Text4IGK_g(CollectionsKt.joinToString$default(arrayList2, r15, null, null, 0, null, (Function1) rememberedValue, 30, null), m12098mfShimmerFAJjwEA, MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getText().getLabel().m12666getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, 6).getLabel2(), composer2, 0, 0, 65528);
                    SpacerKt.Spacer(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), composer2, i14);
                    Modifier m12098mfShimmerFAJjwEA2 = MfShimmerKt.m12098mfShimmerFAJjwEA(PaddingKt.m1223paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM(), 1, null), true, 0L, RoundedCornerShapeKt.m1586RoundedCornerShape0680j_4(Dp.m8848constructorimpl(f)), 0L, null, null, composer2, 54, 58);
                    IntRange intRange2 = new IntRange(1, RandomKt.nextInt(Random.INSTANCE, new IntRange(5, 10)));
                    ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRange2, 10));
                    Iterator<Integer> it2 = intRange2.iterator();
                    while (it2.hasNext()) {
                        ((IntIterator) it2).nextInt();
                        arrayList3.add(ExifInterface.GPS_MEASUREMENT_IN_PROGRESS);
                    }
                    ArrayList arrayList4 = arrayList3;
                    ComposerKt.sourceInformationMarkerStart(composer2, 1784265610, "CC(remember):BorderedList.kt#9igjgp");
                    Object rememberedValue2 = composer2.rememberedValue();
                    if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue2 = new Function1() { // from class: com.moneyfarm.ds.composables.BorderedListKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                CharSequence BorderedListSkeleton$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7;
                                BorderedListSkeleton$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7 = BorderedListKt.BorderedListSkeleton$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7((String) obj);
                                return BorderedListSkeleton$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7;
                            }
                        };
                        composer2.updateRememberedValue(rememberedValue2);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    TextKt.m2626Text4IGK_g(CollectionsKt.joinToString$default(arrayList4, r15, null, null, 0, null, (Function1) rememberedValue2, 30, null), m12098mfShimmerFAJjwEA2, MoneyfarmTheme.INSTANCE.getColors(composer2, 6).getText().getLabel().m12666getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer2, 6).getLabel2(), composer2, 0, 0, 65528);
                    startRestartGroup = composer2;
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    startRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    i12 = i15 + 1;
                    i8 = i14;
                    i9 = 1;
                    modifier3 = modifier4;
                    str2 = str4;
                    i11 = -553112988;
                    str = str3;
                    i10 = -1159599143;
                    i6 = i13;
                    i5 = i;
                }
                Modifier modifier5 = modifier3;
                startRestartGroup.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                startRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier2 = modifier5;
            }
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.BorderedListKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit BorderedListSkeleton$lambda$12;
                        BorderedListSkeleton$lambda$12 = BorderedListKt.BorderedListSkeleton$lambda$12(i, modifier2, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        return BorderedListSkeleton$lambda$12;
                    }
                });
                return;
            }
            return;
        }
        modifier2 = modifier;
        int i82 = 0;
        int i92 = 1;
        if (startRestartGroup.shouldExecute((i4 & 19) == 18, i4 & 1)) {
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence BorderedListSkeleton$lambda$11$lambda$10$lambda$9$lambda$5$lambda$4(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return ExifInterface.GPS_MEASUREMENT_IN_PROGRESS;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence BorderedListSkeleton$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return ExifInterface.GPS_MEASUREMENT_IN_PROGRESS;
    }

    private static final void WrapperItem(final BorderedListData.WrapperItem wrapperItem, final boolean z, final Function1<? super BorderedListData.Item, Unit> function1, Composer composer, final int i) {
        int i2;
        Composer startRestartGroup = composer.startRestartGroup(-1679715426);
        ComposerKt.sourceInformation(startRestartGroup, "C(WrapperItem)N(data,privateMode,onAction)*125@5183L7,126@5213L33,127@5255L566:BorderedList.kt#o4hur0");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(wrapperItem) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changed(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= startRestartGroup.changedInstance(function1) ? 256 : 128;
        }
        if (!startRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1679715426, i2, -1, "com.moneyfarm.ds.composables.WrapperItem (BorderedList.kt:123)");
            }
            ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localDensity);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final Density density = (Density) consume;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1185055501, "CC(remember):BorderedList.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Dp.m8846boximpl(Dp.m8848constructorimpl(0)), null, 2, null);
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            final MutableState mutableState = (MutableState) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), startRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, fillMaxWidth$default);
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
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1258053483, "C130@5346L13,130@5331L46,131@5390L10,135@5534L153,132@5413L398:BorderedList.kt#o4hur0");
            m11367BorderCLU3JFs(wrapperItem.getBorderColor().invoke(startRestartGroup, 0).m6114unboximpl(), WrapperItem$lambda$20$lambda$14(mutableState), startRestartGroup, 0);
            SpacersKt.Spacer12(startRestartGroup, 0);
            Modifier fillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 513613127, "CC(remember):BorderedList.kt#9igjgp");
            boolean changed = startRestartGroup.changed(density);
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (changed || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function1() { // from class: com.moneyfarm.ds.composables.BorderedListKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit WrapperItem$lambda$20$lambda$19$lambda$18$lambda$17;
                        WrapperItem$lambda$20$lambda$19$lambda$18$lambda$17 = BorderedListKt.WrapperItem$lambda$20$lambda$19$lambda$18$lambda$17(Density.this, mutableState, (IntSize) obj);
                        return WrapperItem$lambda$20$lambda$19$lambda$18$lambda$17;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            BorderedList(wrapperItem.getItems(), OnRemeasuredModifierKt.onSizeChanged(fillMaxWidth$default2, (Function1) rememberedValue2), z, function1, startRestartGroup, (i2 << 3) & 8064, 0);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            startRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.BorderedListKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit WrapperItem$lambda$21;
                    WrapperItem$lambda$21 = BorderedListKt.WrapperItem$lambda$21(BorderedListData.WrapperItem.this, z, function1, i, (Composer) obj, ((Integer) obj2).intValue());
                    return WrapperItem$lambda$21;
                }
            });
        }
    }

    private static final float WrapperItem$lambda$20$lambda$14(MutableState<Dp> mutableState) {
        return mutableState.getValue().m8862unboximpl();
    }

    private static final void WrapperItem$lambda$20$lambda$15(MutableState<Dp> mutableState, float f) {
        mutableState.setValue(Dp.m8846boximpl(f));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WrapperItem$lambda$20$lambda$19$lambda$18$lambda$17(Density density, MutableState mutableState, IntSize intSize) {
        WrapperItem$lambda$20$lambda$15(mutableState, density.mo805toDpu2uoSUM((int) (intSize.m9023unboximpl() & PreviewUtilsKt.PREVIEW_LIGHT_BG_COLOR)));
        return Unit.INSTANCE;
    }

    private static final void Item(final BorderedListData.Item item, final boolean z, final Function1<? super BorderedListData.Item, Unit> function1, Composer composer, final int i) {
        int i2;
        TextStyle label2;
        long m12666getRegular0d7_KjU;
        TextStyle label22;
        long m12666getRegular0d7_KjU2;
        Color m6094boximpl;
        String str;
        Composer composer2;
        int i3;
        List<BorderedListData.Item> list;
        Modifier m1223paddingVpY3zN4$default;
        Composer startRestartGroup = composer.startRestartGroup(2115364026);
        ComposerKt.sourceInformation(startRestartGroup, "C(Item)N(data,privateMode,onAction)*172@6689L7,173@6719L33,174@6761L4892:BorderedList.kt#o4hur0");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(item) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changed(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= startRestartGroup.changedInstance(function1) ? 256 : 128;
        }
        if (!startRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2115364026, i2, -1, "com.moneyfarm.ds.composables.Item (BorderedList.kt:149)");
            }
            int i4 = WhenMappings.$EnumSwitchMapping$0[item.getStyle().ordinal()];
            if (i4 == 1) {
                startRestartGroup.startReplaceGroup(-1245176635);
                ComposerKt.sourceInformation(startRestartGroup, "157@6126L10,158@6184L6,159@6250L10,160@6308L6");
                label2 = MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, 6).getLabel2();
                m12666getRegular0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getText().getLabel().m12666getRegular0d7_KjU();
                label22 = MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, 6).getLabel2();
                m12666getRegular0d7_KjU2 = MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getText().getLabel().m12666getRegular0d7_KjU();
                startRestartGroup.endReplaceGroup();
                Unit unit = Unit.INSTANCE;
            } else {
                if (i4 != 2) {
                    startRestartGroup.startReplaceGroup(1345305230);
                    startRestartGroup.endReplaceGroup();
                    throw new NoWhenBranchMatchedException();
                }
                startRestartGroup.startReplaceGroup(-1244891001);
                ComposerKt.sourceInformation(startRestartGroup, "164@6414L10,165@6471L6,166@6537L10,167@6596L6");
                label2 = MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, 6).getBody2();
                m12666getRegular0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getText().getLabel().m12666getRegular0d7_KjU();
                label22 = MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, 6).getFooter1();
                m12666getRegular0d7_KjU2 = MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getText().getLabel().m12661getLight0d7_KjU();
                startRestartGroup.endReplaceGroup();
                Unit unit2 = Unit.INSTANCE;
            }
            TextStyle textStyle = label2;
            TextStyle textStyle2 = label22;
            long j = m12666getRegular0d7_KjU2;
            long j2 = m12666getRegular0d7_KjU;
            ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localDensity);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final Density density = (Density) consume;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 934387974, "CC(remember):BorderedList.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Dp.m8846boximpl(Dp.m8848constructorimpl(0)), null, 2, null);
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            final MutableState mutableState = (MutableState) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), startRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, fillMaxWidth$default);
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
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 807413620, "C185@7086L153,182@6971L4672:BorderedList.kt#o4hur0");
            Function2<Composer, Integer, Color> borderColor = item.getBorderColor();
            if (borderColor == null) {
                startRestartGroup.startReplaceGroup(807277776);
                startRestartGroup.endReplaceGroup();
                m6094boximpl = null;
            } else {
                startRestartGroup.startReplaceGroup(-1636526767);
                ComposerKt.sourceInformation(startRestartGroup, "177@6850L8");
                long m6114unboximpl = borderColor.invoke(startRestartGroup, 0).m6114unboximpl();
                startRestartGroup.endReplaceGroup();
                m6094boximpl = Color.m6094boximpl(m6114unboximpl);
            }
            if (m6094boximpl == null) {
                startRestartGroup.startReplaceGroup(807290455);
                startRestartGroup.endReplaceGroup();
            } else {
                startRestartGroup.startReplaceGroup(807290456);
                ComposerKt.sourceInformation(startRestartGroup, "*178@6882L35,179@6934L9");
                m11367BorderCLU3JFs(m6094boximpl.m6114unboximpl(), Item$lambda$43$lambda$23(mutableState), startRestartGroup, 0);
                SpacersKt.Spacer8(startRestartGroup, 0);
                Unit unit3 = Unit.INSTANCE;
                startRestartGroup.endReplaceGroup();
                Unit unit4 = Unit.INSTANCE;
            }
            Modifier fillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1636519070, "CC(remember):BorderedList.kt#9igjgp");
            boolean changed = startRestartGroup.changed(density);
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (changed || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function1() { // from class: com.moneyfarm.ds.composables.BorderedListKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit Item$lambda$43$lambda$42$lambda$28$lambda$27;
                        Item$lambda$43$lambda$42$lambda$28$lambda$27 = BorderedListKt.Item$lambda$43$lambda$42$lambda$28$lambda$27(Density.this, mutableState, (IntSize) obj);
                        return Item$lambda$43$lambda$42$lambda$28$lambda$27;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            Modifier onSizeChanged = OnRemeasuredModifierKt.onSizeChanged(fillMaxWidth$default2, (Function1) rememberedValue2);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), startRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap2 = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(startRestartGroup, onSizeChanged);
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
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 311091935, "C194@7402L6,191@7272L3841:BorderedList.kt#o4hur0");
            startRestartGroup.startReplaceGroup(425678889);
            ComposerKt.sourceInformation(startRestartGroup, "");
            Modifier clip = ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), MoneyfarmTheme.INSTANCE.getShapes(startRestartGroup, 6).getSmall());
            BorderedListData.Action action = item.getAction();
            if (action instanceof BorderedListData.Action.None) {
                startRestartGroup.startReplaceGroup(-288418913);
                startRestartGroup.endReplaceGroup();
            } else if (action instanceof BorderedListData.Action.Expandable) {
                startRestartGroup.startReplaceGroup(-350982703);
                ComposerKt.sourceInformation(startRestartGroup, "");
                if (item.getChildItems().isEmpty()) {
                    startRestartGroup.startReplaceGroup(-350926221);
                    startRestartGroup.endReplaceGroup();
                } else {
                    startRestartGroup.startReplaceGroup(-350837685);
                    ComposerKt.sourceInformation(startRestartGroup, "203@7818L18");
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -288410033, "CC(remember):BorderedList.kt#9igjgp");
                    boolean changedInstance = ((i2 & 896) == 256) | startRestartGroup.changedInstance(item);
                    Object rememberedValue3 = startRestartGroup.rememberedValue();
                    if (changedInstance || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue3 = new Function0() { // from class: com.moneyfarm.ds.composables.BorderedListKt$$ExternalSyntheticLambda8
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                Unit Item$lambda$43$lambda$42$lambda$41$lambda$33$lambda$30$lambda$29;
                                Item$lambda$43$lambda$42$lambda$41$lambda$33$lambda$30$lambda$29 = BorderedListKt.Item$lambda$43$lambda$42$lambda$41$lambda$33$lambda$30$lambda$29(Function1.this, item);
                                return Item$lambda$43$lambda$42$lambda$41$lambda$33$lambda$30$lambda$29;
                            }
                        };
                        startRestartGroup.updateRememberedValue(rememberedValue3);
                    }
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    Modifier m687clickableoSLSa3U$default = ClickableKt.m687clickableoSLSa3U$default(clip, false, null, null, null, (Function0) rememberedValue3, 15, null);
                    startRestartGroup.endReplaceGroup();
                    clip = m687clickableoSLSa3U$default;
                }
                startRestartGroup.endReplaceGroup();
            } else if (action instanceof BorderedListData.Action.Info) {
                startRestartGroup.startReplaceGroup(-288405340);
                ComposerKt.sourceInformation(startRestartGroup, "207@7984L18");
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -288404721, "CC(remember):BorderedList.kt#9igjgp");
                boolean changedInstance2 = ((i2 & 896) == 256) | startRestartGroup.changedInstance(item);
                Object rememberedValue4 = startRestartGroup.rememberedValue();
                if (changedInstance2 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue4 = new Function0() { // from class: com.moneyfarm.ds.composables.BorderedListKt$$ExternalSyntheticLambda9
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit Item$lambda$43$lambda$42$lambda$41$lambda$33$lambda$32$lambda$31;
                            Item$lambda$43$lambda$42$lambda$41$lambda$33$lambda$32$lambda$31 = BorderedListKt.Item$lambda$43$lambda$42$lambda$41$lambda$33$lambda$32$lambda$31(Function1.this, item);
                            return Item$lambda$43$lambda$42$lambda$41$lambda$33$lambda$32$lambda$31;
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue4);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                clip = ClickableKt.m687clickableoSLSa3U$default(clip, false, null, null, null, (Function0) rememberedValue4, 15, null);
                startRestartGroup.endReplaceGroup();
            } else {
                startRestartGroup.startReplaceGroup(-288420469);
                startRestartGroup.endReplaceGroup();
                throw new NoWhenBranchMatchedException();
            }
            Modifier modifier = clip;
            startRestartGroup.endReplaceGroup();
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, startRestartGroup, 48);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap3 = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier3 = ComposedModifierKt.materializeModifier(startRestartGroup, modifier);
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
            Updater.m5404setimpl(m5397constructorimpl3, rowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl3.getInserting() || !Intrinsics.areEqual(m5397constructorimpl3.rememberedValue(), Integer.valueOf(hashCode3))) {
                m5397constructorimpl3.updateRememberedValue(Integer.valueOf(hashCode3));
                m5397constructorimpl3.apply(Integer.valueOf(hashCode3), setCompositeKeyHash3);
            }
            Updater.m5404setimpl(m5397constructorimpl3, materializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1298149039, "C223@8589L2024,266@10635L10,268@10667L428:BorderedList.kt#o4hur0");
            String m12296getPicture11t1Pe8 = item.m12296getPicture11t1Pe8();
            if (m12296getPicture11t1Pe8 == null) {
                startRestartGroup.startReplaceGroup(-1298218760);
                startRestartGroup.endReplaceGroup();
                str = "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo";
                composer2 = startRestartGroup;
                i3 = 48;
            } else {
                startRestartGroup.startReplaceGroup(-1298218759);
                ComposerKt.sourceInformation(startRestartGroup, "*213@8207L304,220@8536L9");
                str = "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo";
                composer2 = startRestartGroup;
                i3 = 48;
                m11368Picturefn3egQ(m12296getPicture11t1Pe8, item.m12297getPicturePlaceholderxm8rQZA(), SizeKt.m1273size3ABfNKs(PaddingKt.m1223paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12348getXxsD9Ej5fM(), 1, null), Dp.m8848constructorimpl(24)), composer2, 384, 0);
                SpacersKt.Spacer8(composer2, 0);
                Unit unit5 = Unit.INSTANCE;
                composer2.endReplaceGroup();
                Unit unit6 = Unit.INSTANCE;
            }
            Modifier weight$default = RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null);
            Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer2, 844473419, str);
            MeasurePolicy rowMeasurePolicy3 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically2, composer2, i3);
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap4 = composer2.getCurrentCompositionLocalMap();
            Modifier materializeModifier4 = ComposedModifierKt.materializeModifier(composer2, weight$default);
            Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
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
            Updater.m5404setimpl(m5397constructorimpl4, rowMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl4.getInserting() || !Intrinsics.areEqual(m5397constructorimpl4.rememberedValue(), Integer.valueOf(hashCode4))) {
                m5397constructorimpl4.updateRememberedValue(Integer.valueOf(hashCode4));
                m5397constructorimpl4.apply(Integer.valueOf(hashCode4), setCompositeKeyHash4);
            }
            Updater.m5404setimpl(m5397constructorimpl4, materializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance3 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer2, 473698971, "C228@8798L255:BorderedList.kt#o4hur0");
            Composer composer3 = composer2;
            TextKt.m2626Text4IGK_g(item.getLabel(), PaddingKt.m1223paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM(), 1, null), j2, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, textStyle, composer3, 48, 0, 65528);
            Composer composer4 = composer3;
            BorderedListData.Action action2 = item.getAction();
            if (action2 instanceof BorderedListData.Action.None) {
                composer4.startReplaceGroup(153837131);
                composer4.endReplaceGroup();
            } else if (action2 instanceof BorderedListData.Action.Expandable) {
                composer4.startReplaceGroup(153839831);
                ComposerKt.sourceInformation(composer4, "");
                if (item.getChildItems().isEmpty()) {
                    composer4.startReplaceGroup(464914779);
                } else {
                    composer4.startReplaceGroup(474095336);
                    ComposerKt.sourceInformation(composer4, "239@9283L199,243@9515L9,250@9950L6,244@9557L460");
                    State<Float> animateFloatAsState = AnimateAsStateKt.animateFloatAsState(((BorderedListData.Action.Expandable) item.getAction()).getExpanded() ? 0.0f : 180.0f, null, 0.0f, "arrowRotation", null, composer4, 3072, 22);
                    composer4 = composer4;
                    SpacersKt.Spacer4(composer4, 0);
                    UniconKt.m12227UniconfWhpE4E(HugeIcons.INSTANCE.getIcon("arrow-up-01"), null, RotateKt.rotate(SizeKt.m1273size3ABfNKs(Modifier.INSTANCE, Dimens.IconSize.INSTANCE.m12336getUniconExtraSmallD9Ej5fM()), Item$lambda$43$lambda$42$lambda$41$lambda$37$lambda$36$lambda$35(animateFloatAsState)), MoneyfarmTheme.INSTANCE.getColors(composer4, 6).getInterface().getNeutral().m12588getStrong0d7_KjU(), false, 0, composer4, 48, 48);
                }
                composer4.endReplaceGroup();
                composer4.endReplaceGroup();
            } else {
                if (!(action2 instanceof BorderedListData.Action.Info)) {
                    composer4.startReplaceGroup(153836655);
                    composer4.endReplaceGroup();
                    throw new NoWhenBranchMatchedException();
                }
                composer4.startReplaceGroup(474944581);
                ComposerKt.sourceInformation(composer4, "255@10129L9,260@10468L6,256@10171L364");
                SpacersKt.Spacer4(composer4, 0);
                UniconKt.m12227UniconfWhpE4E(HugeIcons.INSTANCE.getIcon("information-circle"), null, SizeKt.m1273size3ABfNKs(Modifier.INSTANCE, Dimens.IconSize.INSTANCE.m12336getUniconExtraSmallD9Ej5fM()), MoneyfarmTheme.INSTANCE.getColors(composer4, 6).getInterface().getNeutral().m12588getStrong0d7_KjU(), false, 0, composer4, 432, 48);
                composer4.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerEnd(composer4);
            ComposerKt.sourceInformationMarkerEnd(composer4);
            composer4.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer4);
            ComposerKt.sourceInformationMarkerEnd(composer4);
            ComposerKt.sourceInformationMarkerEnd(composer4);
            SpacersKt.Spacer16(composer4, 0);
            if (z) {
                composer4.startReplaceGroup(-1295699699);
                ComposerKt.sourceInformation(composer4, "270@10764L49");
                m1223paddingVpY3zN4$default = PrivateModeKt.m12114privateModehXAe_Q4(Modifier.INSTANCE, Dp.m8846boximpl(Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM()), composer4, 54, 0);
                composer4.endReplaceGroup();
                list = null;
            } else {
                composer4.startReplaceGroup(-1295581031);
                composer4.endReplaceGroup();
                list = null;
                m1223paddingVpY3zN4$default = PaddingKt.m1223paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM(), 1, null);
            }
            Composer composer5 = composer4;
            List<BorderedListData.Item> list2 = list;
            TextKt.m2626Text4IGK_g(item.getValue(), m1223paddingVpY3zN4$default, j, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, textStyle2, composer5, 0, 0, 65528);
            startRestartGroup = composer5;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            startRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final List<BorderedListData.Item> childItems = item.getChildItems();
            if (childItems.isEmpty()) {
                childItems = list2;
            }
            if (childItems == null) {
                startRestartGroup.startReplaceGroup(314837911);
                startRestartGroup.endReplaceGroup();
            } else {
                startRestartGroup.startReplaceGroup(314837912);
                ComposerKt.sourceInformation(startRestartGroup, "*281@11274L337,281@11196L415");
                AnimatedVisibilityKt.AnimatedVisibility(columnScopeInstance, !(item.getAction() instanceof BorderedListData.Action.Expandable) || ((BorderedListData.Action.Expandable) item.getAction()).getExpanded(), (Modifier) null, (EnterTransition) null, (ExitTransition) null, (String) null, ComposableLambdaKt.rememberComposableLambda(1209565526, true, new Function3() { // from class: com.moneyfarm.ds.composables.BorderedListKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        Unit Item$lambda$43$lambda$42$lambda$41$lambda$40$lambda$39;
                        Item$lambda$43$lambda$42$lambda$41$lambda$40$lambda$39 = BorderedListKt.Item$lambda$43$lambda$42$lambda$41$lambda$40$lambda$39(childItems, function1, (AnimatedVisibilityScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        return Item$lambda$43$lambda$42$lambda$41$lambda$40$lambda$39;
                    }
                }, startRestartGroup, 54), startRestartGroup, 1572870, 30);
                Unit unit7 = Unit.INSTANCE;
                startRestartGroup.endReplaceGroup();
                Unit unit8 = Unit.INSTANCE;
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            startRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            startRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            Unit unit9 = Unit.INSTANCE;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.BorderedListKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Item$lambda$44;
                    Item$lambda$44 = BorderedListKt.Item$lambda$44(BorderedListData.Item.this, z, function1, i, (Composer) obj, ((Integer) obj2).intValue());
                    return Item$lambda$44;
                }
            });
        }
    }

    private static final float Item$lambda$43$lambda$23(MutableState<Dp> mutableState) {
        return mutableState.getValue().m8862unboximpl();
    }

    private static final void Item$lambda$43$lambda$24(MutableState<Dp> mutableState, float f) {
        mutableState.setValue(Dp.m8846boximpl(f));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Item$lambda$43$lambda$42$lambda$28$lambda$27(Density density, MutableState mutableState, IntSize intSize) {
        Item$lambda$43$lambda$24(mutableState, density.mo805toDpu2uoSUM((int) (intSize.m9023unboximpl() & PreviewUtilsKt.PREVIEW_LIGHT_BG_COLOR)));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Item$lambda$43$lambda$42$lambda$41$lambda$33$lambda$30$lambda$29(Function1 function1, BorderedListData.Item item) {
        function1.invoke(item);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Item$lambda$43$lambda$42$lambda$41$lambda$33$lambda$32$lambda$31(Function1 function1, BorderedListData.Item item) {
        function1.invoke(item);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Item$lambda$43$lambda$42$lambda$41$lambda$40$lambda$39(List list, Function1 function1, AnimatedVisibilityScope AnimatedVisibility, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
        ComposerKt.sourceInformation(composer, "C282@11300L289:BorderedList.kt#o4hur0");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1209565526, i, -1, "com.moneyfarm.ds.composables.Item.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (BorderedList.kt:282)");
        }
        BorderedList(list, PaddingKt.m1225paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM(), 0.0f, 0.0f, 13, null), false, function1, composer, 48, 4);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* renamed from: Border-CLU3JFs, reason: not valid java name */
    private static final void m11367BorderCLU3JFs(final long j, final float f, Composer composer, final int i) {
        int i2;
        Composer startRestartGroup = composer.startRestartGroup(32855706);
        ComposerKt.sourceInformation(startRestartGroup, "C(Border)N(color:c#ui.graphics.Color,height:c#ui.unit.Dp)298@11726L173:BorderedList.kt#o4hur0");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(j) ? 4 : 2) | i;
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
                ComposerKt.traceEventStart(32855706, i2, -1, "com.moneyfarm.ds.composables.Border (BorderedList.kt:297)");
            }
            BoxKt.Box(BackgroundKt.m646backgroundbw27NRU$default(ClipKt.clip(SizeKt.m1259height3ABfNKs(SizeKt.m1278width3ABfNKs(Modifier.INSTANCE, Dp.m8848constructorimpl(4)), f), RoundedCornerShapeKt.m1586RoundedCornerShape0680j_4(Dp.m8848constructorimpl(2))), j, null, 2, null), startRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.BorderedListKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Border_CLU3JFs$lambda$45;
                    Border_CLU3JFs$lambda$45 = BorderedListKt.Border_CLU3JFs$lambda$45(j, f, i, (Composer) obj, ((Integer) obj2).intValue());
                    return Border_CLU3JFs$lambda$45;
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:39:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0058  */
    /* renamed from: Picture-f-n3egQ, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final void m11368Picturefn3egQ(final String str, final Illustration.Drawable drawable, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        Composer composer2;
        ScopeUpdateScope endRestartGroup;
        Composer startRestartGroup = composer.startRestartGroup(-835308851);
        ComposerKt.sourceInformation(startRestartGroup, "C(Picture)N(data:com.moneyfarm.ds.components.models.Illustration.Url,placeholderData:com.moneyfarm.ds.components.models.Illustration.Drawable,modifier)311@12128L7,309@12037L647:BorderedList.kt#o4hur0");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changed(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changed(drawable) ? 32 : 16;
        }
        int i4 = i2 & 4;
        if (i4 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            modifier2 = modifier;
            i3 |= startRestartGroup.changed(modifier2) ? 256 : 128;
            if (startRestartGroup.shouldExecute((i3 & 147) == 146, i3 & 1)) {
                composer2 = startRestartGroup;
                composer2.skipToGroupEnd();
            } else {
                if (i4 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-835308851, i3, -1, "com.moneyfarm.ds.composables.Picture (BorderedList.kt:308)");
                }
                startRestartGroup.startReplaceGroup(427087744);
                ComposerKt.sourceInformation(startRestartGroup, "314@12226L7");
                ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object consume = startRestartGroup.consume(localContext);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ImageRequest.Builder data = new ImageRequest.Builder((Context) consume).data(str);
                ProvidableCompositionLocal<Boolean> localInspectionMode = InspectionModeKt.getLocalInspectionMode();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object consume2 = startRestartGroup.consume(localInspectionMode);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                if (((Boolean) consume2).booleanValue()) {
                    ImageRequests_androidKt.placeholder(data, R.drawable.ic_markdown_list_item_biscotto);
                    ImageRequests_androidKt.error(data, R.drawable.ic_markdown_list_item_biscotto);
                } else if (drawable != null) {
                    int m11297unboximpl = drawable.m11297unboximpl();
                    ImageRequests_androidKt.placeholder(data, m11297unboximpl);
                    ImageRequests_androidKt.error(data, m11297unboximpl);
                }
                startRestartGroup.endReplaceGroup();
                composer2 = startRestartGroup;
                SingletonAsyncImageKt.m9925AsyncImage10Xjiaw(data.build(), null, modifier2, null, null, null, ContentScale.INSTANCE.getFit(), 0.0f, null, 0, false, composer2, (i3 & 896) | 1572912, 0, 1976);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            final Modifier modifier3 = modifier2;
            endRestartGroup = composer2.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.BorderedListKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit Picture_f_n3egQ$lambda$48;
                        Picture_f_n3egQ$lambda$48 = BorderedListKt.Picture_f_n3egQ$lambda$48(str, drawable, modifier3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        return Picture_f_n3egQ$lambda$48;
                    }
                });
                return;
            }
            return;
        }
        modifier2 = modifier;
        if (startRestartGroup.shouldExecute((i3 & 147) == 146, i3 & 1)) {
        }
        final Modifier modifier32 = modifier2;
        endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    public static final void BorderedListPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-1498124890);
        ComposerKt.sourceInformation(startRestartGroup, "C(BorderedListPreview)334@12835L251:BorderedList.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1498124890, i, -1, "com.moneyfarm.ds.composables.BorderedListPreview (BorderedList.kt:333)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$BorderedListKt.INSTANCE.getLambda$571532970$designSystem_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.BorderedListKt$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit BorderedListPreview$lambda$49;
                    BorderedListPreview$lambda$49 = BorderedListKt.BorderedListPreview$lambda$49(i, (Composer) obj, ((Integer) obj2).intValue());
                    return BorderedListPreview$lambda$49;
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final List<BorderedListData> previewData() {
        BorderedListKt$previewData$1 borderedListKt$previewData$1 = new Function2<Composer, Integer, Color>() { // from class: com.moneyfarm.ds.composables.BorderedListKt$previewData$1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Color invoke(Composer composer, Integer num) {
                return Color.m6094boximpl(m11369invokeWaAFU9c(composer, num.intValue()));
            }

            /* renamed from: invoke-WaAFU9c, reason: not valid java name */
            public final long m11369invokeWaAFU9c(Composer composer, int i) {
                composer.startReplaceGroup(-1659427887);
                ComposerKt.sourceInformation(composer, "C349@13193L6:BorderedList.kt#o4hur0");
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1659427887, i, -1, "com.moneyfarm.ds.composables.previewData.<anonymous> (BorderedList.kt:349)");
                }
                long m12414getMain0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, 6).getAllocation().getBond().m12414getMain0d7_KjU();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                composer.endReplaceGroup();
                return m12414getMain0d7_KjU;
            }
        };
        BorderedListData.Item.Style style = BorderedListData.Item.Style.Primary;
        BorderedListData.Action.Expandable expandable = new BorderedListData.Action.Expandable(true);
        BorderedListData.Item.Style style2 = BorderedListData.Item.Style.Secondary;
        BorderedListData.Action.Expandable expandable2 = new BorderedListData.Action.Expandable(true);
        Object[] objArr = 0 == true ? 1 : 0;
        Object[] objArr2 = 0 == true ? 1 : 0;
        Object[] objArr3 = 0 == true ? 1 : 0;
        BorderedListData.Item.Style style3 = BorderedListData.Item.Style.Secondary;
        BorderedListKt$previewData$6 borderedListKt$previewData$6 = new Function2<Composer, Integer, Color>() { // from class: com.moneyfarm.ds.composables.BorderedListKt$previewData$6
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Color invoke(Composer composer, Integer num) {
                return Color.m6094boximpl(m11386invokeWaAFU9c(composer, num.intValue()));
            }

            /* renamed from: invoke-WaAFU9c, reason: not valid java name */
            public final long m11386invokeWaAFU9c(Composer composer, int i) {
                composer.startReplaceGroup(1280791920);
                ComposerKt.sourceInformation(composer, "C397@15783L6:BorderedList.kt#o4hur0");
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1280791920, i, -1, "com.moneyfarm.ds.composables.previewData.<anonymous> (BorderedList.kt:397)");
                }
                long m12413getChild050d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, 6).getAllocation().getBond().m12413getChild050d7_KjU();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                composer.endReplaceGroup();
                return m12413getChild050d7_KjU;
            }
        };
        BorderedListData.Action.Expandable expandable3 = new BorderedListData.Action.Expandable(true);
        BorderedListData.Item[] itemArr = {new BorderedListData.Item(BorderedListData.Item.Style.Secondary, "Secondary item 1.1.5.1", "Value 1.1.5.1", new Function2<Composer, Integer, Color>() { // from class: com.moneyfarm.ds.composables.BorderedListKt$previewData$7
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Color invoke(Composer composer, Integer num) {
                return Color.m6094boximpl(m11387invokeWaAFU9c(composer, num.intValue()));
            }

            /* renamed from: invoke-WaAFU9c, reason: not valid java name */
            public final long m11387invokeWaAFU9c(Composer composer, int i) {
                composer.startReplaceGroup(1434915799);
                ComposerKt.sourceInformation(composer, "C404@16264L6:BorderedList.kt#o4hur0");
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1434915799, i, -1, "com.moneyfarm.ds.composables.previewData.<anonymous> (BorderedList.kt:404)");
                }
                long m12409getChild010d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, 6).getAllocation().getBond().m12409getChild010d7_KjU();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                composer.endReplaceGroup();
                return m12409getChild010d7_KjU;
            }
        }, null, null, null, null, FaceDetectorAvcMLKit.FACE_DETECTION_FRAME_WIDTH, null), new BorderedListData.Item(BorderedListData.Item.Style.Secondary, "Secondary item 1.1.5.2", "Value 1.1.5.2", new Function2<Composer, Integer, Color>() { // from class: com.moneyfarm.ds.composables.BorderedListKt$previewData$8
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Color invoke(Composer composer, Integer num) {
                return Color.m6094boximpl(m11388invokeWaAFU9c(composer, num.intValue()));
            }

            /* renamed from: invoke-WaAFU9c, reason: not valid java name */
            public final long m11388invokeWaAFU9c(Composer composer, int i) {
                composer.startReplaceGroup(-1762733608);
                ComposerKt.sourceInformation(composer, "C410@16653L6:BorderedList.kt#o4hur0");
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1762733608, i, -1, "com.moneyfarm.ds.composables.previewData.<anonymous> (BorderedList.kt:410)");
                }
                long m12410getChild020d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, 6).getAllocation().getBond().m12410getChild020d7_KjU();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                composer.endReplaceGroup();
                return m12410getChild020d7_KjU;
            }
        }, 0 == true ? 1 : 0, 0 == true ? 1 : 0, new BorderedListData.Action.Expandable(true), CollectionsKt.listOf((Object[]) new BorderedListData.Item[]{new BorderedListData.Item(BorderedListData.Item.Style.Secondary, "Secondary item 1.1.5.2.1", "Value 1.1.5.2.1", new Function2<Composer, Integer, Color>() { // from class: com.moneyfarm.ds.composables.BorderedListKt$previewData$9
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Color invoke(Composer composer, Integer num) {
                return Color.m6094boximpl(m11389invokeWaAFU9c(composer, num.intValue()));
            }

            /* renamed from: invoke-WaAFU9c, reason: not valid java name */
            public final long m11389invokeWaAFU9c(Composer composer, int i) {
                composer.startReplaceGroup(-2007642415);
                ComposerKt.sourceInformation(composer, "C417@17194L6:BorderedList.kt#o4hur0");
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-2007642415, i, -1, "com.moneyfarm.ds.composables.previewData.<anonymous> (BorderedList.kt:417)");
                }
                long m12409getChild010d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, 6).getAllocation().getBond().m12409getChild010d7_KjU();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                composer.endReplaceGroup();
                return m12409getChild010d7_KjU;
            }
        }, null, null, null, null, FaceDetectorAvcMLKit.FACE_DETECTION_FRAME_WIDTH, null), new BorderedListData.Item(BorderedListData.Item.Style.Primary, "Primary item 1.1.5.2.2", "Value 1.1.5.2.2", new Function2<Composer, Integer, Color>() { // from class: com.moneyfarm.ds.composables.BorderedListKt$previewData$10
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Color invoke(Composer composer, Integer num) {
                return Color.m6094boximpl(m11370invokeWaAFU9c(composer, num.intValue()));
            }

            /* renamed from: invoke-WaAFU9c, reason: not valid java name */
            public final long m11370invokeWaAFU9c(Composer composer, int i) {
                composer.startReplaceGroup(1457675888);
                ComposerKt.sourceInformation(composer, "C423@17631L6:BorderedList.kt#o4hur0");
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1457675888, i, -1, "com.moneyfarm.ds.composables.previewData.<anonymous> (BorderedList.kt:423)");
                }
                long m12410getChild020d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, 6).getAllocation().getBond().m12410getChild020d7_KjU();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                composer.endReplaceGroup();
                return m12410getChild020d7_KjU;
            }
        }, 0 == true ? 1 : 0, 0 == true ? 1 : 0, new BorderedListData.Action.Info(DSExtensionsKt.LOREM_IPSUM_LONG), null, 176, null), new BorderedListData.Item(BorderedListData.Item.Style.Secondary, "Secondary item 1.1.5.2.3", "Value 1.1.5.2.3", new Function2<Composer, Integer, Color>() { // from class: com.moneyfarm.ds.composables.BorderedListKt$previewData$11
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Color invoke(Composer composer, Integer num) {
                return Color.m6094boximpl(m11371invokeWaAFU9c(composer, num.intValue()));
            }

            /* renamed from: invoke-WaAFU9c, reason: not valid java name */
            public final long m11371invokeWaAFU9c(Composer composer, int i) {
                composer.startReplaceGroup(628026895);
                ComposerKt.sourceInformation(composer, "C430@18171L6:BorderedList.kt#o4hur0");
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(628026895, i, -1, "com.moneyfarm.ds.composables.previewData.<anonymous> (BorderedList.kt:430)");
                }
                long m12411getChild030d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, 6).getAllocation().getBond().m12411getChild030d7_KjU();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                composer.endReplaceGroup();
                return m12411getChild030d7_KjU;
            }
        }, 0 == true ? 1 : 0, null, 0 == true ? 1 : 0, null, FaceDetectorAvcMLKit.FACE_DETECTION_FRAME_WIDTH, null)}), 48, null), new BorderedListData.Item(BorderedListData.Item.Style.Secondary, "Secondary item 1.1.5.3", "Value 1.1.5.3", new Function2<Composer, Integer, Color>() { // from class: com.moneyfarm.ds.composables.BorderedListKt$previewData$12
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Color invoke(Composer composer, Integer num) {
                return Color.m6094boximpl(m11372invokeWaAFU9c(composer, num.intValue()));
            }

            /* renamed from: invoke-WaAFU9c, reason: not valid java name */
            public final long m11372invokeWaAFU9c(Composer composer, int i) {
                composer.startReplaceGroup(-665415719);
                ComposerKt.sourceInformation(composer, "C438@18648L6:BorderedList.kt#o4hur0");
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-665415719, i, -1, "com.moneyfarm.ds.composables.previewData.<anonymous> (BorderedList.kt:438)");
                }
                long m12411getChild030d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, 6).getAllocation().getBond().m12411getChild030d7_KjU();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                composer.endReplaceGroup();
                return m12411getChild030d7_KjU;
            }
        }, 0 == true ? 1 : 0, null, null, null, FaceDetectorAvcMLKit.FACE_DETECTION_FRAME_WIDTH, null)};
        DefaultConstructorMarker defaultConstructorMarker = null;
        DefaultConstructorMarker defaultConstructorMarker2 = null;
        String str = null;
        Illustration.Drawable drawable = null;
        List list = null;
        BorderedListData.Item[] itemArr2 = {new BorderedListData.Item(style2, "Secondary item 1.1", "Value 1.1", null, str, drawable, expandable2, CollectionsKt.listOf((Object[]) new BorderedListData.Item[]{new BorderedListData.Item(BorderedListData.Item.Style.Secondary, "Secondary item 1.1.1", "Value 1.1.1", new Function2<Composer, Integer, Color>() { // from class: com.moneyfarm.ds.composables.BorderedListKt$previewData$2
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Color invoke(Composer composer, Integer num) {
                return Color.m6094boximpl(m11380invokeWaAFU9c(composer, num.intValue()));
            }

            /* renamed from: invoke-WaAFU9c, reason: not valid java name */
            public final long m11380invokeWaAFU9c(Composer composer, int i) {
                composer.startReplaceGroup(-1967647756);
                ComposerKt.sourceInformation(composer, "C369@14079L6:BorderedList.kt#o4hur0");
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1967647756, i, -1, "com.moneyfarm.ds.composables.previewData.<anonymous> (BorderedList.kt:369)");
                }
                long m12409getChild010d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, 6).getAllocation().getBond().m12409getChild010d7_KjU();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                composer.endReplaceGroup();
                return m12409getChild010d7_KjU;
            }
        }, null, null, new BorderedListData.Action.Info(DSExtensionsKt.LOREM_IPSUM_LONG), null, 176, null), new BorderedListData.Item(BorderedListData.Item.Style.Secondary, "Secondary item 1.1.2", "Value 1.1.2", new Function2<Composer, Integer, Color>() { // from class: com.moneyfarm.ds.composables.BorderedListKt$previewData$3
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Color invoke(Composer composer, Integer num) {
                return Color.m6094boximpl(m11383invokeWaAFU9c(composer, num.intValue()));
            }

            /* renamed from: invoke-WaAFU9c, reason: not valid java name */
            public final long m11383invokeWaAFU9c(Composer composer, int i) {
                composer.startReplaceGroup(991945811);
                ComposerKt.sourceInformation(composer, "C376@14499L6:BorderedList.kt#o4hur0");
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(991945811, i, -1, "com.moneyfarm.ds.composables.previewData.<anonymous> (BorderedList.kt:376)");
                }
                long m12410getChild020d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, 6).getAllocation().getBond().m12410getChild020d7_KjU();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                composer.endReplaceGroup();
                return m12410getChild020d7_KjU;
            }
        }, Illustration.Url.m11306constructorimpl("https://pngimg.com/d/android_logo_PNG17.png"), null, new BorderedListData.Action.Info(DSExtensionsKt.LOREM_IPSUM_LONG), null, 160, null), new BorderedListData.Item(BorderedListData.Item.Style.Secondary, "Secondary item 1.1.3", "Value 1.1.3", new Function2<Composer, Integer, Color>() { // from class: com.moneyfarm.ds.composables.BorderedListKt$previewData$4
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Color invoke(Composer composer, Integer num) {
                return Color.m6094boximpl(m11384invokeWaAFU9c(composer, num.intValue()));
            }

            /* renamed from: invoke-WaAFU9c, reason: not valid java name */
            public final long m11384invokeWaAFU9c(Composer composer, int i) {
                composer.startReplaceGroup(-343427918);
                ComposerKt.sourceInformation(composer, "C384@15026L6:BorderedList.kt#o4hur0");
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-343427918, i, -1, "com.moneyfarm.ds.composables.previewData.<anonymous> (BorderedList.kt:384)");
                }
                long m12411getChild030d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, 6).getAllocation().getBond().m12411getChild030d7_KjU();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                composer.endReplaceGroup();
                return m12411getChild030d7_KjU;
            }
        }, objArr, null, new BorderedListData.Action.Info(DSExtensionsKt.LOREM_IPSUM_LONG), null, 176, null), new BorderedListData.Item(BorderedListData.Item.Style.Secondary, "Secondary item 1.1.4", "Value 1.1.4", new Function2<Composer, Integer, Color>() { // from class: com.moneyfarm.ds.composables.BorderedListKt$previewData$5
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Color invoke(Composer composer, Integer num) {
                return Color.m6094boximpl(m11385invokeWaAFU9c(composer, num.intValue()));
            }

            /* renamed from: invoke-WaAFU9c, reason: not valid java name */
            public final long m11385invokeWaAFU9c(Composer composer, int i) {
                composer.startReplaceGroup(-1678801647);
                ComposerKt.sourceInformation(composer, "C391@15446L6:BorderedList.kt#o4hur0");
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1678801647, i, -1, "com.moneyfarm.ds.composables.previewData.<anonymous> (BorderedList.kt:391)");
                }
                long m12412getChild040d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, 6).getAllocation().getBond().m12412getChild040d7_KjU();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                composer.endReplaceGroup();
                return m12412getChild040d7_KjU;
            }
        }, null, objArr3, null, objArr2, FaceDetectorAvcMLKit.FACE_DETECTION_FRAME_WIDTH, null), new BorderedListData.Item(style3, "Secondary item 1.1.5", "Value 1.1.5", borderedListKt$previewData$6, 0 == true ? 1 : 0, 0 == true ? 1 : 0, expandable3, CollectionsKt.listOf((Object[]) itemArr), 48, defaultConstructorMarker)}), 56, defaultConstructorMarker2), new BorderedListData.Item(BorderedListData.Item.Style.Secondary, "Secondary item 1.2", "Value 1.2", null, 0 == true ? 1 : 0, 0 == true ? 1 : 0, new BorderedListData.Action.Expandable(false), CollectionsKt.listOf(new BorderedListData.Item(BorderedListData.Item.Style.Secondary, "Secondary item 1.2.1", "Value 1.2.1", new Function2<Composer, Integer, Color>() { // from class: com.moneyfarm.ds.composables.BorderedListKt$previewData$13
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Color invoke(Composer composer, Integer num) {
                return Color.m6094boximpl(m11373invokeWaAFU9c(composer, num.intValue()));
            }

            /* renamed from: invoke-WaAFU9c, reason: not valid java name */
            public final long m11373invokeWaAFU9c(Composer composer, int i) {
                composer.startReplaceGroup(1277257500);
                ComposerKt.sourceInformation(composer, "C454@19394L6:BorderedList.kt#o4hur0");
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1277257500, i, -1, "com.moneyfarm.ds.composables.previewData.<anonymous> (BorderedList.kt:454)");
                }
                long m12409getChild010d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, 6).getAllocation().getBond().m12409getChild010d7_KjU();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                composer.endReplaceGroup();
                return m12409getChild010d7_KjU;
            }
        }, str, drawable, new BorderedListData.Action.Info(DSExtensionsKt.LOREM_IPSUM_LONG), list, 176, defaultConstructorMarker2)), 56, defaultConstructorMarker), new BorderedListData.Item(BorderedListData.Item.Style.Secondary, "Secondary item 1.3", "Value 1.3", null, str, drawable, new BorderedListData.Action.Expandable(false), list, 184, defaultConstructorMarker2)};
        DefaultConstructorMarker defaultConstructorMarker3 = null;
        BorderedListData.Item.Style style4 = BorderedListData.Item.Style.Primary;
        BorderedListKt$previewData$14 borderedListKt$previewData$14 = new Function2<Composer, Integer, Color>() { // from class: com.moneyfarm.ds.composables.BorderedListKt$previewData$14
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Color invoke(Composer composer, Integer num) {
                return Color.m6094boximpl(m11374invokeWaAFU9c(composer, num.intValue()));
            }

            /* renamed from: invoke-WaAFU9c, reason: not valid java name */
            public final long m11374invokeWaAFU9c(Composer composer, int i) {
                composer.startReplaceGroup(-944263283);
                ComposerKt.sourceInformation(composer, "C473@20044L6:BorderedList.kt#o4hur0");
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-944263283, i, -1, "com.moneyfarm.ds.composables.previewData.<anonymous> (BorderedList.kt:473)");
                }
                long m12422getMain0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, 6).getAllocation().getEquity().m12422getMain0d7_KjU();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                composer.endReplaceGroup();
                return m12422getMain0d7_KjU;
            }
        };
        BorderedListData.Item.Style style5 = BorderedListData.Item.Style.Secondary;
        BorderedListKt$previewData$15 borderedListKt$previewData$15 = new Function2<Composer, Integer, Color>() { // from class: com.moneyfarm.ds.composables.BorderedListKt$previewData$15
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Color invoke(Composer composer, Integer num) {
                return Color.m6094boximpl(m11375invokeWaAFU9c(composer, num.intValue()));
            }

            /* renamed from: invoke-WaAFU9c, reason: not valid java name */
            public final long m11375invokeWaAFU9c(Composer composer, int i) {
                composer.startReplaceGroup(-906636435);
                ComposerKt.sourceInformation(composer, "C479@20295L6:BorderedList.kt#o4hur0");
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-906636435, i, -1, "com.moneyfarm.ds.composables.previewData.<anonymous> (BorderedList.kt:479)");
                }
                long m12421getChild020d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, 6).getAllocation().getEquity().m12421getChild020d7_KjU();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                composer.endReplaceGroup();
                return m12421getChild020d7_KjU;
            }
        };
        int i = FaceDetectorAvcMLKit.FACE_DETECTION_FRAME_WIDTH;
        DefaultConstructorMarker defaultConstructorMarker4 = null;
        String str2 = null;
        return CollectionsKt.listOf((Object[]) new BorderedListData[]{new BorderedListData.WrapperItem(borderedListKt$previewData$1, CollectionsKt.listOf(new BorderedListData.Item(style, "Primary item 1", "Value 1", null, null, null, expandable, CollectionsKt.listOf((Object[]) itemArr2), 56, defaultConstructorMarker3))), new BorderedListData.Item(style4, "Primary item 2", "Value 2", borderedListKt$previewData$14, 0 == true ? 1 : 0, 0 == true ? 1 : 0, null, CollectionsKt.listOf(new BorderedListData.Item(style5, "Secondary item 2.1", "Value 2.1", borderedListKt$previewData$15, str2, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, i, defaultConstructorMarker4)), b.p, defaultConstructorMarker), new BorderedListData.Item(BorderedListData.Item.Style.Primary, "Primary item 3", "Value 3", new Function2<Composer, Integer, Color>() { // from class: com.moneyfarm.ds.composables.BorderedListKt$previewData$16
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Color invoke(Composer composer, Integer num) {
                return Color.m6094boximpl(m11376invokeWaAFU9c(composer, num.intValue()));
            }

            /* renamed from: invoke-WaAFU9c, reason: not valid java name */
            public final long m11376invokeWaAFU9c(Composer composer, int i2) {
                composer.startReplaceGroup(-1877617620);
                ComposerKt.sourceInformation(composer, "C487@20502L6:BorderedList.kt#o4hur0");
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1877617620, i2, -1, "com.moneyfarm.ds.composables.previewData.<anonymous> (BorderedList.kt:487)");
                }
                long m12430getMain0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, 6).getAllocation().getOther().m12430getMain0d7_KjU();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                composer.endReplaceGroup();
                return m12430getMain0d7_KjU;
            }
        }, str2, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, i, defaultConstructorMarker4), new BorderedListData.Item(BorderedListData.Item.Style.Secondary, "Secondary item 4", "Value 4", new Function2<Composer, Integer, Color>() { // from class: com.moneyfarm.ds.composables.BorderedListKt$previewData$17
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Color invoke(Composer composer, Integer num) {
                return Color.m6094boximpl(m11377invokeWaAFU9c(composer, num.intValue()));
            }

            /* renamed from: invoke-WaAFU9c, reason: not valid java name */
            public final long m11377invokeWaAFU9c(Composer composer, int i2) {
                composer.startReplaceGroup(1483995339);
                ComposerKt.sourceInformation(composer, "C493@20685L6:BorderedList.kt#o4hur0");
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1483995339, i2, -1, "com.moneyfarm.ds.composables.previewData.<anonymous> (BorderedList.kt:493)");
                }
                long m12428getChild010d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, 6).getAllocation().getOther().m12428getChild010d7_KjU();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                composer.endReplaceGroup();
                return m12428getChild010d7_KjU;
            }
        }, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, null, FaceDetectorAvcMLKit.FACE_DETECTION_FRAME_WIDTH, null), new BorderedListData.Item(BorderedListData.Item.Style.Primary, "Primary item 5", "Value 5", new Function2<Composer, Integer, Color>() { // from class: com.moneyfarm.ds.composables.BorderedListKt$previewData$18
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Color invoke(Composer composer, Integer num) {
                return Color.m6094boximpl(m11378invokeWaAFU9c(composer, num.intValue()));
            }

            /* renamed from: invoke-WaAFU9c, reason: not valid java name */
            public final long m11378invokeWaAFU9c(Composer composer, int i2) {
                composer.startReplaceGroup(550641002);
                ComposerKt.sourceInformation(composer, "C499@20867L6:BorderedList.kt#o4hur0");
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(550641002, i2, -1, "com.moneyfarm.ds.composables.previewData.<anonymous> (BorderedList.kt:499)");
                }
                long m12429getChild020d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, 6).getAllocation().getOther().m12429getChild020d7_KjU();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                composer.endReplaceGroup();
                return m12429getChild020d7_KjU;
            }
        }, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, null, FaceDetectorAvcMLKit.FACE_DETECTION_FRAME_WIDTH, defaultConstructorMarker3), new BorderedListData.Item(BorderedListData.Item.Style.Primary, "Primary item 6", "Value 6", new Function2<Composer, Integer, Color>() { // from class: com.moneyfarm.ds.composables.BorderedListKt$previewData$19
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Color invoke(Composer composer, Integer num) {
                return Color.m6094boximpl(m11379invokeWaAFU9c(composer, num.intValue()));
            }

            /* renamed from: invoke-WaAFU9c, reason: not valid java name */
            public final long m11379invokeWaAFU9c(Composer composer, int i2) {
                composer.startReplaceGroup(-382713335);
                ComposerKt.sourceInformation(composer, "C505@21049L6:BorderedList.kt#o4hur0");
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-382713335, i2, -1, "com.moneyfarm.ds.composables.previewData.<anonymous> (BorderedList.kt:505)");
                }
                long m12430getMain0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, 6).getAllocation().getOther().m12430getMain0d7_KjU();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                composer.endReplaceGroup();
                return m12430getMain0d7_KjU;
            }
        }, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, null, FaceDetectorAvcMLKit.FACE_DETECTION_FRAME_WIDTH, null), new BorderedListData.Item(BorderedListData.Item.Style.Secondary, "Secondary item 7", "Value 7", new Function2<Composer, Integer, Color>() { // from class: com.moneyfarm.ds.composables.BorderedListKt$previewData$20
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Color invoke(Composer composer, Integer num) {
                return Color.m6094boximpl(m11381invokeWaAFU9c(composer, num.intValue()));
            }

            /* renamed from: invoke-WaAFU9c, reason: not valid java name */
            public final long m11381invokeWaAFU9c(Composer composer, int i2) {
                composer.startReplaceGroup(-1316067672);
                ComposerKt.sourceInformation(composer, "C511@21232L6:BorderedList.kt#o4hur0");
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1316067672, i2, -1, "com.moneyfarm.ds.composables.previewData.<anonymous> (BorderedList.kt:511)");
                }
                long m12428getChild010d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, 6).getAllocation().getOther().m12428getChild010d7_KjU();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                composer.endReplaceGroup();
                return m12428getChild010d7_KjU;
            }
        }, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, null, FaceDetectorAvcMLKit.FACE_DETECTION_FRAME_WIDTH, null), new BorderedListData.Item(BorderedListData.Item.Style.Secondary, "Secondary item 8", "Value 8", new Function2<Composer, Integer, Color>() { // from class: com.moneyfarm.ds.composables.BorderedListKt$previewData$21
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Color invoke(Composer composer, Integer num) {
                return Color.m6094boximpl(m11382invokeWaAFU9c(composer, num.intValue()));
            }

            /* renamed from: invoke-WaAFU9c, reason: not valid java name */
            public final long m11382invokeWaAFU9c(Composer composer, int i2) {
                composer.startReplaceGroup(2045545287);
                ComposerKt.sourceInformation(composer, "C517@21418L6:BorderedList.kt#o4hur0");
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(2045545287, i2, -1, "com.moneyfarm.ds.composables.previewData.<anonymous> (BorderedList.kt:517)");
                }
                long m12429getChild020d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, 6).getAllocation().getOther().m12429getChild020d7_KjU();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                composer.endReplaceGroup();
                return m12429getChild020d7_KjU;
            }
        }, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, null, FaceDetectorAvcMLKit.FACE_DETECTION_FRAME_WIDTH, null)});
    }

    private static final float Item$lambda$43$lambda$42$lambda$41$lambda$37$lambda$36$lambda$35(State<Float> state) {
        return state.getValue().floatValue();
    }
}
