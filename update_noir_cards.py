from pathlib import Path

p = Path("app_pojavlauncher/src/main/res/layout-land/fragment_launcher.xml")
s = p.read_text()

marker = 'android:id="@+id/noir_popular_versions_card"'
pos = s.index(marker)
start = s.rfind("<LinearLayout", 0, pos)

footer = s.index('android:text="NOIR LAUNCHER  •  MINECRAFT JAVA  •  ANDROID"')
footer_start = s.rfind("<TextView", 0, footer)
end = s.rfind("</LinearLayout>", start, footer_start) + len("</LinearLayout>")

def version(name, loader, note):
    return f'''
                    <LinearLayout
                        android:layout_width="0dp"
                        android:layout_height="match_parent"
                        android:layout_weight="1"
                        android:layout_margin="3dp"
                        android:gravity="center"
                        android:orientation="vertical"
                        android:padding="4dp"
                        android:background="@drawable/noir_preference_card">
                        <ImageView
                            android:layout_width="38dp"
                            android:layout_height="38dp"
                            android:src="@drawable/noir_grass_block"
                            android:contentDescription="Minecraft"/>
                        <TextView
                            android:layout_width="wrap_content"
                            android:layout_height="wrap_content"
                            android:text="{name}"
                            android:textColor="#FFFFFF"
                            android:textSize="10sp"
                            android:textStyle="bold"/>
                        <TextView
                            android:layout_width="wrap_content"
                            android:layout_height="wrap_content"
                            android:text="{loader}"
                            android:textColor="#C084FC"
                            android:textSize="8sp"/>
                        <TextView
                            android:layout_width="wrap_content"
                            android:layout_height="wrap_content"
                            android:text="{note}"
                            android:textColor="#75E6A0"
                            android:textSize="8sp"/>
                    </LinearLayout>'''

def mod(name, letter, note, color):
    return f'''
                    <LinearLayout
                        android:layout_width="0dp"
                        android:layout_height="match_parent"
                        android:layout_weight="1"
                        android:layout_margin="3dp"
                        android:gravity="center"
                        android:orientation="vertical"
                        android:padding="4dp"
                        android:background="@drawable/noir_preference_card">
                        <TextView
                            android:layout_width="wrap_content"
                            android:layout_height="0dp"
                            android:layout_weight="1"
                            android:gravity="center"
                            android:text="{letter}"
                            android:textColor="{color}"
                            android:textSize="26sp"
                            android:textStyle="bold"/>
                        <TextView
                            android:layout_width="wrap_content"
                            android:layout_height="wrap_content"
                            android:text="{name}"
                            android:textColor="#FFFFFF"
                            android:textSize="10sp"
                            android:textStyle="bold"/>
                        <TextView
                            android:layout_width="wrap_content"
                            android:layout_height="wrap_content"
                            android:text="{note}"
                            android:textColor="#B8B0C5"
                            android:textSize="8sp"/>
                    </LinearLayout>'''

new = '''
                <LinearLayout
                    android:id="@+id/noir_popular_versions_card"
                    android:layout_width="0dp"
                    android:layout_height="match_parent"
                    android:layout_weight="1"
                    android:orientation="vertical"
                    android:padding="9dp"
                    android:background="@drawable/noir_popular_card">

                    <TextView
                        android:layout_width="match_parent"
                        android:layout_height="wrap_content"
                        android:text="🔥  ПОПУЛЯРНЫЕ ВЕРСИИ"
                        android:textColor="#C084FC"
                        android:textSize="11sp"
                        android:textStyle="bold"/>

                    <LinearLayout
                        android:layout_width="match_parent"
                        android:layout_height="0dp"
                        android:layout_weight="1"
                        android:layout_marginTop="6dp">
''' + version("1.21.10", "FABRIC", "НОВАЯ") + version("1.20.1", "FORGE", "СТАБИЛЬНАЯ") + version("1.19.4", "FABRIC", "ПОПУЛЯРНАЯ") + version("1.16.5", "FORGE", "КЛАССИКА") + '''
                    </LinearLayout>
                </LinearLayout>

                <View
                    android:layout_width="8dp"
                    android:layout_height="match_parent"/>

                <LinearLayout
                    android:id="@+id/noir_popular_mods_card"
                    android:layout_width="0dp"
                    android:layout_height="match_parent"
                    android:layout_weight="1"
                    android:orientation="vertical"
                    android:padding="9dp"
                    android:background="@drawable/noir_popular_card">

                    <TextView
                        android:layout_width="match_parent"
                        android:layout_height="wrap_content"
                        android:text="🧩  ПОПУЛЯРНЫЕ МОДЫ"
                        android:textColor="#C084FC"
                        android:textSize="11sp"
                        android:textStyle="bold"/>

                    <LinearLayout
                        android:layout_width="match_parent"
                        android:layout_height="0dp"
                        android:layout_weight="1"
                        android:layout_marginTop="6dp">
''' + mod("Sodium", "S", "ОПТИМИЗАЦИЯ", "#70DFA0") + mod("Iris", "I", "ШЕЙДЕРЫ", "#A78BFA") + mod("OptiFine", "OF", "ГРАФИКА", "#F4C65E") + '''
                    </LinearLayout>
                </LinearLayout>
            </LinearLayout>'''


p.write_text(s[:start] + new + s[end:])
print("Карточки обновлены.")
