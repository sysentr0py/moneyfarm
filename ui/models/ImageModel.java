package com.moneyfarm.ui.models;

import android.content.Context;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.R;
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ImageModel.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u0000 \u00042\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0002\u0005\u0006¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/ui/models/ImageModel;", "", "Remote", "Drawable", "Companion", "Lcom/moneyfarm/ui/models/ImageModel$Drawable;", "Lcom/moneyfarm/ui/models/ImageModel$Remote;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public interface ImageModel {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    /* compiled from: ImageModel.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\b\u0087@\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0088\u0001\u0002¨\u0006\u0015"}, d2 = {"Lcom/moneyfarm/ui/models/ImageModel$Remote;", "Lcom/moneyfarm/ui/models/ImageModel;", "url", "", "constructor-impl", "(Ljava/lang/String;)Ljava/lang/String;", "getUrl", "()Ljava/lang/String;", "equals", "", Request.JsonKeys.OTHER, "", "equals-impl", "(Ljava/lang/String;Ljava/lang/Object;)Z", "hashCode", "", "hashCode-impl", "(Ljava/lang/String;)I", "toString", "toString-impl", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @JvmInline
    /* loaded from: classes11.dex */
    public static final class Remote implements ImageModel {

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final String url;

        /* renamed from: box-impl, reason: not valid java name */
        public static final /* synthetic */ Remote m21356boximpl(String str) {
            return new Remote(str);
        }

        /* renamed from: constructor-impl, reason: not valid java name */
        public static String m21357constructorimpl(String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            return url;
        }

        /* renamed from: equals-impl, reason: not valid java name */
        public static boolean m21358equalsimpl(String str, Object obj) {
            return (obj instanceof Remote) && Intrinsics.areEqual(str, ((Remote) obj).m21362unboximpl());
        }

        /* renamed from: equals-impl0, reason: not valid java name */
        public static final boolean m21359equalsimpl0(String str, String str2) {
            return Intrinsics.areEqual(str, str2);
        }

        /* renamed from: hashCode-impl, reason: not valid java name */
        public static int m21360hashCodeimpl(String str) {
            return str.hashCode();
        }

        /* renamed from: toString-impl, reason: not valid java name */
        public static String m21361toStringimpl(String str) {
            return "Remote(url=" + str + ")";
        }

        public boolean equals(Object obj) {
            return m21358equalsimpl(this.url, obj);
        }

        public int hashCode() {
            return m21360hashCodeimpl(this.url);
        }

        public String toString() {
            return m21361toStringimpl(this.url);
        }

        /* renamed from: unbox-impl, reason: not valid java name */
        public final /* synthetic */ String m21362unboximpl() {
            return this.url;
        }

        private /* synthetic */ Remote(String str) {
            this.url = str;
        }

        public final String getUrl() {
            return this.url;
        }

        /* compiled from: ImageModel.kt */
        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0086\u0002¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/moneyfarm/ui/models/ImageModel$Remote$Companion;", "", "<init>", "()V", "invoke", "Lcom/moneyfarm/ui/models/ImageModel$Remote;", "key", "Lcom/moneyfarm/i18n/MfSSmithersKey;", "invoke-Oq7Uat0", "(Ljava/lang/String;)Ljava/lang/String;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            /* renamed from: invoke-Oq7Uat0, reason: not valid java name */
            public final String m21363invokeOq7Uat0(String key) {
                Intrinsics.checkNotNullParameter(key, "key");
                return Remote.m21357constructorimpl(MfS.INSTANCE.m12700smithersCeaDx_A(key, new MfSParam[0]));
            }
        }
    }

    /* compiled from: ImageModel.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0087@\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0005J\u0010\u0010\u0010\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0088\u0001\u0002¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/ui/models/ImageModel$Drawable;", "Lcom/moneyfarm/ui/models/ImageModel;", "resId", "", "constructor-impl", "(I)I", "getResId", "()I", "equals", "", Request.JsonKeys.OTHER, "", "equals-impl", "(ILjava/lang/Object;)Z", "hashCode", "hashCode-impl", "toString", "", "toString-impl", "(I)Ljava/lang/String;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @JvmInline
    /* loaded from: classes11.dex */
    public static final class Drawable implements ImageModel {
        private final int resId;

        /* renamed from: box-impl, reason: not valid java name */
        public static final /* synthetic */ Drawable m21349boximpl(int i) {
            return new Drawable(i);
        }

        /* renamed from: constructor-impl, reason: not valid java name */
        public static int m21350constructorimpl(int i) {
            return i;
        }

        /* renamed from: equals-impl, reason: not valid java name */
        public static boolean m21351equalsimpl(int i, Object obj) {
            return (obj instanceof Drawable) && i == ((Drawable) obj).m21355unboximpl();
        }

        /* renamed from: equals-impl0, reason: not valid java name */
        public static final boolean m21352equalsimpl0(int i, int i2) {
            return i == i2;
        }

        /* renamed from: hashCode-impl, reason: not valid java name */
        public static int m21353hashCodeimpl(int i) {
            return Integer.hashCode(i);
        }

        /* renamed from: toString-impl, reason: not valid java name */
        public static String m21354toStringimpl(int i) {
            return "Drawable(resId=" + i + ")";
        }

        public boolean equals(Object obj) {
            return m21351equalsimpl(this.resId, obj);
        }

        public int hashCode() {
            return m21353hashCodeimpl(this.resId);
        }

        public String toString() {
            return m21354toStringimpl(this.resId);
        }

        /* renamed from: unbox-impl, reason: not valid java name */
        public final /* synthetic */ int m21355unboximpl() {
            return this.resId;
        }

        private /* synthetic */ Drawable(int i) {
            this.resId = i;
        }

        public final int getResId() {
            return this.resId;
        }
    }

    /* compiled from: ImageModel.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\u000fJ%\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J-\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0012¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/moneyfarm/ui/models/ImageModel$Companion;", "", "<init>", "()V", "cdnImage", "Lcom/moneyfarm/ui/models/ImageModel$Remote;", "context", "Landroid/content/Context;", "imagePathKey", "Lcom/moneyfarm/i18n/MfSSmithersKey;", "cdnImage-3PEb7I8", "(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;", "sm", "Lcom/moneyfarm/core/strings/SmithersContext;", "cdnImage-FfBw0HY", "(Landroid/content/Context;Lcom/moneyfarm/core/strings/SmithersContext;Ljava/lang/String;)Ljava/lang/String;", "cdnImageWithId", "imageId", "", "cdnImageWithId-9g3H42I", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "cdnImageWithId-hrrK2-Y", "(Landroid/content/Context;Lcom/moneyfarm/core/strings/SmithersContext;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        /* renamed from: cdnImage-3PEb7I8, reason: not valid java name */
        public final String m21345cdnImage3PEb7I8(Context context, String imagePathKey) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(imagePathKey, "imagePathKey");
            return Remote.m21357constructorimpl(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13123getCdnStaticAssetsBaseUrlJxLJQgU(), new MfSParam[0]) + MfS.INSTANCE.m12700smithersCeaDx_A(imagePathKey, new MfSParam(MfSParam.Key.Size.INSTANCE, context.getString(R.string.cdn_static_assets_image_size)), new MfSParam(MfSParam.Key.Ext.INSTANCE, "webp")));
        }

        /* renamed from: cdnImage-FfBw0HY, reason: not valid java name */
        public final String m21346cdnImageFfBw0HY(Context context, SmithersContext sm, String imagePathKey) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(sm, "sm");
            Intrinsics.checkNotNullParameter(imagePathKey, "imagePathKey");
            return Remote.m21357constructorimpl(sm.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13123getCdnStaticAssetsBaseUrlJxLJQgU(), new MfSParam[0]) + sm.mo10998smithersCeaDx_A(imagePathKey, new MfSParam(MfSParam.Key.Size.INSTANCE, context.getString(R.string.cdn_static_assets_image_size)), new MfSParam(MfSParam.Key.Ext.INSTANCE, "webp")));
        }

        /* renamed from: cdnImageWithId-9g3H42I, reason: not valid java name */
        public final String m21347cdnImageWithId9g3H42I(Context context, String imagePathKey, String imageId) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(imagePathKey, "imagePathKey");
            Intrinsics.checkNotNullParameter(imageId, "imageId");
            return Remote.m21357constructorimpl(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13123getCdnStaticAssetsBaseUrlJxLJQgU(), new MfSParam[0]) + MfS.INSTANCE.m12700smithersCeaDx_A(imagePathKey, new MfSParam(MfSParam.Key.ID.INSTANCE, imageId), new MfSParam(MfSParam.Key.Size.INSTANCE, context.getString(R.string.cdn_static_assets_image_size)), new MfSParam(MfSParam.Key.Ext.INSTANCE, "webp")));
        }

        /* renamed from: cdnImageWithId-hrrK2-Y, reason: not valid java name */
        public final String m21348cdnImageWithIdhrrK2Y(Context context, SmithersContext sm, String imagePathKey, String imageId) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(sm, "sm");
            Intrinsics.checkNotNullParameter(imagePathKey, "imagePathKey");
            Intrinsics.checkNotNullParameter(imageId, "imageId");
            return Remote.m21357constructorimpl(sm.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13123getCdnStaticAssetsBaseUrlJxLJQgU(), new MfSParam[0]) + sm.mo10998smithersCeaDx_A(imagePathKey, new MfSParam(MfSParam.Key.ID.INSTANCE, imageId), new MfSParam(MfSParam.Key.Size.INSTANCE, context.getString(R.string.cdn_static_assets_image_size)), new MfSParam(MfSParam.Key.Ext.INSTANCE, "webp")));
        }
    }
}
