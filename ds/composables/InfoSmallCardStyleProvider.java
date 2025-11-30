package com.moneyfarm.ds.composables;

import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.tooling.preview.PreviewParameterProvider;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.ds.composables.models.CardStyle;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;

/* compiled from: InfoSmallCard.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\tB\u0007¢\u0006\u0004\b\u0003\u0010\u0004R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lcom/moneyfarm/ds/composables/InfoSmallCardStyleProvider;", "Landroidx/compose/ui/tooling/preview/PreviewParameterProvider;", "Lcom/moneyfarm/ds/composables/InfoSmallCardStyleProvider$Args;", "<init>", "()V", "values", "Lkotlin/sequences/Sequence;", "getValues", "()Lkotlin/sequences/Sequence;", "Args", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class InfoSmallCardStyleProvider implements PreviewParameterProvider<Args> {
    public static final int $stable = 8;
    private final Sequence<Args> values;

    /* compiled from: InfoSmallCard.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001BW\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012 \b\u0002\u0010\t\u001a\u001a\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\n¢\u0006\u0002\b\r¢\u0006\u0002\b\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0015J\t\u0010\u001f\u001a\u00020\bHÆ\u0003J&\u0010 \u001a\u001a\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\n¢\u0006\u0002\b\r¢\u0006\u0002\b\u000eHÆ\u0003¢\u0006\u0002\u0010\u001aJ^\u0010!\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2 \b\u0002\u0010\t\u001a\u001a\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\n¢\u0006\u0002\b\r¢\u0006\u0002\b\u000eHÆ\u0001¢\u0006\u0002\u0010\"J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020\u0006HÖ\u0001J\t\u0010'\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R+\u0010\t\u001a\u001a\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\n¢\u0006\u0002\b\r¢\u0006\u0002\b\u000e¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u0019\u0010\u001a¨\u0006("}, d2 = {"Lcom/moneyfarm/ds/composables/InfoSmallCardStyleProvider$Args;", "", "title", "", "content", "illustration", "", "style", "Lcom/moneyfarm/ds/composables/models/CardStyle;", "cta", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/ColumnScope;", "", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lcom/moneyfarm/ds/composables/models/CardStyle;Lkotlin/jvm/functions/Function3;)V", "getTitle", "()Ljava/lang/String;", "getContent", "getIllustration", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getStyle", "()Lcom/moneyfarm/ds/composables/models/CardStyle;", "getCta", "()Lkotlin/jvm/functions/Function3;", "Lkotlin/jvm/functions/Function3;", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lcom/moneyfarm/ds/composables/models/CardStyle;Lkotlin/jvm/functions/Function3;)Lcom/moneyfarm/ds/composables/InfoSmallCardStyleProvider$Args;", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class Args {
        public static final int $stable = 8;
        private final String content;
        private final Function3<ColumnScope, Composer, Integer, Unit> cta;
        private final Integer illustration;
        private final CardStyle style;
        private final String title;

        public Args() {
            this(null, null, null, null, null, 31, null);
        }

        public static /* synthetic */ Args copy$default(Args args, String str, String str2, Integer num, CardStyle cardStyle, Function3 function3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = args.title;
            }
            if ((i & 2) != 0) {
                str2 = args.content;
            }
            if ((i & 4) != 0) {
                num = args.illustration;
            }
            if ((i & 8) != 0) {
                cardStyle = args.style;
            }
            if ((i & 16) != 0) {
                function3 = args.cta;
            }
            Function3 function32 = function3;
            Integer num2 = num;
            return args.copy(str, str2, num2, cardStyle, function32);
        }

        /* renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* renamed from: component2, reason: from getter */
        public final String getContent() {
            return this.content;
        }

        /* renamed from: component3, reason: from getter */
        public final Integer getIllustration() {
            return this.illustration;
        }

        /* renamed from: component4, reason: from getter */
        public final CardStyle getStyle() {
            return this.style;
        }

        public final Function3<ColumnScope, Composer, Integer, Unit> component5() {
            return this.cta;
        }

        public final Args copy(String title, String content, Integer illustration, CardStyle style, Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> cta) {
            Intrinsics.checkNotNullParameter(style, "style");
            return new Args(title, content, illustration, style, cta);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Args)) {
                return false;
            }
            Args args = (Args) other;
            return Intrinsics.areEqual(this.title, args.title) && Intrinsics.areEqual(this.content, args.content) && Intrinsics.areEqual(this.illustration, args.illustration) && Intrinsics.areEqual(this.style, args.style) && Intrinsics.areEqual(this.cta, args.cta);
        }

        public int hashCode() {
            String str = this.title;
            int hashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.content;
            int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            Integer num = this.illustration;
            int hashCode3 = (((hashCode2 + (num == null ? 0 : num.hashCode())) * 31) + this.style.hashCode()) * 31;
            Function3<ColumnScope, Composer, Integer, Unit> function3 = this.cta;
            return hashCode3 + (function3 != null ? function3.hashCode() : 0);
        }

        public String toString() {
            return "Args(title=" + this.title + ", content=" + this.content + ", illustration=" + this.illustration + ", style=" + this.style + ", cta=" + this.cta + ")";
        }

        /* JADX WARN: Multi-variable type inference failed */
        public Args(String str, String str2, Integer num, CardStyle style, Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function3) {
            Intrinsics.checkNotNullParameter(style, "style");
            this.title = str;
            this.content = str2;
            this.illustration = num;
            this.style = style;
            this.cta = function3;
        }

        public final String getTitle() {
            return this.title;
        }

        public final String getContent() {
            return this.content;
        }

        public final Integer getIllustration() {
            return this.illustration;
        }

        public /* synthetic */ Args(String str, String str2, Integer num, CardStyle.Surface surface, Function3 function3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : num, (i & 8) != 0 ? CardStyle.Surface.INSTANCE : surface, (i & 16) != 0 ? null : function3);
        }

        public final CardStyle getStyle() {
            return this.style;
        }

        public final Function3<ColumnScope, Composer, Integer, Unit> getCta() {
            return this.cta;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public InfoSmallCardStyleProvider() {
        String str = null;
        this.values = SequencesKt.sequenceOf((Object[]) new Args[]{new Args("Card Surface Link", DSExtensionsKt.LOREM_IPSUM_SHORT, Integer.valueOf(R.drawable.ic_checkbox_filled), null, ComposableSingletons$InfoSmallCardKt.INSTANCE.getLambda$2122661325$designSystem_playStoreRelease(), 8, null), new Args("Card Surface Button", DSExtensionsKt.LOREM_IPSUM_SHORT, Integer.valueOf(R.drawable.ic_checkbox_filled), null, ComposableSingletons$InfoSmallCardKt.INSTANCE.getLambda$1648635342$designSystem_playStoreRelease(), 8, null), new Args("Card Primary Link", DSExtensionsKt.LOREM_IPSUM_SHORT, Integer.valueOf(R.drawable.ic_checkbox_filled), CardStyle.Primary.INSTANCE, ComposableSingletons$InfoSmallCardKt.INSTANCE.getLambda$1174609359$designSystem_playStoreRelease()), new Args("Card Tertiary Link", DSExtensionsKt.LOREM_IPSUM_SHORT, Integer.valueOf(R.drawable.ic_checkbox_filled), CardStyle.Tertiary.INSTANCE, ComposableSingletons$InfoSmallCardKt.INSTANCE.getLambda$700583376$designSystem_playStoreRelease()), new Args("Card Surface No Image", DSExtensionsKt.LOREM_IPSUM_SHORT, null, null, ComposableSingletons$InfoSmallCardKt.INSTANCE.getLambda$226557393$designSystem_playStoreRelease(), 12, null), new Args("Card Surface No CTA", DSExtensionsKt.LOREM_IPSUM_SHORT, Integer.valueOf(R.drawable.ic_checkbox_filled), null, null, 24, null), new Args(null, DSExtensionsKt.LOREM_IPSUM_SHORT, Integer.valueOf(R.drawable.ic_checkbox_filled), 0 == true ? 1 : 0, ComposableSingletons$InfoSmallCardKt.INSTANCE.m11597getLambda$721494573$designSystem_playStoreRelease(), 9, null), new Args("Card Surface No Content", str, Integer.valueOf(R.drawable.ic_checkbox_filled), null, ComposableSingletons$InfoSmallCardKt.INSTANCE.m11595getLambda$1195520556$designSystem_playStoreRelease(), 10, null), new Args(str, null, 0 == true ? 1 : 0, null, ComposableSingletons$InfoSmallCardKt.INSTANCE.m11596getLambda$1669546539$designSystem_playStoreRelease(), 15, null)});
    }

    @Override // androidx.compose.ui.tooling.preview.PreviewParameterProvider
    public int getCount() {
        return super.getCount();
    }

    @Override // androidx.compose.ui.tooling.preview.PreviewParameterProvider
    public Sequence<Args> getValues() {
        return this.values;
    }
}
